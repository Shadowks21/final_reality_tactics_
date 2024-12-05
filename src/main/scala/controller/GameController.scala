package controller

import api.{GameApi, IGameController, Target}
import model.actions.withoutusable.spell.{Meteorite, Purification, Recovery, Thunder}
import model.actions.withoutusable.{Attack, Move}
import model.actions.withusable.{ConsumePotion, SetWeapon}
import model.factory.CounterId
import model.factory.iunit.{ArcherFactory, BlackMageFactory, EnemyFactory, KnightFactory, ThiefFactory, WhiteMageFactory}
import model.factory.usable.potion.{HealingFactory, ManaFactory, StrengthFactory}
import model.factory.usable.weapon.{BowFactory, DaggerFactory, StaffFactory, SwordFactory, WandFactory}
import model.observer.{Observer, Subject}
import model.panel.Panels
import model.player.Players
import model.scheduler.TurnScheduler
import model.units.characters.ICharacter
import model.units.{Enemy, IUnit}
import model.units.characters.magic.{BlackMage, WhiteMage}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.Usable
import model.usable.potions.{Healing, MagicForce, Mana, Potion, Strength}
import model.usable.weapons.Weapon
import model.usable.weapons.magic.{Staff, Wand}
import model.usable.weapons.common.{Bow, Dagger, Sword}
import util.Json.*

import scala.util.Random

object GameController extends Observer[Players] with IGameController {

  private var panels: List[Panels] = List.empty

  def getPanels: List[Panels] = panels

  private var turnScheduler: TurnScheduler = new TurnScheduler()
  
  private var gameCharacters: List[ICharacter] = List.empty
  
  def getGameCharacters: List[ICharacter] = gameCharacters
  
  private var gameEnemies: List[Enemy] = List.empty
  
  def getGameEnemies: List[Enemy] = gameEnemies

  private var gameUnits: List[IUnit] = List.empty
  
  def getGameUnits: List[IUnit] = gameUnits

  private var targets: List[Target] = List.empty
  
  def getTargets: List[Target] = targets

  /**
   * Only for testing purposes. Setter for the targets list.
   * @param newTargets The new targets list.
   */
  def setTargets(newTargets: List[Target]): Unit = targets = targets ++ newTargets

  private var player1B: Players = new Players(CounterId.nextCounterId)

  private var player2B: Players = new Players(CounterId.nextCounterId)

  // Visualizer functions
  def getPlayers: JsVal = JsArr(player1B.toJson, player2B.toJson)

  def getGamePanels: JsVal = JsArr(panels.map(_.toJson))

  def getCurrentGameUnitId: String = turnScheduler.unitInTurn.id

  def decideNextGameUnitId: String = {
    if (turnScheduler.deliverCompleteAB.isEmpty) {
      turnScheduler.increaseActionBarForAll(1000)
    }
    turnScheduler.deliverCompleteAB.head.id
  }

  def findActionsByGameUnitId(id: String): Option[JsVal] = {
    val search = gameUnits.filter(u => u.id == id)
    if (search.isEmpty) {
      None
    } else {
      val foundCH = search.head
      Some(JsObj("actions" -> JsArr(foundCH.actions.map(_.toJson))))
    }
  }

  private var finalMessage = ""
  
  def getFinalMessage: String = finalMessage
  
  def doAction(actionId: String, sourceId: String, targetId: String): String = {
    try {
      val source = gameUnits.filter(u => u.id == sourceId).head
      val target = targets.filter(t => t.id == targetId).head
      val action = source.findActionById(actionId)
      if (action.isEmpty) {
        finalMessage = "Action not found."
        finalMessage
      }
      else {
        source.doAction(action.get, target)
        source.setActionBar(0)
        if (finalMessage == "Game Over. The characters were defeated." || finalMessage == "Game Over. The enemies were defeated.") {
          finalMessage
        }
        else {
          val actionDone = action.get
          val sourceName: String = {
            source match {
              // The only possibility is that the source is a IUnit
              case source: IUnit => source.getUnitName
            }
          }
          val targetName: String = {
            target match {
              case target: IUnit => target.getUnitName
              case target: Usable => target.getUsableName
              case _ => ""
            }
          }
          actionDone match {
            case actionDone: Attack =>
              finalMessage = s"$sourceName attacked $targetName."
              target match {
                case target: IUnit =>
                  if (!target.getAlive) {
                    turnScheduler.removeUnitFromScheduler(target)
                  }
                case _ =>
              }
            case actionDone: Move =>
              finalMessage = s"$sourceName moved to the selected panel."
            case actionDone: SetWeapon =>
              finalMessage = s"$sourceName equipped the weapon $targetName."
            case actionDone: ConsumePotion =>
              finalMessage = s"$sourceName consumed the potion $targetName."
            case actionDone: Meteorite =>
              finalMessage = s"$sourceName used Meteorite on the selected panel."
            case actionDone: Purification =>
              finalMessage = s"$sourceName purified $targetName."
            case actionDone: Recovery =>
              finalMessage = s"$sourceName recovered $targetName."
            case actionDone: Thunder =>
              finalMessage = s"$sourceName used Thunder on $targetName."
          }
          finalMessage
        }
      }
    } catch {
      case e: Exception => e.getMessage
    }
  }

  def reset(): Unit = {
    turnScheduler = new TurnScheduler()
    panels = List.empty
    gameUnits = List.empty
    targets = List.empty
    player1B = new Players(CounterId.nextCounterId)
    player2B = new Players(CounterId.nextCounterId)
    inicializateGame()
  }
  // End of visualizer functions

  def inicializateGame(): Unit = {
    // First, we attach the GameController as an observer of the Players

    // Player 1 is for the characters and Player 2 is for the enemies
    player1B.attach(this)
    player2B.attach(this)
    // Then, we creat the panels list
    panels = List(
      new Panels(1, 1, CounterId.nextCounterId),
      new Panels(1, 0, CounterId.nextCounterId),
      new Panels(0, 1, CounterId.nextCounterId),
      new Panels(0, 0, CounterId.nextCounterId)
    )

    // We need to update the targets list with the panels.
    targets = targets ++ panels
    /*
    To make it random,
    we can set a number of characters and enemies randomly,
    within a reasonable range to avoid overloading the interface.
     */
    val nCharacters = Random.between(1, 5)
    val nEnemies = Random.between(1, 4)

    // The names of the characters and enemies.
    val charactersNames = List("Setzer", "Relm", "Shadow", "Terra", "Gogo", "Wizard")
    val enemiesNames = List("Scorpion", "Mag Roader", "Crawly", "Nohrabbit", "Primordite"
    )
    // We create the characters and enemies randomly.

    // First, we create the characters.
    var characters: List[ICharacter] = List.empty
    for (i <- 0 until nCharacters) {
      val n = Random.between(0, 5)
      n match {
        case 0 =>
          val _KnightFactory = new KnightFactory(charactersNames(if (Random.nextBoolean()) 0 else 3)) //Chooses between Setzer and Terra
          characters = characters :+ player1B.createUnit[Knight](_KnightFactory)
        case 1 =>
          val _ArcherFactory = new ArcherFactory("Relm")
          characters = characters :+ player1B.createUnit[Archer](_ArcherFactory)
        case 2 =>
          val _ThiefFactory = new ThiefFactory("Shadow")
          characters = characters :+ player1B.createUnit[Thief](_ThiefFactory)
        case 3 =>
          val _WhiteMageFactory = new WhiteMageFactory("Gogo")
          characters = characters :+ player1B.createUnit[WhiteMage](_WhiteMageFactory)
        case 4 =>
          val _BlackMageFactory = new BlackMageFactory("Wizard")
          characters = characters :+ player1B.createUnit[BlackMage](_BlackMageFactory)
      }
    }
    // Then, we create the enemies.
    var enemies: List[Enemy] = List.empty
    for (i <- 0 until nEnemies) {
      val n = Random.between(0, 5)
      val name = enemiesNames(n)
      val _EnemyFactory = new EnemyFactory(name)
      enemies = enemies :+ player2B.createUnit[Enemy](_EnemyFactory)
    }

    // We add the characters and enemies to the gameUnits list and the target list.
    gameUnits = characters ++ enemies
    targets = targets ++ gameUnits
    
    // For test proposes, we can set the characters and enemies in the same order.
    gameCharacters = characters
    gameEnemies = enemies

    // We add the characters and enemies to the turnScheduler.
    gameUnits.foreach(turnScheduler.addUnitToScheduler)

    //Now we create the weapons and potions.
    // As same as before, we can set a number of weapons and potions randomly.
    val nWeapons = Random.between(1, 6)
    val nPotions = Random.between(1, 5)

    var optionWeapons: List[Option[Weapon]] = List.empty
    for (i <- 0 until nWeapons) {
      val n = Random.between(0, 5)
      n match {
        case 0 =>
          val _SwordFactory = new SwordFactory
          val sword: Option[Sword] = characters.find {
            case _: Knight | _: Archer | _: Thief => true
            case _ => false
          }.map {
            case character: Knight => character.createUsable[Sword](_SwordFactory)
            case character: Archer => character.createUsable[Sword](_SwordFactory)
            case character: Thief => character.createUsable[Sword](_SwordFactory)
          }
          optionWeapons = optionWeapons :+ sword
        case 1 =>
          val _BowFactory = new BowFactory
          val bow: Option[Bow] = characters.find {
            case _: Archer | _: Knight | _: WhiteMage => true
            case _ => false
          }.map {
            case character: Archer => character.createUsable[Bow](_BowFactory)
            case character: Knight => character.createUsable[Bow](_BowFactory)
            case character: WhiteMage => character.createUsable[Bow](_BowFactory)
          }
          optionWeapons = optionWeapons :+ bow
        case 2 =>
          val _DaggerFactory = new DaggerFactory
          val dagger: Option[Dagger] = characters.find {
              case _: Thief | _: Knight | _:BlackMage => true
              case _ => false
          }.map {
              case character: Thief => character.createUsable[Dagger](_DaggerFactory)
              case character: Knight => character.createUsable[Dagger](_DaggerFactory)
              case character: BlackMage => character.createUsable[Dagger](_DaggerFactory)
          }
          optionWeapons = optionWeapons :+ dagger
        case 3 =>
          val _WandFactory = new WandFactory
            val wand: Option[Wand] = characters.find {
                case _: WhiteMage | _: BlackMage | _: Archer => true
                case _ => false
            }.map {
                case character: WhiteMage => character.createUsable[Wand](_WandFactory)
                case character: BlackMage => character.createUsable[Wand](_WandFactory)
                case character: Archer => character.createUsable[Wand](_WandFactory)
            }
            optionWeapons = optionWeapons :+ wand
        case 4 =>
          val _StaffFactory = new StaffFactory
          val staff: Option[Staff] = characters.find {
              case _: WhiteMage | _: BlackMage => true
              case _ => false
          }.map {
              case character: WhiteMage => character.createUsable[Staff](_StaffFactory)
              case character: BlackMage => character.createUsable[Staff](_StaffFactory)
          }
          optionWeapons = optionWeapons :+ staff
      }
    }
    // By construction, is impossible that no weapon isn't created.
    val weapons: List[Weapon] = optionWeapons.filter(_.isDefined).map(_.get)

    // Now we create the potions.
    var optionPotions: List[Option[Potion]] = List.empty
    for (i <- 0 until nPotions) {
      val n = Random.between(0, 4)
      n match {
        case 0 =>
          val _HealingFactory = new HealingFactory
          val healing: Option[Healing] = Some(characters.head.createUsable[Healing](_HealingFactory))
          optionPotions = optionPotions :+ healing
        case 1 =>
          val _MagicForceFactory = new model.factory.usable.potion.MagicForceFactory
          val magicForce: Option[MagicForce] = characters.find {
            case _: WhiteMage | _: BlackMage => true
            case _ => false
          }.map {
            case character: WhiteMage => character.createUsable[MagicForce](_MagicForceFactory)
            case character: BlackMage => character.createUsable[MagicForce](_MagicForceFactory)
          }
          optionPotions = optionPotions :+ magicForce
        case 2 =>
          val _ManaFactory = new ManaFactory
          val mana: Option[Mana] = characters.find {
            case _: WhiteMage | _: BlackMage => true
            case _ => false
          }.map {
            case character: WhiteMage => character.createUsable[Mana](_ManaFactory)
            case character: BlackMage => character.createUsable[Mana](_ManaFactory)
          }
          optionPotions = optionPotions :+ mana
        case 3 =>
          val _StrengthFactory = new StrengthFactory
          val strength: Option[Strength] = Some(characters.head.createUsable[Strength](_StrengthFactory))
          optionPotions = optionPotions :+ strength
      }
    }
    // By construction, is impossible that no potion isn't created.
    val potions: List[Potion] = optionPotions.filter(_.isDefined).map(_.get)

    // We add the weapons and potions to the targets list.
    targets = targets ++ weapons ++ potions

    // We add the weapons and potions to the characters' actions.
    for (character <- characters) {
      val actions = character.actions
      var i = 0
      while (i < actions.size) {
        val action = actions(i)
        action match {
          case action: SetWeapon => weapons.foreach(w => action.addUsable(w))
          case action: ConsumePotion => potions.foreach(p => action.addUsable(p))
          case _ =>
        }
        i+=1
      }
    }

    // Now, we put the characters and enemies in the panels.
    val units: List[IUnit] = gameUnits.filter(u => u.getPanel.isEmpty)
    val panel1: Panels = panels.head
    val panel2: Panels = panels(1)
    val panel3: Panels = panels(2)
    val panel4: Panels = panels(3)
    for (unit <- units) {
      val n = Random.between(1, 5)
      if (n == 1) {
        panel1.addUnitToPanel(unit)
      }
      else if (n == 2) {
        panel2.addUnitToPanel(unit)
      }
      else if (n == 3) {
        panel3.addUnitToPanel(unit)
      }
      else {
        panel4.addUnitToPanel(unit)
      }
    }

    // Finally, we update the panels list.
    panels = List(panel1, panel2, panel3, panel4)
  }

  override def update(subject: Subject[Players], response: Players): Unit = {
    val deadUnit = response.getUnits.head
    deadUnit match {
      case deadUnit: Enemy => finalMessage = "Game Over. The enemies were defeated."
      case _ => finalMessage = "Game Over. The characters were defeated."
    }
  }

  inicializateGame()

  def main(args: Array[String]): Unit = {
    GameApi.run(args)
  }
}
