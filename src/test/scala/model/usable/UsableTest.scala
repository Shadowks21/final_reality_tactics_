package model.usable

import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMage, IMagicCharacter}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.potions.{Healing, MagicForce, Strength}
import model.usable.weapons.magic.{Staff, Wand}
import model.usable.weapons.common.{Dagger, Sword}
import munit.FunSuite
import util.Json.{*, given}

/** Test for usable objects like weapons and poisons
 * 
 */
class UsableTest extends FunSuite {
  
  var character: Knight = new Knight("Gohan", 100, 200, 400, 6)
  var character1: Archer = new Archer("arquero", 100, 200, 300, 10)
  var character2: ICharacter = new Thief("ladrón", 100, 200, 300, 11)
  var character3: IMagicCharacter = new BlackMage("mago electrico", 100, 200, 300, 500, 13)
  var potion: Healing = new Healing("SuperPollo", 7)
  var potion2: Strength = new Strength("I'm steve", 12)
  var potion3: MagicForce = new MagicForce("I'm magical steve", 13)
  var weapon1: Sword = new Sword("Espada Z", 100, 100, Some(character), 8)
  var weapon2: Wand = new Wand("Barita", 1, 2, 3, Some(character1), 9)
  var weapon3: Dagger = new Dagger("daga", 1, 2, Some(character2), 12)
  var weapon4: Staff = new Staff("staff", 100, 200, 100, Some(character3), 14)
  
  test("equals") {
    assert(!weapon1.equals(character))
    assert(!potion.equals(character))
    assert(potion.equals(potion))
    assert(!weapon1.equals(weapon2))
    assert(weapon1.equals(weapon1))
  }
  
  test("A potion must have a name") {
    assertEquals("SuperPollo",potion.getUsableName)
    assertEquals("I'm steve", potion2.getUsableName)
    assertEquals("I'm magical steve", potion3.getUsableName)
  }
  
  test("A weapon must have a name, attack points, weight and an owner") {
    assertEquals("Espada Z", weapon1.getUsableName)
    assertEquals(100, weapon1.getWeaponAttack)
    assertEquals(100, weapon1.getWeaponWeight)
    val characterExpected: Knight = new Knight("Gohan", 100, 200, 400, 6)
    assertEquals(weapon1.getOwner.get, characterExpected)
    assertEquals("daga", weapon3.getUsableName)
    assertEquals(1, weapon3.getWeaponAttack)
    assertEquals(2, weapon2.getWeaponWeight)
    val Expected: ICharacter = new Thief("ladrón", 100, 200, 300, 11)
    assertEquals(weapon3.getOwner.get, Expected)
  }

  test("In addition, a magic weapon must have mana points") {
    assertEquals(3, weapon2.getMagicAttack)
  }

  test("toJson for weapons") {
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

  test("toJson for potions") {
    assertEquals(potion.toJson,
    JsObj(
      "id" -> potion.id,
      "name" -> potion.getUsableName
      )
    )
  }
}
