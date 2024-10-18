package model.units

import api.{Source, Target}
import model.actions.IAction
import model.units.characters.ICharacter
import util.Json.{*, given}

/**
 * Class Enemies. Represents the Enemies of the game.
 * @param name The name of the Unit.
 * @param hp The health points of the Unit.
 * @param defense The defense points of the Unit.
 * @param attack The attack points of the Unit.
 * @param weight The weight of the Unit.
 * @param unit_id The id of the Unit.
 */
class Enemies(name: String, hp: Int, defense: Int, private val attack: Int, weight: Int, unit_id: Int)
  extends AbstractUnit(name, hp, defense, weight, unit_id) {

  /**
   * Getter of the max value that the Enemies action bar can reach.
   * @return The max value that the action bar can reach
   */
  override def getMaxActionBar: Double = weight

  /**
   * Getter of the attack points of the Enemies.
   * @return The attack points of the Enemies
   */
  def getAttack: Int = attack

  /**
   * Provides the Json representation of the Enemies based on his id,
   * name, health points, defense points, attack points
   * and weight.
   *  @return
   *   a JSON representing the object
   */
  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("hp" -> "hp", "value" -> hp),
      JsObj("defense" -> "defense", "value" -> defense),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight))
  )

  override def doActionToEnemies(action: IAction, target: Enemies): Unit = target.receiveAction(action)
  
  override def receiveAction(action: IAction): Unit = action.doActionToEnemies(action, this)
}
