package model.units.characters.normal

import api.Target
import model.actions.IAction
import model.exceptions.PositiveHp
import model.units.characters.AbstractCharacter

/**
 * Knight Class, extends from the AbstractCharacter abstract class.
 *
 * @param name Name of the Knight
 * @param hp Health points of the Knight
 * @param defense Defense of the Knight
 * @param weight Weight of the Knight
 */
class Knight(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int) extends AbstractCharacter(name, hp, defense, weight, unit_id) {
  
  /**
   * doAction method. This method receives an action and a target and executes the action on the target by a knight.
   * @param action The action to be executed
   * @param target The target of the action
   */
  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByKnight(target, this)
  }
}
