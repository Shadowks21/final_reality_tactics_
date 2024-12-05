package model.actions

import model.actions.withoutusable.{Attack, IActionWOU, Move}
import model.actions.withoutusable.spell.{Meteorite, Recovery}
import model.actions.withusable.{IActionWU, SetWeapon}
import model.units.characters.magic.BlackMage
import model.units.characters.normal.Thief
import model.usable.Usable
import model.usable.potions.{Healing, Mana}
import model.usable.weapons.magic.Wand
import model.usable.weapons.common.Sword
import util.Json.{*, given}
import munit.FunSuite

class ActionsTest extends FunSuite{

  var character1 : Thief = new Thief("Waze", 100, 200, 400, 4)
  var character2: BlackMage = new BlackMage("Gandalf", 100, 200, 400, 5, 500)
  var weapon1: Sword = new Sword("Espada Z", 100, 200, Some(character1), 6)
  var weapon2: Wand = new Wand("Báculo Sagrado", 100, 200, 7, Some(character2), 300)
  var potion1: Healing = new Healing("Super healing potion level 5000", 8)
  var potion2: Mana = new Mana("Supreme Mana", 9)
  var action1: IActionWU = _
  var action2: IActionWOU = _
  var action3: Meteorite = _
  var action4: Move = _

  override def beforeEach(context: BeforeEach): Unit = {
    action1 = new SetWeapon("Super Ghost kamikaze attack", 10)
    action2 = new Recovery("Am I healing?", 11)
    action3 = new Meteorite("Meteorite", 3)
    action4 = new Move("Move", 2)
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
  
  test("id for move must be 2, and id for meteorite must be 3") {
    assertEquals(action3.id.toInt, 3)
    assertEquals(action4.id.toInt, 2)
  }

  test("toJson in actions who involves usable") {
    action1.addUsable(weapon2)
    action1.addUsable(weapon1)
    assertEquals(action1.toJson,
      JsObj(
        "id" -> action1.id,
        "action" -> s"With Usable Actions→${action1.getActionName}",
        "targets" -> JsArr(action1.getUsable.map(_.toJson))
      )
    )
    println(action1.toJson)
  }

  test("toJson in actions who don't involve usable") {
    assertEquals(action2.toJson,
    JsObj(
      "id" -> action2.id,
      "action" -> s"Attack/Move/Spells→${action2.getActionName}"
    )
    )
  }

  test("equals") {
    val action5 = new SetWeapon("Super Ghost kamikaze attack", 10)
    assertEquals(action1, action5)
    assert(!action1.equals(weapon1))
  }
}
