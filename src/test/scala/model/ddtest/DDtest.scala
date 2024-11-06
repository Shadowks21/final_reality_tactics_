package model.ddtest

import model.actions.withoutusable.Move
import model.actions.withoutusable.spell.{Meteorite, Purification, Recovery, Thunder}
import model.actions.withusable.{Attack, ConsumePotion, SetWeapon}
import model.units.characters.magic.{BlackMagician, IMagicCharacter, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.panel.Panels
import model.units.{Enemies, Units}
import model.usable.potions.{Healing, MagicForce, Mana, Potion, Strength}
import model.usable.weapons.magic.{Staff, Wand}
import model.usable.weapons.common.{Bow, Dagger, Sword}
import munit.FunSuite

/**
 * Test class for double dispatch method. In this class we instantiate all the GameObjects for the tests.
 */
class DDtest extends FunSuite {

  var knight: Knight = _
  var blackmagician: BlackMagician = _
  var whitewizard: WhiteWizard = _
  var enemies: Enemies = _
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
  var gameUnits: Vector[Units] = Vector.empty
  var targetsCommonUnits: Vector[Units] = Vector.empty
  var targetsMagicUnits: Vector[IMagicCharacter] = Vector.empty
  var targetsPanels: Vector[Panels] = Vector.empty
  var targetsPotion: Vector[Potion] = Vector.empty

  override def beforeEach(context: BeforeEach): Unit = {
    knight = new Knight("Roku", 100, 30, 300, 1)
    move = new Move("Move", 2)
    meteorite = new Meteorite("Meteorite", 3)
    blackmagician = new BlackMagician("Electric wizard", 100, 30, 300, 4, 400)
    whitewizard = new WhiteWizard("Gandalf", 100, 30, 200, 9, 400)
    enemies = new Enemies("Enemies?", 100, 30, 100, 400, 10)
    panels1 = new Panels(1, 1, 5)
    panels2 = new Panels(1, 0, 6)
    panels3 = new Panels(0, 1, 7)
    panels4 = new Panels(0, 0, 8)
    sword = new Sword("Z sword", 100, 100, None, 11)
    staff = new Staff("Staff", 100, 50, None, 12, 400)
    wand = new Wand("Wand", 100, 50, None, 13, 400)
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
}
