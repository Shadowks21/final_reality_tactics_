package model.panel

import api.GameObject
import model.units.Units
import util.Json.{*, given}

import scala.collection.mutable.ArrayBuffer

class Panels(val x: Int, val y: Int) extends GameObject{
  var units: ArrayBuffer[Units] = ArrayBuffer.empty

  def near(panel: Panels): Boolean = {
    if (((panel.x == x + 1 | panel.x == x - 1) && panel.y == y) | (panel.x == x && (panel.y == y + 1 | panel.y == y - 1))) true
    else false
  }

  def addUnit(unit: Units): Unit = units.append(unit)

  override def id: String = "Panel"

  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "x" -> x,
      "y" -> y,
      "storage" -> JsArr(units.map(_.toJson))
    )
  }
  
}
