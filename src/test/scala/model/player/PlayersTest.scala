package model.player

import model.player.Players
import model.units.characters.{Knight, Thief}
import munit.FunSuite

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
    player1.showList()
  }
  
  test("A player must know his state") {
    println(player1.getStatus())
  }
}
