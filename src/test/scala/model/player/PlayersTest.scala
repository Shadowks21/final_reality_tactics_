package model.player

import model.units.AbstractCharacter
import munit.FunSuite
import model.units.{Knight,Thief}

/** Test for players
 * 
 */
class PlayersTest extends FunSuite {
  
  var player1: Players = new Players()
  var character1: Knight = new Knight("Hola",100,200,300)
  var character2: Thief = new Thief("Ladron", 100, 200, 300)
  
  test("A player must have a list of units") {
    player1.addCharacter(character1)
    player1.addCharacter(character2)
  }
  
  test("A player must know his status") {
    player1.showCharacters()
  }
}
