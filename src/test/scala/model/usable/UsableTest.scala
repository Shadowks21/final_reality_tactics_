package model.usable

import model.units.characters.Knight
import model.usable.poison.Healing
import model.usable.weapon.Sword
import munit.FunSuite

/** Test for usable objects like weapons and poisons
 * 
 */
class UsableTest extends FunSuite {
  
  var usable1: Healing = new Healing("SuperPollo")
  var usable2: Sword = new Sword("Espada Z", 100, 100, "Gohan")
  var character: Knight = new Knight("Gohan", 100, 200, 400)
  
  test("A poison must have a name") {
    assertEquals("SuperPollo",usable1.name)
  }
  
  test("A weapon must have a name, attack points, weight and an owner") {
    assertEquals("Espada Z", usable2.name)
    assertEquals(100, usable2.attack)
    assertEquals(100, usable2.weight)
    assertEquals(usable2.owner, character.name)
  }
}
