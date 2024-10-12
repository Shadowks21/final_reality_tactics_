package model.scheduler

import api.IGameController
import model.units.Units
import spray.json.JsValue
import util.Json.{*,given}

/**
 * Class responsible for managing the turn order of units in the game.
 * The Turn Scheduler allows adding and removing units, calculating
 * action bars, and determining which unit should take its turn.
 */
class TurnScheduler extends IGameController{
  private var unitsInGame: Vector[Units] = Vector.empty // List of units currently in the turn scheduler

  /** Gets the list of units in the scheduler. */
  def getSchedulerUnits: Vector[Units] = unitsInGame

  /** Adds a unit to the scheduler. */
  def addUnitToScheduler(u: Units): Unit = unitsInGame :+= u

  /** Removes a unit from the scheduler. */
  def removeUnitFromScheduler(u: Units): Unit = {
    unitsInGame = unitsInGame.filterNot(_.id == u.id) // Cambiado a `id`
  }

  /** Gets the maximum action bar of all units. */
  def getMaxActionBarUnits: Vector[Double] = unitsInGame.map(_.getMaxActionBar)

  /** Records the current action bars of the units. */
  def record: Vector[Double] = unitsInGame.map(_.getActionBar)

  /** Resets the action bar of a specified unit to 0. */
  def resetActionBar(u: Units): Unit = {
    unitsInGame = unitsInGame.map { c =>
      if (c.id == u.id) {
        c.setActionBar(0)
        c
      } else c
    }
  }

  /** Increases the action bar of all units by a specified amount. */
  def increaseActionBarForAll(k: Double): Unit = unitsInGame.foreach(u => u.setActionBar(u.getActionBar + k))

  /** Checks if each unit has completed its action bar. */
  def completeOrNot: Vector[Boolean] = unitsInGame.map {unit =>
    unit.getActionBar >= unit.getMaxActionBar
  }

  /** Delivers a sorted list of units that have completed their action bar. */
  def deliverCompleteAB: Vector[Units] = {
    val finalList = unitsInGame.filter(u => u.getActionBar - u.getMaxActionBar > 0)
    finalList.sortBy(u => u.getActionBar - u.getMaxActionBar) // Ordenar de mayor a menor
  }

  /** Gets the unit whose turn it is to act, if available. */
  def unitInTurn: Units = {
    val completedUnits = deliverCompleteAB
    completedUnits.head
  }

  override def getCurrentGameUnitId: String = unitInTurn.id

  override def findActionsByGameUnitId(id: String): Option[JsValue] = Some(JsObj("actions" -> JsArr(unitInTurn.actions.map(_.toJson))))

  override def decideNextGameUnitId: String = deliverCompleteAB.tail.head.id
}

