package model.usable
import model.exceptions.NotTargetForThisAction
import model.panel.Panels
import model.units.IUnit
import model.units.characters.magic.IMagicCharacter

import java.util.Objects

/**
 * Abstract class that represents a usable item in the game.
 * @param name The name of the usable item.
 * @param usable_id The unique identifier for the usable item.
 */
abstract class AbstractUsable(protected val name: String, protected val usable_id: Int) extends Usable {
  /**
   * Getter for the name of the usable item.
   *
   * @return The name of the usable item.
   */
  def getUsableName: String = name

  /**
   * Getter for the unique identifier of the weapon.
   *
   * @return The unique identifier as a string.
   */
  override def id: String = usable_id.toString

  /**
   * Method that throws an exception when the target of the action is not valid.
   * @throws NotTargetForThisAction if the target is not valid for the action.
   */
  override def DD_exceptionsTarget(): Unit = {
    throw new NotTargetForThisAction("A usable is not a target of this action")
  }

  /**
   * Method that throws an exception because a usable is not a unit.
   * @param source The unit performing the attack.
   */
  override def receiveAttack(source: IUnit): Unit = DD_exceptionsTarget()
  
  /**
   * Method that throws an exception because a usable is not a panel.
   * @param source The unit performing the move.
   */
  override def receiveMove(source: IUnit, origin: Panels): Unit = DD_exceptionsTarget()
  
  /**
   * Method that throws an exception because a usable is not a potion.
   * @param source The magic character performing the purification spell.
   */
  override def receivePurification(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Method that throws an exception because a usable is not a panel.
   * @param source The magic character performing the meteorite spell.
   */
  override def receiveMeteorite(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Method that throws an exception because a usable is not a unit.
   * @param source The magic character performing the thunder spell.
   */
  override def receiveRecovery(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Method that throws an exception because a usable is not a unit.
   * @param source The magic character performing the thunder spell.
   */
  override def receiveThunder(source: IMagicCharacter): Unit = DD_exceptionsTarget()
  
  /**
   * Checks equality between this weapon and another object.
   *
   * @param obj The object to compare with.
   * @return True if the object is a weapon and has the same attributes, otherwise false.
   */
  override def equals(obj: Any): Boolean = {
    obj match {
      case m: Usable => m.## == this.##
      case _ => false
    }
  }
}
