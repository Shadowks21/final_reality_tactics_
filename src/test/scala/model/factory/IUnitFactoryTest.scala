package model.factory

import model.factory.iunit.{ArcherFactory, BlackMageFactory, EnemyFactory, KnightFactory, ThiefFactory, WhiteMageFactory}
import model.player.Players
import model.units.Enemy
import model.units.characters.normal.{Archer, Knight, Thief}
import model.units.characters.magic.{BlackMage, WhiteMage}
import munit.FunSuite

class IUnitFactoryTest extends FunSuite {

  var player1: Players = _
  var player2: Players = _
  var _enemyFactory: EnemyFactory = _
  var _blackMagicianFactory: BlackMageFactory = _
  var _knightFactory: KnightFactory = _
  var _whiteWizardFactory: WhiteMageFactory = _
  var _thiefFactory: ThiefFactory = _
  var _archerFactory: ArcherFactory = _

  override def beforeEach(context: BeforeEach): Unit = {
    _enemyFactory = new EnemyFactory()
    _blackMagicianFactory = new BlackMageFactory()
    _knightFactory = new KnightFactory()
    _whiteWizardFactory = new WhiteMageFactory()
    _thiefFactory = new ThiefFactory()
    _archerFactory = new ArcherFactory()
    player1 = new Players(50)
    player2 = new Players(51)
  }

  test("EnemyFactory") {
    // First declaration of the enemy factory
    val magRoader: Enemy = player1.createUnit[Enemy](_enemyFactory)
    assertEquals(magRoader.getClass, classOf[Enemy])
    assertEquals(magRoader.getUnitName, "Mag Roader")

    _enemyFactory = new EnemyFactory("Crawly")
    val crawly: Enemy = player1.createUnit[Enemy](_enemyFactory)
    assertEquals(crawly.getClass, classOf[Enemy])
    assertEquals(crawly.getUnitName, "Crawly")

    _enemyFactory = new EnemyFactory("Nohrabbit")
    val nohrabbit: Enemy = player1.createUnit[Enemy](_enemyFactory)
    assertEquals(nohrabbit.getClass, classOf[Enemy])
    assertEquals(nohrabbit.getUnitName, "Nohrabbit")

    _enemyFactory = new EnemyFactory("Primordite")
    val primodite: Enemy = player1.createUnit[Enemy](_enemyFactory)
    assertEquals(primodite.getClass, classOf[Enemy])
    assertEquals(primodite.getUnitName, "Primordite")

    _enemyFactory = new EnemyFactory("Scorpion")
    val scorpion: Enemy = player1.createUnit[Enemy](_enemyFactory)
    assertEquals(scorpion.getClass, classOf[Enemy])
    assertEquals(scorpion.getUnitName, "Scorpion")

    val list: List[Enemy] = List(magRoader, crawly, nohrabbit, primodite, scorpion)
    for (enemy <- list) {
      for (enemy1 <- list) {
        if (enemy != enemy1) {
          assertNotEquals(enemy.id, enemy1.id)
        }
      }
    }
  }

  test("KnightFactory") {
    // Because the Knight Factory doesn't have auxiliary constructors, we only test the default values.
    // Test for other values would be redundant.
    val setzer: Knight = player2.createUnit[Knight](_knightFactory)
    assertEquals(setzer.getClass, classOf[Knight])
  }

  test("ArcherFactory") {
    // Because the Archer Factory doesn't have auxiliary constructors, we only test the default values.
    // Test for other values would be redundant.
    val relm: Archer = player2.createUnit[Archer](_archerFactory)
    assertEquals(relm.getClass, classOf[Archer])
  }

  test("ThiefFactory") {
    // Because the Thief Factory doesn't have auxiliary constructors, we only test the default values.
    // Test for other values would be redundant.
    val shadow: Thief = player2.createUnit[Thief](_thiefFactory)
    assertEquals(shadow.getClass, classOf[Thief])
  }

  test("WhiteMageFactory") {
    // Because the White Wizard Factory doesn't have auxiliary constructors, we only test the default values.
    // Test for other values would be redundant.
    val gogo: WhiteMage = player2.createUnit[WhiteMage](_whiteWizardFactory)
    assertEquals(gogo.getClass, classOf[WhiteMage])
  }

  test("BlackMageFactory") {
    // Because the Black Magician Factory doesn't have auxiliary constructors, we only test the default values.
    // Test for other values would be redundant.
    val wizard = player2.createUnit[BlackMage](_blackMagicianFactory)
    assertEquals(wizard.getClass, classOf[BlackMage])
  }
}
