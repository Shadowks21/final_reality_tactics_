package model.exceptions

import munit.FunSuite
import model.actions.withoutusable.{Attack, Move}
import model.actions.withoutusable.spell.{Meteorite, Purification, Recovery, Thunder}
import model.actions.withusable.{ConsumePotion, SetWeapon}
import model.panel.Panels
import model.units.{Enemy, IUnit}
import model.units.characters.magic.{BlackMage, IMagicCharacter, WhiteMage}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.potions.{Healing, MagicForce, Mana, Potion, Strength}
import model.usable.weapons.magic.{Staff, Wand}
import model.usable.weapons.common.{Bow, Dagger, Sword}

class ExceptionTest extends FunSuite {

  var knight: Knight = _
  var blackmagician: BlackMage = _
  var whitewizard: WhiteMage = _
  var enemies: Enemy = _
  var thief: Thief = _
  var archer: Archer = _
  var panels1: Panels = _
  var panels2: Panels = _
  var panels3: Panels = _
  var panels4: Panels = _
  var sword: Sword = _
  var staff: Staff = _
  var wand: Wand = _
  var healing: Healing = _
  var magicforce: MagicForce = _
  var mana: Mana = _
  var strength: Strength = _
  var consumepotion: ConsumePotion = _
  var setweapon: SetWeapon = _
  var attack: Attack = _
  var meteorite: Meteorite = _
  var move: Move = _
  var purification: Purification = _
  var recovery: Recovery = _
  var bow: Bow = _
  var dagger: Dagger = _
  var thunder: Thunder = _
  var gameUnits: Vector[IUnit] = Vector.empty
  var targetsCommonUnits: Vector[IUnit] = Vector.empty
  var targetsMagicUnits: Vector[IMagicCharacter] = Vector.empty
  var targetsPanels: Vector[Panels] = Vector.empty
  var targetsPotion: Vector[Potion] = Vector.empty

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight("Roku", 100, 30, 300, 1)
    move = new Move("Move", 2)
    meteorite = new Meteorite("Meteorite", 3)
    blackmagician = new BlackMage("Electric wizard", 100, 30, 300, 400, 4)
    whitewizard = new WhiteMage("Gandalf", 100, 30, 200, 400, 9)
    enemies = new Enemy("Enemies?", 100, 30, 400, 100, 10)
    panels1 = new Panels(1, 1, 5)
    panels2 = new Panels(1, 0, 6)
    panels3 = new Panels(0, 1, 7)
    panels4 = new Panels(0, 0, 8)
    sword = new Sword("Z sword", 100, 100, None, 11)
    staff = new Staff("Staff", 100, 50, 400, None, 12)
    wand = new Wand("Wand", 100, 50, 400, None, 13)
    consumepotion = new ConsumePotion("GluGlu", 14)
    setweapon = new SetWeapon("Equip", 15)
    healing = new Healing("Heal", 16)
    attack = new Attack("Attack", 17)
    magicforce = new MagicForce("Magic", 18)
    mana = new Mana("Mana", 19)
    strength = new Strength("Strength", 20)
    purification = new Purification("Purification", 23)
    recovery = new Recovery("Recovery", 24)
    bow = new Bow("Bow", 100, 50, None, 25)
    dagger = new Dagger("Dagger", 100, 50, None, 26)
    thief = new Thief("Ladrón", 100, 30, 300, 27)
    archer = new Archer("Arquero", 100, 30, 300, 28)
    thunder = new Thunder("Thunder", 29)
    gameUnits = Vector(enemies, knight, thief, archer, whitewizard, blackmagician)
    targetsCommonUnits = Vector(knight, enemies, thief, archer)
    targetsMagicUnits = Vector(blackmagician, whitewizard)
    targetsPanels = Vector(panels1, panels2, panels3, panels4)
    targetsPotion = Vector(healing, magicforce, mana, strength)
  }

  test("Thief and BlackMage can't equip a Bow") {
    intercept[Exception] {
      thief.doAction(setweapon, bow)
    }
    intercept[Exception] {
      blackmagician.doAction(setweapon, bow)
    }
  }

  test("WhiteMage and Archer can't equip a Dagger") {
    intercept[Exception] {
      whitewizard.doAction(setweapon, dagger)
    }
    intercept[Exception] {
      archer.doAction(setweapon, dagger)
    }
  }

  test("WhiteMage and BlackMage can't equip a Sword") {
    intercept[Exception] {
      whitewizard.doAction(setweapon, sword)
    }
    intercept[Exception] {
      blackmagician.doAction(setweapon, sword)
    }
  }

  test("A Knight and a Thief can't equip a Wand") {
    intercept[Exception] {
      knight.doAction(setweapon, wand)
    }
    intercept[Exception] {
      thief.doAction(setweapon, wand)
    }
  }

  test("A Knight, a Thief and a Archer can't equip a Staff") {
    intercept[Exception] {
      knight.doAction(setweapon, staff)
    }
    intercept[Exception] {
      thief.doAction(setweapon, staff)
    }
    intercept[Exception] {
      archer.doAction(setweapon, staff)
    }
  }

  test("A unit must be in a panel to use move") {
    interceptMessage[NotInPanel]("The source is not in a panel") {
      knight.doAction(move, panels1)
    }
  }

  test("A Unit only can move to a near panel") {
    panels1.addUnitToPanel(knight)
    interceptMessage[NotNearPanel]("The target panel is not near the origin panel") {
        knight.doAction(move, panels4)
    }
  }

  test("A unit can't do an action if was dead") {
    knight.setHp(0)
    archer.setHp(0)
    thief.setHp(0)
    blackmagician.setHp(0)
    whitewizard.setHp(0)
    enemies.setHp(0)
    interceptMessage[PositiveHp]("A unit hp must be positive to do or receive an action") {
      knight.doAction(attack, enemies)
    }
    interceptMessage[PositiveHp]("A unit hp must be positive to do or receive an action") {
      archer.doAction(attack, enemies)
    }
    interceptMessage[PositiveHp]("A unit hp must be positive to do or receive an action") {
      thief.doAction(attack, enemies)
    }
    interceptMessage[PositiveHp]("A unit hp must be positive to do or receive an action") {
      blackmagician.doAction(attack, enemies)
    }
    interceptMessage[PositiveHp]("A unit hp must be positive to do or receive an action") {
      whitewizard.doAction(attack, enemies)
    }
    interceptMessage[PositiveHp]("A unit hp must be positive to do or receive an action") {
      enemies.doAction(attack, knight)
    }
  }

  test("A character must have a weapon to execute a attack") {
    interceptMessage[NotWeaponEquipped]("The character does not have a weapon equipped") {
      knight.doAction(attack, enemies)
    }
    interceptMessage[NotWeaponEquipped]("The character does not have a weapon equipped") {
      thief.doAction(attack, enemies)
    }
    interceptMessage[NotWeaponEquipped]("The character does not have a weapon equipped") {
      archer.doAction(attack, enemies)
    }
    interceptMessage[NotWeaponEquipped]("The character does not have a weapon equipped") {
      blackmagician.doAction(attack, enemies)
    }
    interceptMessage[NotWeaponEquipped]("The character does not have a weapon equipped") {
      whitewizard.doAction(attack, enemies)
    }
  }

  test("A magic character needs a magical weapon to cast a spell") {
    blackmagician.doAction(setweapon, dagger)
    whitewizard.doAction(setweapon, bow)
    interceptMessage[NotMagic]("Is required a magic weapon to do this spell") {
      blackmagician.doAction(meteorite, enemies)
    }
    interceptMessage[NotMagic]("Is required a magic weapon to do this spell") {
      blackmagician.doAction(thunder, enemies)
    }
    interceptMessage[NotMagic]("Is required a magic weapon to do this spell") {
      whitewizard.doAction(recovery, enemies)
    }
    interceptMessage[NotMagic]("Is required a magic weapon to do this spell") {
      whitewizard.doAction(purification, enemies)
    }
  }

  test("A magic character must have enough mana to do a spell") {
    blackmagician.doAction(setweapon, wand)
    whitewizard.doAction(setweapon, wand)
    blackmagician.setMana(49)
    // To do meteorite, black magician needs 50 mana
    interceptMessage[NotEnoughMana]("Not enough mana to cast the spell") {
      blackmagician.doAction(meteorite, enemies)
    }
    blackmagician.setMana(19)
    // To do thunder, black magician needs 20 mana
    interceptMessage[NotEnoughMana]("Not enough mana to cast the spell") {
      blackmagician.doAction(thunder, enemies)
    }
    whitewizard.setMana(14)
    // To do recovery, white wizard needs 15 mana
    interceptMessage[NotEnoughMana]("Not enough mana to cast the spell") {
      whitewizard.doAction(recovery, enemies)
    }
    whitewizard.setMana(24)
    // To do purification, white wizard needs 25 mana
    interceptMessage[NotEnoughMana]("Not enough mana to cast the spell") {
      whitewizard.doAction(purification, enemies)
    }
  }

  test("Units: Source incorrect") {
    // Because the source is not a magic character, and meteorite, thunder, recovery and purification are spells, the result will be the same for all of them.
    interceptMessage[NotSourceForThisAction]("This unit can't do this spell") {
      knight.doAction(meteorite, enemies)
    }
    interceptMessage[NotSourceForThisAction]("This unit can't do this spell") {
      archer.doAction(meteorite, enemies)
    }
    interceptMessage[NotSourceForThisAction]("This unit can't do this spell") {
      thief.doAction(meteorite, enemies)
    }
    interceptMessage[NotSourceForThisAction]("This unit can't do this spell") {
      enemies.doAction(meteorite, enemies)
    }
    // Difference between white spells and black spells
    interceptMessage[NotSourceForThisAction]("A black magician can't use white magic") {
      blackmagician.doAction(recovery, knight)
    }
    interceptMessage[NotSourceForThisAction]("A black magician can't use white magic") {
      blackmagician.doAction(purification, enemies)
    }
    interceptMessage[NotSourceForThisAction]("A white wizard can't use black magic") {
      whitewizard.doAction(meteorite, enemies)
    }
    interceptMessage[NotSourceForThisAction]("A white wizard can't use black magic") {
      whitewizard.doAction(thunder, enemies)
    }
    // Enemies can't equip a weapon
    interceptMessage[NotSourceForThisAction]("This unit is not a source for this action") {
      enemies.doAction(setweapon, sword)
    }
  }

  test("Units: Target incorrect") {
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      knight.doAction(consumepotion, blackmagician)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      blackmagician.doAction(consumepotion, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      blackmagician.doAction(setweapon, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      whitewizard.doAction(setweapon, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      archer.doAction(setweapon, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      knight.doAction(setweapon, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      thief.doAction(setweapon, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      panels1.addUnitToPanel(knight)
      knight.doAction(move, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      blackmagician.doAction(setweapon, staff)
      blackmagician.doAction(meteorite, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      whitewizard.doAction(setweapon, staff)
      whitewizard.doAction(purification, knight)
    }
    interceptMessage[NotTargetForThisAction]("This unit is not a target for this action") {
      whitewizard.doAction(setweapon, staff)
      whitewizard.doAction(recovery, enemies)
    }
  }

  test("Actions incorrect") {
    interceptMessage[Exception]("This action is not the move action") {
      meteorite.doMoveByUnit(panels1, knight)
    }
    interceptMessage[Exception]("This action is not the move action") {
      setweapon.doMoveByUnit(panels1, knight)
    }
    interceptMessage[Exception]("This action is not the move action") {
      attack.doMoveByUnit(panels1, knight)
    }
  }

  test("Panels: Target incorrect") {
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      blackmagician.doAction(consumepotion, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      knight.doAction(consumepotion, panels1)
    }
    whitewizard.doAction(setweapon, staff)
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      whitewizard.doAction(purification, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      whitewizard.doAction(recovery, panels1)
    }
    blackmagician.doAction(setweapon, wand)
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      blackmagician.doAction(thunder, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      blackmagician.doAction(setweapon, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      knight.doAction(setweapon, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      archer.doAction(setweapon, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      thief.doAction(setweapon, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      whitewizard.doAction(setweapon, panels1)
    }
    interceptMessage[NotTargetForThisAction]("A Panel is not a target of this action") {
      knight.doAction(setweapon, sword)
      knight.doAction(attack, panels1)
    }
  }

  test("Usable: Target incorrect") {
    blackmagician.doAction(setweapon, wand)
    whitewizard.doAction(setweapon, staff)
    panels1.addUnitToPanel(blackmagician)
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      // Because the receiveAttack method is implemented in AbstractUsable, the result for weapons and potions will be the same.
      blackmagician.doAction(attack, healing)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      // Analogous to the previous case, the result will be the same for weapons and potions.
      blackmagician.doAction(move, magicforce)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      whitewizard.doAction(purification, mana)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      blackmagician.doAction(meteorite, strength)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      whitewizard.doAction(recovery, bow)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      blackmagician.doAction(thunder, dagger)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      whitewizard.doAction(consumepotion, sword)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      knight.doAction(consumepotion, wand)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      whitewizard.doAction(setweapon, healing)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      blackmagician.doAction(setweapon, magicforce)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      archer.doAction(setweapon, healing)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      thief.doAction(setweapon, magicforce)
    }
    interceptMessage[NotTargetForThisAction]("A usable is not a target of this action") {
      knight.doAction(setweapon, mana)
    }
  }

  test("Magic potions are only consumed by magic characters") {
    interceptMessage[NotSourceForThisAction]("Units who are not magic can't use this potion") {
      knight.doAction(consumepotion, magicforce)
    }
    interceptMessage[NotSourceForThisAction]("Units who are not magic can't use this potion") {
      archer.doAction(consumepotion, mana)
    }
  }
}
