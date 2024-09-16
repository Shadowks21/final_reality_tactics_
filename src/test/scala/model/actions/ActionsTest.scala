package model.actions

import model.units.{BlackMagician, Thief, WhiteWizard}
import model.usable.{Healing, Mana, Sword, Wand}
import munit.FunSuite

class ActionsTest extends FunSuite{

  var character1 : Thief = new Thief("Waza", 100, 200, 400)
  var character2: BlackMagician = new BlackMagician("Gandalf", 100, 200, 400, 500)
  var weapon1: Sword = new Sword("Espada Z", 100, 200, character1)
  var weapon2: Wand = new Wand("Báculo Sagrado", 100, 200, character2, 300)
  var potion1: Healing = new Healing("Super healing potion level 5000")
  var potion2: Mana = new Mana("Supreme Mana")
  var action1: Attack = new Attack("Super Ghost kamikaze attack")
  var action2: Recovery = new Recovery("Am I healing?")
  var action4: ConsumePotion= new ConsumePotion("WOW")

  test("An action must have a name") {
    assertEquals(action1.name, "Super Ghost kamikaze attack")
    assertEquals(action2.name, "Am I healing?")
    assertEquals(action4.name, "WOW")
  }

  test("An action who involves usable must have a list of usables") {
    action1.targets.append(weapon2)
    action1.targets.append(weapon1)
    action4.targets.append(potion1)

    assertEquals(action1.targets.size, 2)
    assertEquals(action4.targets.size, 1)
  }


}
