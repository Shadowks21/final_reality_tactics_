package model.usable

import model.units.characters.normal.Knight
import model.usable.potions.Healing
import model.usable.weapons.magic.Wand
import model.usable.weapons.normal.Sword
import munit.FunSuite
import util.Json.{*,given}

/** Test for usable objects like weapons and poisons
 * 
 */
class UsableTest extends FunSuite {
  
  var character: Knight = new Knight("Gohan", 100, 200, 400, 6)
  var potion: Healing = new Healing("SuperPollo", 7)
  var weapon1: Sword = new Sword("Espada Z", 100, 100, character, 8)
  var weapon2: Wand = new Wand("Barita", 1, 2, character, 9, 3)
  
  test("equals") {
    assert(!weapon1.equals(character))
    assert(!potion.equals(character))
    assert(potion.equals(potion))
    assert(!weapon1.equals(weapon2))
    assert(weapon1.equals(weapon1))
  }
  
  test("A potion must have a name") {
    assertEquals("SuperPollo",potion.getUsableName)
  }
  
  test("A weapon must have a name, attack points, weight and an owner") {
    assertEquals("Espada Z", weapon1.getUsableName)
    assertEquals(100, weapon1.getWeaponAttack)
    assertEquals(100, weapon1.getWeaponWeight)
    val characterExpected: Knight = new Knight("Gohan", 100, 200, 400, 6)
    assertEquals(weapon1.getOwner, characterExpected)
  }

  test("In addition, a magic weapon must have mana points") {
    assertEquals(3, weapon2.getWeaponMana)
  }

  test("toJson") {
    assertEquals(weapon1.toJson,
    JsObj(
      "id" -> weapon1.id,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> weapon1.getUsableName),
        JsObj("attack" -> "attack", "value" -> weapon1.getWeaponAttack),
        JsObj("weight" -> "weight", "value" -> weapon1.getWeaponWeight))
      )
    )
  }
}
