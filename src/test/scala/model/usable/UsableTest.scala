package model.usable

import model.units.Knight
import model.usable.Sword
import munit.FunSuite

import scala.collection.mutable.ArrayBuffer

/** Test for usable objects like weapons and poisons
 * 
 */
class UsableTest extends FunSuite {
  
  var character: Knight = new Knight("Gohan", 100, 200, 400)
  var usable1: Healing = new Healing("SuperPollo")
  var usable2: Sword = new Sword("Espada Z", 100, 100, character)
  
  test("A poison must have a name") {
    assertEquals("SuperPollo",usable1.name)
  }
  
  test("A weapon must have a name, attack points, weight and an owner") {
    assertEquals("Espada Z", usable2.name)
    assertEquals(100, usable2.attack)
    assertEquals(100, usable2.weight)
    character.setWeapon(usable2)
    assertEquals(usable2.owner, character)
  }
}
