package model.units

import model.actions.withusable.ConsumePotion
import munit.FunSuite
import util.Json.{*, given}
class EnemiesTest extends FunSuite {

  var character5: Enemies = new Enemies("Nala", 100, 200, 300, 400, 1)
  
  test("Enemies must have a name, hp, defense points, attack and weight") {
    assertEquals("Nala", character5.getUnitName)
    assertEquals(100, character5.getUnitHp)
    assertEquals(200, character5.getUnitDefense)
    assertEquals(300, character5.getAttack)
    assertEquals(400, character5.getUnitWeight)
  }

  test("setActions test") {
    character5.setActions(Vector(new ConsumePotion("Consume Potion", 1)))
    assertEquals(character5.getActions.size, 1)
  }
  
  test("toJson") {
    assertEquals(character5.toJson,
      JsObj(
        "id" -> character5.id,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> character5.getUnitName),
          JsObj("hp" -> "hp", "value" -> character5.getUnitHp),
          JsObj("defense" -> "defense", "value" -> character5.getUnitDefense),
          JsObj("attack" -> "attack", "value" -> character5.getAttack),
          JsObj("weight" -> "weight", "value" -> character5.getUnitWeight)
        )
      )
    )
  }
}
