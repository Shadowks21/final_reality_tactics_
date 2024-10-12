package model.units

import api.{Source, Target}
import model.actions.IAction
import model.units.characters.ICharacter

import java.util.Objects

/**
 * Abstract class AbstractUnit. This class implements the common methods and variables between Characters and Enemies.
 * @param name The name of the Unit.
 * @param hp The health points of the Unit.
 * @param defense The defense points of the Unit.
 * @param weight The weight of the Unit.
 * @param unit_id The id of the Unit.
 */
abstract class AbstractUnit(protected val name: String, protected var hp: Int, protected val defense: Int,
                            protected val weight: Int, protected val unit_id: Int) extends Units {

  /**
   * This variable represents the action bar of the Unit. Starts from zero for any unit.
   */
  var actionBar: Double = 0

  val actions: List[IAction] = List.empty

  val source_name: String = name

  override def findActionById(id: String): Option[IAction] = {
    val action: Option[IAction] = actions.find(_.id == id)
    action
  }

  /**
   * Getter of the name. Obtains the name of the unit.
   * @return The name of the unit.
   */
  override def getUnitName: String = name

  /**
   * Getter of the heal points. Obtains the health points of the unit.
   * @return The health points of the unit.
   */
  override def getUnitHp: Int = hp

  /**
   * Getter of the defense points. Obtains the defense points of the unit.
   *
   * @return The defense points of the unit.
   */
  override def getUnitDefense: Int = defense

  /**
   * Getter of the weight. Obtains the weight of the unit.
   *
   * @return The weight of the unit.
   */
  override def getUnitWeight: Int = weight

  /**
   * Getter of the action bar. Obtains the current value of the action bar of the unit.
   *
   * @return The value of the action bar.
   */
  override def getActionBar: Double = actionBar

  /**
   * Setter of the action bar. Updates the value of the action bar.
   *
   * @param number The new value to set for the action bar.
   */
  override def setActionBar(number: Double): Unit = actionBar = number

  /**
   * Getter of the unit ID. Obtains the unique identifier of the unit.
   *
   * @return The ID of the unit as a string.
   */
  override def id: String = unit_id.toString

  /**
   * Hash code generator for the unit. Generates a hash code based on the unit's name, 
   * health points, defense points, weight, and ID.
   *
   * @return The generated hash code of the unit.
   */
  override def hashCode: Int = Objects.hash(name, hp, defense, weight, unit_id)
  

  /**
   * Equality checker. Compares the current unit with another object to determine equality 
   * based on their hash codes.
   *
   * @param obj The object to compare with the current unit.
   * @return True if the objects are equal, false otherwise.
   */
  override def equals(obj: Any): Boolean = {
    obj match
      case m: Units => m.hashCode() == this.hashCode
      case _ => false
  }

  /**
   * String representation of the unit. Provides a string summary of the unit's name, 
   * health points, defense points, and weight.
   *
   * @return A formatted string representation of the unit.
   */
  override def toString: String = s"Name: ${name}, Hp: ${hp}, Defense: ${defense}, Weight: ${weight}"

  override def doAction(action: IAction, target: Target): Unit = target.receiveAction(action, this)

  override def doActionToEnemies(action: IAction, target: Enemies): Unit = target.receiveAction(action, this)

  override def doActionToCharacter(action: IAction, target: ICharacter): Unit = target.receiveAction(action, this)
}
