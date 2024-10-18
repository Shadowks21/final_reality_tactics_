package model.actions.withusable

/**
 * Represents an action for setting a weapon to a character.
 * Extends the ActionWithUsable class, inheriting its behavior for managing usable objects.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
class SetWeapon(name: String, action_id: Int) extends ActionWithUsable(name, action_id) {

  override def receiveAction(a: IActionWU): Unit = ???
}



