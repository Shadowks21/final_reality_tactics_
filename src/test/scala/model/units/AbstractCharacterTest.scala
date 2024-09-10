package model.units

import model.units.characters.{Archer, BlackMagician, Knight, Thief}
import model.units.enemies.Enemies
import munit.FunSuite

/** Test for characters
 * 
 */
class AbstractCharacterTest extends FunSuite {

  var character1: Knight = new Knight("Gentelmen", 100, 200, 300)
  var character2: BlackMagician = new BlackMagician("Rey Helado", 100, 200, 300, 400)
  var character3: Archer = new Archer("Legolas", 100, 200, 300)
  var character4: Thief = new Thief("Yo", 100, 200, 300)
  var character5: Enemies = new Enemies("Nala", 100, 200, 300)
  
  test("A character must have a name, health points, defense and weight") {
    assertEquals("Gentelmen", character1.name)
    assertEquals(100, character2.hp)
    assertEquals(200, character3.defense)
    assertEquals(300, character4.weight)
  }
  
  test("A magic character must have in additon mana points") {
    assertEquals(400, character2.mana)
  }
}