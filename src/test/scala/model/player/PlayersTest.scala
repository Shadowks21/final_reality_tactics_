package model.player

import model.units.{Enemies, Units}
import model.units.characters.magic.{IMagicCharacter, WhiteWizard}
import munit.FunSuite
import model.units.characters.normal.{Knight, Thief}
import util.Json.{*, given}

/** Test for players
 * 
 */
class PlayersTest extends FunSuite {
  
  var player1: Players = _
  val player2: Players = Players(3)
  var character1: Knight = new Knight("Hola",100,200,300, 1)
  var character2: Thief = new Thief("Ladron", 100, 200, 300, 2)
  var character3: IMagicCharacter = new WhiteWizard("mago blanco", 100, 200, 300, 3, 400)

  override def beforeEach(context: BeforeEach): Unit = player1 = new Players(4)

  test("A player must have a list of units") {
    player1.addCharacter(character1)
    player1.addCharacter(character2)
    player1.addCharacter(character3)
    player1.showCharacters()
  }
  
  test("A player must know his status") {
    assertEquals(player1.getStatus, "alive")
    player1.changeStatus()
    assertEquals(player1.getStatus, "dead")
    player1.changeStatus()
    assertEquals(player1.getStatus, "alive")
  }

  test("Players have an id and must to be different to the id from another player") {
    assert(player1.id != player2.id)
  }

  test("toJson") {
    val listJson = player1.getCharacters.map(character => character.toJson)
    assertEquals(player1.toJson,
      JsObj("characters" -> JsArr(listJson))
    )
  }
}
