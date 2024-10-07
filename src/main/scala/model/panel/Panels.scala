package model.panel

import api.GameObject
import model.units.Units
import util.Json.{*, given}

import scala.collection.mutable.ArrayBuffer

/**
 * Class representing a panel in the 2D game map.
 * Each panel has a unique position defined by coordinates (x, y) 
 * and an identifier (panel_id). The panel can also hold units.
 *
 * @param x The x-coordinate of the panel.
 * @param y The y-coordinate of the panel.
 * @param panel_id The unique identifier for the panel.
 */
class Panels(private val x: Int, private val y: Int, private val panel_id: Int) extends GameObject {

  private val units: ArrayBuffer[Units] = ArrayBuffer.empty // Collection of units on the panel

  /**
   * Getter for the x-coordinate of the panel.
   *
   * @return The x-coordinate of the panel.
   */
  def getX: Int = x

  /**
   * Getter for the y-coordinate of the panel.
   *
   * @return The y-coordinate of the panel.
   */
  def getY: Int = y

  /**
   * Getter for the units present on the panel.
   *
   * @return An ArrayBuffer containing the units on the panel.
   */
  def getUnits: ArrayBuffer[Units] = units

  /**
   * Checks if this panel is near another panel.
   * Two panels are considered near if they are adjacent either vertically or horizontally.
   *
   * @param panel The other panel to check for proximity.
   * @return True if the panels are adjacent, otherwise false.
   */
  def near(panel: Panels): Boolean = {
    if (((panel.x == x + 1 || panel.x == x - 1) && panel.y == y) ||
      (panel.x == x && (panel.y == y + 1 || panel.y == y - 1))) true
    else false
  }

  /**
   * Adds a unit to the panel.
   *
   * @param unit The unit to be added to the panel.
   */
  def addUnit(unit: Units): Unit = units.append(unit)

  /**
   * Getter for the panel's unique identifier.
   *
   * @return The panel ID as a string.
   */
  override def id: String = panel_id.toString

  /**
   * Converts the panel's data, including its coordinates and units, into a JSON object representation.
   *
   * @return A JSON object containing the panel's ID, coordinates, and units.
   */
  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "x" -> x,
      "y" -> y,
      "storage" -> JsArr(units.map(_.toJson))
    )
  }
}

