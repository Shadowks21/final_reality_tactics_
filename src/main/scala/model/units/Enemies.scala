package model.units

import api.Target
import model.actions.IAction
import model.units.characters.magic.IMagicCharacter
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
  override def getAttack: Int = attack

  override def receivePurification(source: IMagicCharacter): Unit = {
    positiveHP()
    setHp(this.getUnitHp - (this.getUnitHp * 0.15).toInt - (source.getCurrentMD >> 1))
    source.setMana(source.getCharacterMana - 25)
    if (source.getUsedPowerUp) source.resetMD()
  }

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
      JsObj("hp" -> "hp", "value" -> hp),
      JsObj("defense" -> "defense", "value" -> defense),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight))
  )

  override def doAction(action: IAction, target: Target): Unit = {
    positiveHP()
    action.doActionByEnemies(target, this)
  }
  
}
