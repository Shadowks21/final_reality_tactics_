package model.actions.withoutusable

import util.Json.{*, given}

/**
 * Abstract class for actions that do not involve usable objects.
 * Extends the IActionWOU trait and provides a basic implementation for such actions.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
abstract class ActionWithOutUsable(protected val name: String, protected val action_id: Int) extends IActionWOU {

  /**
   * Getter for the name of the action.
   * @return The name of the action.
   */
  override def getActionName: String = name

  /**
   * Getter for the action's unique identifier.
   * @return The unique identifier of the action as a string.
   */
  override def id: String = action_id.toString

  /**
   * Converts the action to a JSON object representation.
   * @return The JSON object containing the action's details.
   */
  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}"
  )
}

