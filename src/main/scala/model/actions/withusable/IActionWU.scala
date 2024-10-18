package model.actions.withusable

import api.Target
import model.actions.IAction
import model.usable.Usable

/**
 * Trait representing an action that interacts with Usable objects.
 * Extends the IAction trait and adds functionality for managing a list of Usable objects.
 */
trait IActionWU extends IAction with Target{

  /**
   * A list of usable objects associated with the action. This can be modified by adding new usable objects.
   */
  protected var usable: List[Usable]

  /**
   * Adds a usable object to the list of Usable objects associated with this action.
   *
   * @param usable The Usable object to be added to the list.
   */
  def addUsable(usable: Usable): Unit

  /**
   * Retrieves the list of Usable objects associated with this action.
   *
   * @return A list of Usable objects.
   */
  def getUsable: List[Usable]
  
  
}

