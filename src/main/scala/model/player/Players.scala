package model.player

import api.GameObject
import model.units.characters.{AbstractCharacter, ICharacter}
import util.SprayJson.{JsArr, JsObj}

import scala.collection.mutable.ArrayBuffer

/**
 * Class representing a player in the game who manages a list of characters (units).
 * Each player is identified by a unique player ID and has a status indicating 
 * whether they are active in the game.
 *
 * @param player_id The unique identifier for the player.
 */
class Players(private val player_id: Int) extends GameObject {
  private var characters: List[ICharacter] = List.empty // List of characters managed by the player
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
   * @return A JSON object containing the list of characters.
   */
  override def toJson: JsObj = {
    JsObj("characters" -> JsArr(characters.map(character => character.toJson)))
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
  
  def getCharacters: List[ICharacter] = characters

  /** Adds a unit at the end of the list of units.
   *
   * @param character
   *  the character that has to be added
   */
  def addCharacter(character: ICharacter): Unit = {
    characters = characters.appended(character)
  }

  /**
   * Shows the characters in the list.
   */
  def showCharacters(): Unit = {
    var i: Int = 1
    for(a <- characters) {
      println(s"Character $i: ${a.toString}")
      i+=1
    }
  }
}

