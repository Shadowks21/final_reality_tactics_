package model.player

import model.units.AbstractUnit

import scala.collection.mutable.ArrayBuffer

class Players {
  var units: ArrayBuffer[AbstractUnit] = ArrayBuffer.empty
  private var status: String = "alive"

  /** Get the status of de player
   *
   * @return The status of the player
   */
  def getStatus: String = status

  /** Add a unit to the list of units.
   *
   * @param character
   *  the character that has to be added
   */
  def addCharacter(character: AbstractUnit): Unit = {
    units.insert(0,character)
  }
}

