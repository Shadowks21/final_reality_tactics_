package model.actions

import model.actions.withoutusable.{IActionWOU, Recovery}
import model.actions.withusable.{Attack, IActionWU}
import model.units.characters.magic.BlackMagician
import model.units.characters.normal.Thief
import model.usable.Usable
import model.usable.potions.{Healing, Mana}
import model.usable.weapons.magic.Wand
import model.usable.weapons.normal.Sword
import util.Json.{*, given}
import munit.FunSuite

class ActionsTest extends FunSuite{

  var character1 : Thief = new Thief("Waze", 100, 200, 400, 1)
  var character2: BlackMagician = new BlackMagician("Gandalf", 100, 200, 400, 500, 2)
  var weapon1: Sword = new Sword("Espada Z", 100, 200, character1, 3)
  var weapon2: Wand = new Wand("Báculo Sagrado", 100, 200, character2, 300, 4)
  var potion1: Healing = new Healing("Super healing potion level 5000", 5)
  var potion2: Mana = new Mana("Supreme Mana", 6)
  var action1: IActionWU = _
  var action2: IActionWOU = _

  override def beforeEach(context: BeforeEach): Unit = {
    action1 = new Attack("Super Ghost kamikaze attack", 7)
    action2 = new Recovery("Am I healing?", 8)
  }

  test("An action must have a name") {
    assertEquals(action1.getActionName, "Super Ghost kamikaze attack")
    assertEquals(action2.getActionName, "Am I healing?")
  }

  test("An action who involves usable must have a list of usable") {
    val listCompare: List[Usable] = List.empty
    assertEquals(action1.getUsable, listCompare)
  }

  test("addUsable") {
    action1.addUsable(potion1)
    action1.addUsable(potion2)
    assertEquals(action1.getUsable.size,2)
  }

  test("toJson in actions who involves usable") {
    action1.addUsable(weapon2)
    action1.addUsable(potion2)
    assertEquals(action1.toJson,
      JsObj(
        "id" -> action1.id,
        "action" -> s"Attack→${action1.getActionName}",
        "targets" -> JsArr(action1.getUsable.map(_.toJson))
      )
    )
  }

  test("toJson in actions who don't involve usable") {
    assertEquals(action2.toJson,
    JsObj(
      "id" -> action2.id,
      "action" -> s"Attack→${action2.getActionName}"
    )
    )
  }
}
