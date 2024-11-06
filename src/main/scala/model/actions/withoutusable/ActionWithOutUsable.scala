package model.actions.withoutusable

import model.actions.AbstractIAction
import util.Json.{*, given}

/**
 * Abstract class for actions that do not involve usable objects.
 * Extends the IActionWOU trait and provides a basic implementation for such actions.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
abstract class ActionWithOutUsable(name: String, action_id: Int) extends AbstractIAction(name, action_id) with IActionWOU {
  

  /**
   * Converts the action to a JSON object representation.
   * @return The JSON object containing the action's details.
   */
  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→${name}"
  )
  
}

