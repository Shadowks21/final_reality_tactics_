package model.actions.withusable

import model.usable.Usable
import util.Json.{*, given}

/**
 * Abstract class representing an action that involve Usable objects.
 * Extends from the IActionWU trait, and serves as a base class for actions that uses items.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for this action.
 */
abstract class ActionWithUsable(protected val name: String, protected val action_id: Int) extends IActionWU {

  /**
   * A list of usable objects associated with this action. Initially, this list is empty.
   */
  protected var usable: List[Usable] = List.empty

  /**
   * Getter for the name of the action.
   *
   * @return The name of the action.
   */
  override def getActionName: String = name

  /**
   * Adds a usable object to the list of Usable objects associated with this action.
   *
   * @param other The Usable object to be added.
   */
  override def addUsable(other: Usable): Unit = {
    usable = usable.appended(other)
  }

  /**
   * Getter for the list of Usable objects associated with this action.
   *
   * @return The list of Usable objects.
   */
  override def getUsable: List[Usable] = usable

  /**
   * Getter for the ID of the action.
   *
   * @return The unique identifier for the action, represented as a string.
   */
  override def id: String = action_id.toString

  /**
   * Converts the action and its associated Usable objects to JSON format.
   *
   * @return A JsObj representing the action and its usable targets.
   */
  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"Attack→$name",
    "targets" -> JsArr(usable.map(_.toJson))
  )
}

