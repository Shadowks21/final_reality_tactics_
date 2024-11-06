package model.units.characters.normal

import api.Target
import model.actions.IAction
import model.exceptions.PositiveHp
import model.units.characters.AbstractCharacter

/**
 * Archer Class, extends from the AbstractCharacter abstract class.
 *
 * @param name    Name of the Archer
 * @param hp      Health points of the Archer
 * @param defense Defense of the Archer
 * @param weight  Weight of the Archer
 */
class Archer(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int) extends AbstractCharacter(name, hp, defense, weight, unit_id) {

  /**
   * doAction method. This method receives an action and a target and executes the action on the target by an archer.
   * @param action The action to be executed
   * @param target The target of the action
   */
  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByArcher(target, this)
  }
}
