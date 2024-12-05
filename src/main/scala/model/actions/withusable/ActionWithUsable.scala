package model.actions.withusable

import api.Target
import model.actions.AbstractIAction
import model.units.IUnit
import model.usable.Usable
import util.Json.{*, given}

/** Abstract class representing an action that involve Usable objects. Extends
  * from the IActionWU trait, and serves as a base class for actions that uses
  * items.
  *
  * @param name
  *   The name of the action.
  * @param action_id
  *   The unique identifier for this action.
  */
abstract class ActionWithUsable(name: String, action_id: Int)
    extends AbstractIAction(name, action_id)
    with IActionWU {

  /** A list of usable objects associated with this action. Initially, this list
    * is empty.
    */
  protected var usable: List[Usable] = List.empty

  /** Adds a usable object to the list of Usable objects associated with this
    * action.
    *
    * @param other
    *   The Usable object to be added.
    */
  override def addUsable(other: Usable): Unit = {
    usable = usable :+ other
  }

  /** Getter for the list of Usable objects associated with this action.
    *
    * @return
    *   The list of Usable objects.
    */
  override def getUsable: List[Usable] = usable

  /** Converts the action and its associated Usable objects to JSON format.
    *
    * @return
    *   A JsObj representing the action and its usable targets.
    */
  override def toJson: JsObj = JsObj(
    "id" -> id,
    "action" -> s"With Usable Actions→$name",
    "targets" -> JsArr(usable.map(_.toJson))
  )

  /** Throws an exception indicating that this action is not a move action.
    *
    * @param target
    *   The target location (not used in this implementation).
    * @param source
    *   The unit to be moved (not used in this implementation).
    * @throws Exception
    *   always thrown to indicate this is not a move action.
    */
  override def doMoveByUnit(target: Target, source: IUnit): Unit =
    throw Exception("This action is not the move action")

}
