package model.actions

/**
 * Abstract class representing a generic action in the game.
 * This class provides common functionality for all actions.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier of the action.
 */
abstract class AbstractIAction(protected val name: String, protected val action_id: Int) extends IAction {

  /**
   * Getter for the name of the action.
   *
   * @return The name of the action.
   */
  override def getActionName: String = name

  /**
   * Getter for the action's unique identifier.
   *
   * @return The unique identifier of the action as a string.
   */
  override def id: String = action_id.toString
}
