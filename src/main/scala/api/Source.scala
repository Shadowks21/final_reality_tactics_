package api

import model.actions.IAction

trait Source extends GameObject {

  /** The name of the source. */
  protected val name: String

  /** The actions that the source can perform. */
  var actions: Vector[IAction]

  /** Finds an action by its id. */
  def findActionById(id: String): Option[IAction]

  /** Performs an action on a target. */
  def doAction(action: IAction, target: Target): Unit
  
  /**
   * Handles exceptions specific to the Source.
   */
  def DD_exceptionsSource(): Unit

}
