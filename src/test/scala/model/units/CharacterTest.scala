package model.units


import model.actions.IAction
import model.actions.withoutusable.Move
import model.actions.withusable.Attack
import model.units.characters.magic.{BlackMagician, IMagicCharacter, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.potions.{Healing, Potion}
import model.usable.weapons.Weapon
import munit.FunSuite
import model.usable.Usable
import util.Json.{*, given}
/** Test for characters
 * 
 */
class CharacterTest extends FunSuite {
  var character1: Knight = new Knight("Gentelmen", 100, 200, 300, 1)
  var character2: BlackMagician = new BlackMagician("Rey Helado", 100, 200, 300, 2, 400)
  var character3: Archer = new Archer("Legolas", 100, 200, 300, 3)
  var character4: Thief = new Thief("Yo", 100, 200, 300, 4)
  var character5: IMagicCharacter = new WhiteWizard("Alo", 100, 200, 300, 5, 400)
  var character6: WhiteWizard = new WhiteWizard("Wasup", 100, 200, 300, 6, 400)
  var character7: Knight = new Knight("Gentelmen", 100, 200, 300, 7)
  var potion1: Potion = new Healing("quesiqueya", 8)


  test("getAttack test") {
    assertEquals(0, character1.getAttack)
  }

  test("HashCode for normal characters") {
    assert(character1.## != character2.##)
    assert(character1.## != character7.##)
  }
  
  test("HashCode for magic characters") {
    assert(character2.## != character6.##)
  }

  test("Equals") {
    assert(!character2.equals(potion1))
  }
  
  test("A character must have a name, health points, defense and weight") {
    assertEquals("Gentelmen", character1.getUnitName)
    assertEquals(100, character2.getUnitHp)
    assertEquals(200, character3.getUnitDefense)
    assertEquals(300, character4.getUnitWeight)
  }

  test("A character must have a weapon slot"){
    val slotCompare: Option[Weapon] = None
    assertEquals(character1.getWeapon, slotCompare)
  }

  test("A character must have an inventory of usable") {
    val listaCompare: List[Usable] = List.empty
    assertEquals(character2.getInventory, listaCompare)
  }
  
  test("A magic character must have in addition mana points") {
    assertEquals(400, character2.getCharacterMana)
  }

  test("setAction test") {
    character1.setActions(Vector(new Attack("Attack", 1)))
    assertEquals(character1.getActions.size, 1)
  }

  test("findActionById test") {
    assertEquals(character1.findActionById(2.toString), None)
    val actions: Vector[IAction] = Vector(new Move("Move", 2))
    character1.setActions(actions)
    assertEquals(character1.findActionById(2.toString), Some(actions(0)))
  }

  test("A unit must have positive hp") {
    var Unidad: Units = new Knight("Gentelmen", 100, 200, 300, 1)
    assert(Unidad.getAlive)
    Unidad = new Enemies("Nala", 0, 200, 300, 400, 1)
    assert(!Unidad.getAlive)
  }

  test("setMana test") {
    character5.setMana(100)
    assertEquals(character5.getCharacterMana, 100)
    character5.setMana(-100)
    assertEquals(character5.getCharacterMana, 0)
    character5.setMana(1000)
    assertEquals(character5.getCharacterMana, 400)
  }

  test("toJason test") {
    assertEquals(character5.toJson,
      JsObj(
        "id" -> character5.id,
        "attributes" -> JsArr(
          JsObj("name" -> "name", "value" -> character5.getUnitName),
          JsObj("hp" -> "hp", "value" -> character5.getUnitHp),
          JsObj("defense" -> "defense", "value" -> character5.getUnitDefense),
          JsObj("weight" -> "weight", "value" -> character5.getUnitWeight),
          JsObj("mana" -> "mana", "value" -> character5.getCharacterMana)),
        "img" -> s"${character5.getUnitName}.gif"
      )
    )
  }
  
  test("Equals 2.0") {
    println(character5.getMaxMana)
    character5.setMana(100)
    println(character5.getMaxMana)
  }
}