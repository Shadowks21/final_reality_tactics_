package model.actions.withusable


/**
 * Represents an attack action in the game.
 * Extends the ActionWithUsable class, inheriting its behavior for managing usable objects, such as weapons or abilities, during an attack.
 *
 * @param name The name of the attack action.
 * @param action_id The unique identifier for the attack action.
 */
class Attack(name: String, action_id: Int) extends ActionWithUsable(name, action_id) {

}
