package model.player

import api.GameObject
import model.units.AbstractCharacter

import util.SprayJson.{JsArr, JsObj}

import scala.collection.mutable.ArrayBuffer

class Players extends GameObject{
  private var characters: ArrayBuffer[AbstractCharacter] = ArrayBuffer.empty
  private var status: Boolean = true

  override def id: String = ""

  override def toJson: JsObj = {
   val listJson = characters.map(character => character.toJson) 
    JsObj("characters" -> JsArr(listJson))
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

  /** Adds a unit at the end of the list of units.
   *
   * @param character
   *  the character that has to be added
   */
  def addCharacter(character: AbstractCharacter): Unit = {
    characters.insert(characters.size, character)
  }

  /**
   * Shows the characters in the list.
   */
  def showCharacters(): Unit = {
    for(a <- characters) {
      println(s"Name: ${a.name}, hp: ${a.hp}, defense: ${a.defense}, weight: ${a.weight}")
    }
  }
}

