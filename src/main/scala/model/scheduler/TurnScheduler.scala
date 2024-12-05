package model.scheduler

import model.units.IUnit
import util.Json.*

/**
 * Class responsible for managing the turn order of units in the game.
 * The Turn Scheduler allows adding and removing units, calculating
 * action bars, and determining which unit should take its turn.
 */
class TurnScheduler {
  private var unitsInGame: List[IUnit] = List.empty // List of units currently in the turn scheduler

  /** Gets the list of units in the scheduler. */
  def getSchedulerUnits: List[IUnit] = unitsInGame

  /** Adds a unit to the scheduler. */
  def addUnitToScheduler(u: IUnit): Unit = unitsInGame :+= u

  /** Removes a unit from the scheduler. */
  def removeUnitFromScheduler(u: IUnit): Unit = {
    unitsInGame = unitsInGame.filterNot(_.id == u.id) // Cambiado a `id`
  }

  /** Gets the maximum action bar of all units. */
  def getMaxActionBarUnits: List[Double] = unitsInGame.map(_.getMaxActionBar)

  /** Records the current action bars of the units. */
  def record: List[Double] = unitsInGame.map(_.getActionBar)

  /** Resets the action bar of a specified unit to 0. */
  def resetActionBar(u: IUnit): Unit = {
    unitsInGame = unitsInGame.map { c =>
      if (c.id == u.id) {
        c.setActionBar(0)
        c
      } else c
    }
  }

  /** Increases the action bar of all units by a specified amount. */
  def increaseActionBarForAll(k: Double): Unit = unitsInGame.foreach(u => u.setActionBar(u.getActionBar + k))

  /** Checks if each unit has completed its action bar. 
   * @return A list of booleans indicating whether each unit has completed its action bar.
   */
  def completeOrNot: List[Boolean] = unitsInGame.map {unit =>
    unit.getActionBar >= unit.getMaxActionBar
  }

  /** Delivers a sorted list of units that have completed their action bar.
   * 
   * @return A list of units that have completed their action bar.
   */
  def deliverCompleteAB: List[IUnit] = {
    val finalList = unitsInGame.filter(u => u.getActionBar - u.getMaxActionBar > 0)
    finalList.sortWith((c1, c2) => (c1.getActionBar - c1.getMaxActionBar) > (c2.getActionBar - c2.getMaxActionBar)) // Ordenar de mayor a menor
  }

  /** Gets the unit whose turn it is to act, if available.
   * 
   * @return The unit whose turn it is to perform an action.
   */
  def unitInTurn: IUnit = {
    if (deliverCompleteAB.isEmpty) {
      increaseActionBarForAll(1000)
    }
    deliverCompleteAB.head
  }
  
}

