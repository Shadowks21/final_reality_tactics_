package model.units.characters.magic
import api.Target
import model.actions.IAction
import model.exceptions.PositiveHp

/**
 * Class representing a White Wizard in the game.
 *
 * @param name Name of the White Wizard.
 * @param hp Health points of the White Wizard.
 * @param defense Defense of the White Wizard.
 * @param weight Weight of the White Wizard.
 * @param unit_id Unique identifier for the White Wizard.
 * @param mana Mana points of the White Wizard.
 */
class WhiteWizard(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int, mana: Int) extends MagicCharacter(name, hp, defense, weight, unit_id, mana) {
  
  /**
   * doAction method. This method receives an action and a target and executes the action on the target by a white wizard.
   * @param action The action to be executed
   * @param target The target of the action
   */
  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByWhiteWizard(target, this)
  }
}

