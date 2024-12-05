package model.units

import api.Target
import model.actions.IAction
import model.actions.withoutusable.{Attack, Move}
import model.units.characters.magic.IMagicCharacter
import util.Json.{*, given}

import java.util.Objects

/**
 * Class Enemies. Represents the Enemies of the game.
 * @param name The name of the Unit.
 * @param hp The health points of the Unit.
 * @param defense The defense points of the Unit.
 * @param attack The attack points of the Unit.
 * @param weight The weight of the Unit.
 * @param unit_id The id of the Unit.
 */
class Enemy(name: String, hp: Int, defense: Int, weight: Int, private val attack: Int, unit_id: Int)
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
  override def getAttack: Int = attack

  /** 
   * Performs the enemy receiving the purification spell.
   * @param source The magic character performing the purification action.
   */
  override def receivePurification(source: IMagicCharacter): Unit = {
    positiveHP()
    setHp(this.getUnitHp - (this.getUnitHp * 0.15).toInt - (source.getCurrentMD >> 1))
    source.setMana(source.getCharacterMana - 25)
    if (source.getUsedPowerUp) source.resetMD()
  }
  
  /**
   * Throws an exception because an enemy can't receive the Recovery spell.
   * @param source The magic character performing the recovery action.
   */
  override def receiveRecovery(source: IMagicCharacter): Unit = DD_exceptionsTarget()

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
      JsObj("name" -> "hp", "value" -> hp),
      JsObj("name" -> "defense", "value" -> defense),
      JsObj("name" -> "attack", "value" -> attack),
      JsObj("name" -> "weight", "value" -> weight)),
    "img" -> s"$name.gif"
  )

  /**
   * Creates a unique hash code for the Enemies based on his name, health points, defense points, attack points, weight and his unit id.
   *  @return The generated hash code of the enemy.
   */
  override def hashCode: Int = Objects.hash(name, hp, defense, attack, weight, unit_id)
  
  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByEnemies(target, this)
  }

  /**
   * Getter of the actions that the Enemies can perform.
   */
  override val actions: List[IAction] = List(Move("Move", 2), Attack("Attack", 4))
}
