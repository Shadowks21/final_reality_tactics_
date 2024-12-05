package model.units

import model.actions.withusable.ConsumePotion
import munit.FunSuite
import util.Json.{*, given}
class EnemyTest extends FunSuite {

  var character5: Enemy = new Enemy("Nala", 100, 200, 400, 300, 1)
  
  test("Enemies must have a name, hp, defense points, attack and weight") {
    assertEquals("Nala", character5.getUnitName)
    assertEquals(100, character5.getUnitHp)
    assertEquals(200, character5.getUnitDefense)
    assertEquals(300, character5.getAttack)
    assertEquals(400, character5.getUnitWeight)
  }
  
  test("toJson") {
    assertEquals(character5.toJson,
      JsObj(
        "id" -> character5.id,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> character5.getUnitName),
          JsObj("name" -> "hp", "value" -> character5.getUnitHp),
          JsObj("name" -> "defense", "value" -> character5.getUnitDefense),
          JsObj("name" -> "attack", "value" -> character5.getAttack),
          JsObj("name" -> "weight", "value" -> character5.getUnitWeight)
        ),
        "img" -> s"${character5.getUnitName}.gif"
      )
    )
  }
}
