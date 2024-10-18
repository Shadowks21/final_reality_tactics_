package model.actions

import api.{GameObject, Source, Target}
import util.SprayJson.JsObj


/**
 * Trait representing an action in the game. Extends from GameObject.
 * Actions are activities that characters can perform during gameplay, such as attacks, spells, or other abilities.
 * Each action has a unique name and identifier.
 */
trait IAction extends GameObject{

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
  
  def id: String
  
  def toJson: JsObj
  
}

