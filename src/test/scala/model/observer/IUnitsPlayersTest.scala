package model.observer

import controller.GameController
import model.player.Players
import model.units.characters.normal.{Knight, Thief}
import munit.FunSuite

class IUnitsPlayersTest extends FunSuite {
  var character1: Knight = _
  var character2: Thief = _
  var player: Players = _

  override def beforeEach(context: BeforeEach): Unit = {
    character1 = new Knight("Setzer", 1000, 300, 200, 1)
    character2 = new Thief("Shadow", 600, 50, 10, 2)
    player = new Players(23)
  }

  test("A character must notify when is dead") {
    player.addUnitToPlayer(character1)
    player.addUnitToPlayer(character2)
    assertEquals(player.getUnits.size, 2)
    character1.setHp(0)
    assertEquals(player.getUnitsDead, 1)
    character2.setHp(0)
    assertEquals(player.getUnitsDead, 2)
    assertEquals(player.getUnitsDead, player.getUnits.size)
  }
}
