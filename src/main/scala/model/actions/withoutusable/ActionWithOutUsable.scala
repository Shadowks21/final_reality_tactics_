package model.actions.withoutusable

import api.Target
import model.actions.AbstractIAction
import model.units.IUnit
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
    "action" -> s"Attack/Move/Spells→$name"
  )

  /**
   * Throws an exception indicating that this action is not a move action.
   * Is initializes here for abstract code. In the Move class it is overridden.
   *
   * @param target The target of the move action.
   * @param source The unit attempting to move.
   */
  override def doMoveByUnit(target: Target, source: IUnit): Unit = {
    throw new Exception("This action is not the move action")
  }
}

