package model.actions

import api.{GameObject, Target}
import model.units.{Enemies, Units}
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}


/**
 * Trait representing an action in the game. Extends from GameObject.
 * Actions are activities that characters can perform during gameplay, such as attacks, spells, or other abilities.
 * Each action has a unique name and identifier.
 */
trait IAction extends GameObject {

  /**
   * The name of the action. 
   * This represents what the action does, such as "Attack", "Heal", etc.
   */
  protected val name: String

  /**
   * Unique identifier for the action.
   * This ID is used to distinguish between different actions in the game.
   */
  protected val action_id: Int

  /**
   * Getter for the action's name.
   *
   * @return The name of the action.
   */
  def getActionName: String
  
  /**
   * Action doer for Enemies.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByEnemies(target: Target, source: Enemies): Unit

  /**
   * Action doer for Knight.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByKnight(target: Target, source: Knight): Unit
  
  /**
   * Action doer for Archer.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByArcher(target: Target, source: Archer): Unit
  
  /**
   * Action doer for Thief.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByThief(target: Target, source: Thief): Unit

  /**
   * Action doer for WhiteWizard.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByWhiteWizard(target: Target, source: WhiteWizard): Unit
  
  /**
   * Action doer for BlackMagician.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByBlackMagician(target: Target, source: BlackMagician): Unit
  
  /**
   * Move action doer for Units.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doMoveByUnit(target: Target, source: Units): Unit
  
}

