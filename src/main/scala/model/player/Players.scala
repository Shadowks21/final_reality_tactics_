package model.player

import api.GameObject
import model.units.Units
import util.SprayJson.{JsArr, JsObj}

/**
 * Class representing a player in the game who manages a list of units (units).
 * Each player is identified by a unique player ID and has a status indicating 
 * whether they are active in the game.
 *
 * @param player_id The unique identifier for the player.
 */
class Players(private val player_id: Int) extends GameObject {
  private var units: List[Units] = List.empty // List of units managed by the player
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
    JsObj("units" -> JsArr(units.map(unit => unit.toJson)))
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
  
  def getUnits: List[Units] = units

  /** Adds a unit at the end of the list of units.
   *
   * @param unit the unit that has to be added
   */
  def addUnitToPlayer(unit: Units): Unit = {
    units = units :+ unit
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
}

