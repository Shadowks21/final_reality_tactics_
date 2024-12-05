package model.actions

import api.{GameObject, Target}
import model.units.{Enemy, IUnit}
import model.units.characters.magic.{BlackMage, WhiteMage}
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
  def doActionByEnemies(target: Target, source: Enemy): Unit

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
   * Action doer for WhiteMage.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByWhiteWizard(target: Target, source: WhiteMage): Unit
  
  /**
   * Action doer for BlackMage.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doActionByBlackMagician(target: Target, source: BlackMage): Unit
  
  /**
   * Move action doer for Units.
   * @param target the target of the action.
   * @param source the source of the action.
   */
  def doMoveByUnit(target: Target, source: IUnit): Unit
  
}

