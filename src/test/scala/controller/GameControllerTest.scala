package controller

import model.factory.usable.weapon.SwordFactory
import model.panel.Panels
import munit.FunSuite
import model.player.Players
import model.units.Enemy
import model.units.characters.ICharacter
import model.usable.weapons.Weapon
import model.usable.weapons.common.Sword

/**
 * Test class for the GameController class.
 */
class GameControllerTest extends FunSuite {

  var GC: GameController.type = _
  var player1: Players = _
  var player2: Players = _

  override def beforeEach(context: BeforeEach): Unit = {
    GC = GameController
    player1 = Players(50)
    player2 = Players(50)
  }

  test("doAction-observer flux") {
    // We will use the characters and enemies declared in GameController.
    val character: ICharacter = GC.getGameCharacters.head
    val enemy: Enemy = GC.getGameEnemies.head
    // We will use the attack action.
    val weapon: Weapon = {
      val pre = character.getInventory.collectFirst { case w: Weapon => w }
      pre match {
          case Some(value) => value
          case None =>
          val pre_pre = character.createUsable[Sword](new SwordFactory)
          GC.setTargets(List(pre_pre))
          pre_pre
      }
    }
    GC.doAction("6", character.id, weapon.id)
    assertEquals(GC.getFinalMessage, s"${character.getUnitName} equipped the weapon ${weapon.getUsableName}.")
    val nearPanel: Panels = GC.getPanels.find(p => p.near(character.getPanel.get)).get
    GC.doAction("2", character.id, nearPanel.id)
    assertEquals(character.getPanel.get, nearPanel)
    assertEquals(GC.getFinalMessage, s"${character.getUnitName} moved to the selected panel.")
  }

  test("GameController should end the game when the character's side is defeated") {
    for (character <- GC.getGameCharacters) {
      character.setHp(0)
    }
    assertEquals(GC.getFinalMessage, "Game Over. The characters were defeated.")
  }

  test("GameController should end the game when enemy's side is defeated") {
    for (enemy <- GC.getGameEnemies) {
      enemy.setHp(0)
    }
    assertEquals(GC.getFinalMessage, "Game Over. The enemies were defeated.")
  }
}
