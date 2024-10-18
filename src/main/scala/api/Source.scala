package api

import model.actions.IAction
import model.actions.withoutusable.IActionWOU
import model.units.Enemies
import model.units.characters.ICharacter

trait Source extends GameObject {

  /** The name of the source. */
  val source_name: String

  /** The actions that the source can perform. */
  val actions: List[IAction]

  /** Finds an action by its id. */
  def findActionById(id: String): Option[IAction]

  /** Performs an action on a target. */
  def doAction(action: IActionWOU, target: Target): Unit
  
  def doActionToEnemies(action: IActionWOU, target: Enemies): Unit
  
  def doActionToCharacter(action: IActionWOU, target: ICharacter): Unit
}
