package model.actions.withoutusable

import api.Target
import model.exceptions.NotInPanel
import model.units.{Enemies, Units}
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}

/**
 * Class representing the Move action in the game. This action does not involve any usable objects,
 * and it extends the ActionWithOutUsable abstract class.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
class Move(name: String, action_id: Int) extends ActionWithOutUsable(name, action_id) {

  /**
   * Moves a unit to a target location.
   * Ensures the unit is in a panel before moving.
   *
   * @param target The target location to move the unit to.
   * @param source The unit to be moved.
   * @throws NotInPanel if the unit is not in a panel.
   */
  override def doMoveByUnit(target: Target, source: Units): Unit = {
    if (source.getPanel.isDefined) target.receiveMove(source, source.getPanel.get)
    else throw new NotInPanel()
  }
  
  /**
   * Moves a black magician to a target location.
   *
   * @param target The target location to move the black magician to.
   * @param source The black magician to be moved.
   */
  override def doActionByBlackMagician(target: Target, source: BlackMagician): Unit = doMoveByUnit(target, source)

  /**
   * Moves a white wizard to a target location.
   *
   * @param target The target location to move the white wizard to.
   * @param source The white wizard to be moved.
   */
  override def doActionByWhiteWizard(target: Target, source: WhiteWizard): Unit = doMoveByUnit(target, source)

  /**
   * Moves an archer to a target location.
   *
   * @param target The target location to move the archer to.
   * @param source The archer to be moved.
   */
  override def doActionByArcher(target: Target, source: Archer): Unit = doMoveByUnit(target, source)

  /**
   * Moves a knight to a target location.
   *
   * @param target The target location to move the knight to.
   * @param source The knight to be moved.
   */
  override def doActionByKnight(target: Target, source: Knight): Unit = doMoveByUnit(target, source)

  /**
   * Moves a thief to a target location.
   *
   * @param target The target location to move the thief to.
   * @param source The thief to be moved.
   */
  override def doActionByThief(target: Target, source: Thief): Unit = doMoveByUnit(target, source)

  /**
   * Moves enemies to a target location.
   *
   * @param target The target location to move the enemies to.
   * @param source The enemies to be moved.
   */
  override def doActionByEnemies(target: Target, source: Enemies): Unit = doMoveByUnit(target, source)

}

