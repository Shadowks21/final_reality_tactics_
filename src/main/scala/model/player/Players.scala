package model.player

import api.GameObject
import model.factory.GameObjectFactory
import model.factory.iunit.{ArcherFactory, BlackMageFactory, EnemyFactory, IUnitFactory, KnightFactory, ThiefFactory, WhiteMageFactory}
import model.observer.{AbstractSubject, Observer, Subject}
import model.units.IUnit
import model.units.characters.ICharacter
import model.units.characters.magic.IMagicCharacter
import util.SprayJson.{JsArr, JsObj}

/**
 * Class representing a player in the game who manages a list of units (units).
 * Each player is identified by a unique player ID and has a status indicating 
 * whether they are active in the game.
 *
 * @param player_id The unique identifier for the player.
 */
class Players(private val player_id: Int) extends AbstractSubject[Players] with Observer[IUnit] with GameObject {
  private var units: List[IUnit] = List.empty // List of units managed by the player
  private var status: Boolean = true // Status indicating if the player is active

  /**
   * Getter for the player's ID.
   *
   * @return The unique identifier of the player as a string.
   */
  override def id: String = player_id.toString

  /**
   * Converts the player's character list into a JSON object representation.
   *
   * @return A JSON object containing the list of units.
   */
  override def toJson: JsObj = {
    JsObj("characters" -> JsArr(units.map(unit => unit.toJson)))
  }

  /** Get the status of de player
   *
   * @return The status of the player
   */
  def getStatus: String = {
    if (status) "alive"
    else "dead"
  }

  /**
   * Changes the status of the player to the opposite
   */
  def changeStatus(): Unit = {
    if (status) status = false
    else status = true
  }
  
  /**
   * Getter for the player's status.
   *
   * @return True if the player is active, false otherwise.
   */
  def getUnits: List[IUnit] = units

  /** Adds a unit at the end of the list of units and attaches the player to the unit.
   *
   * @param unit the unit that has to be added
   */
  def addUnitToPlayer(unit: IUnit): Unit = {
    units = units :+ unit
    unit.attach(this)
  }

  /**
   * Shows the units in the list.
   */
  def showCharacters(): Unit = {
    var i: Int = 1
    for(a <- units) {
      println(s"Character $i: ${a.toString}")
      i+=1
    }
  }

  /**
   * Counter of the number of units in the player's unit list that have died.
   */
  private var unitsDead: Int = 0
  
  /**
   * Send an update to the player's observer when all units are dead.
   * If all units aren't dead, the method only increments the unitsDead counter.
   * @param subject The subject that is being observed (The player itself).
   * @param response The response from the subject.
   */
  override def update(subject: Subject[IUnit], response: IUnit): Unit = {
    unitsDead += 1
    if (unitsDead == units.length) {
      changeStatus()
      notifyObservers(this)
    }
  }
  
  /**
   * Method to get the number of units that have died.
   * @return The number of units that have died.
   */
  def getUnitsDead: Int = unitsDead

  /**
   * Method to create a unit and add it to the player's list of units.
   * @param factory The factory that will create the unit.
   * @tparam S The type of unit that will be created.
   * @return
   */
  def createUnit[S <: IUnit](factory: IUnitFactory[S]): S = {
    factory match {
      case factory: ArcherFactory =>
        val archer = factory.create()
        addUnitToPlayer(archer)
        archer
      case factory: BlackMageFactory =>
        val blackMagician = factory.create()
        addUnitToPlayer(blackMagician)
        blackMagician
      case factory: EnemyFactory =>
        val enemy = factory.create()
        addUnitToPlayer(enemy)
        enemy
      case factory: KnightFactory =>
        val knight = factory.create()
        addUnitToPlayer(knight)
        knight
      case factory: ThiefFactory =>
        val thief = factory.create()
        addUnitToPlayer(thief)
        thief
      case factory: WhiteMageFactory =>
        val whiteWizard = factory.create()
        addUnitToPlayer(whiteWizard)
        whiteWizard
    }
  }
}

