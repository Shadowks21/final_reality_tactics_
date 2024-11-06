package model.units

import model.actions.IAction
import model.exceptions.{NotMagic, NotSourceForThisAction, NotTargetForThisAction, PositiveHp}
import model.panel.Panels
import model.units.characters.ICharacter
import model.units.characters.magic.{BlackMagician, IMagicCharacter, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import java.util.Objects
import scala.language.postfixOps

/**
 * Abstract class AbstractUnit. This class implements the common methods and variables between Characters and Enemies.
 * @param name The name of the Unit.
 * @param hp The health points of the Unit.
 * @param defense The defense points of the Unit.
 * @param weight The weight of the Unit.
 * @param unit_id The id of the Unit.
 */
abstract class AbstractUnit(protected val name: String, protected var hp: Int, protected var defense: Int,
                            protected val weight: Int, protected val unit_id: Int) extends Units {

  /**
   * This variable represents the action bar of the Unit. Starts from zero for any unit.
   */
  var actionBar: Double = 0

  /**
   * This variable represents the actions available to the Unit.
   */
  var actions: Vector[IAction] = Vector.empty

  /**
   * This variable represents the maximum health points of the Unit.
   */
  val maxHp: Int = hp

  /**
   * This variable represents the panel on which the Unit is currently located.
   */
  var panel: Option[Panels] = None

  /**
   * This variable indicates whether the Unit is alive.
   */
  var isAlive: Boolean = hp > 0

  /**
   * Getter for the name. Obtains the name of the unit.
   * @return The name of the unit.
   */
  override def getUnitName: String = name

  /**
   * Getter for the health points. Obtains the health points of the unit.
   * @return The health points of the unit.
   */
  override def getUnitHp: Int = hp

  /**
   * Getter for the max health points of the unit.
   * @return The max health points of the unit.
   */
  override def getMaxHp: Int = maxHp

  /**
   * Getter for the defense points. Obtains the defense points of the unit.
   * @return The defense points of the unit.
   */
  override def getUnitDefense: Int = defense

  /**
   * Getter for the weight. Obtains the weight of the unit.
   * @return The weight of the unit.
   */
  override def getUnitWeight: Int = weight

  /**
   * Getter for the action bar. Obtains the current value of the action bar of the unit.
   * @return The value of the action bar.
   */
  override def getActionBar: Double = actionBar

  /**
   * Getter for the alive status. Indicates whether the unit is alive.
   * @return True if the unit is alive, false otherwise.
   */
  override def getAlive: Boolean = isAlive

  /**
   * Getter for the panel. Obtains the panel on which the unit is currently located.
   * @return An option containing the panel if the unit is on a panel, None otherwise.
   */
  override def getPanel: Option[Panels] = panel

  /**
   * Getter for the actions. Obtains the actions available to the unit.
   * @return A vector of actions available to the unit.
   */
  override def getActions: Vector[IAction] = actions

  /**
   * Setter for the health points. Updates the value of the health points.
   * @param h The new value to set for the health points.
   */
  override def setHp(h: Int): Unit = {
    if (h <= 0) {
      hp = 0
      isAlive = false
    } else {
      isAlive = true
      hp = if (h > maxHp) maxHp else h
    }
  }

  /**
   * Setter for the action bar. Updates the value of the action bar.
   * @param number The new value to set for the action bar.
   */
  override def setActionBar(number: Double): Unit = actionBar = number

  /**
   * Setter for the panel. Updates the panel on which the unit is located.
   * @param p An option containing the new panel for the unit.
   */
  override def setPanel(p: Option[Panels]): Unit = panel = p

  /**
   * Setter for the actions. Updates the actions available to the unit.
   * @param a A vector of new actions available to the unit.
   */
  override def setActions(a: Vector[IAction]): Unit = actions = a

  /**
   * Setter for the defense points. Updates the value of the defense points.
   * @param d The new value to set for the defense points.
   */
  override def setDefense(d: Int): Unit = defense = d

  /**
   * Getter for the unit ID. Obtains the unique identifier of the unit.
   * @return The ID of the unit as a string.
   */
  override def id: String = unit_id.toString

  /**
   * Hash code generator for the unit. Generates a hash code based on the unit's name,
   * health points, defense points, weight, and ID.
   * @return The generated hash code of the unit.
   */
  override def hashCode: Int = Objects.hash(name, hp, defense, weight, unit_id)

  /**
   * Equality checker. Compares the current unit with another object to determine equality
   * based on their hash codes.
   * @param obj The object to compare with the current unit.
   * @return True if the objects are equal, false otherwise.
   */
  override def equals(obj: Any): Boolean = {
    obj match {
      case m: ICharacter => m.hashCode() == this.hashCode
      case _ => false
    }
  }

  /**
   * String representation of the unit. Provides a string summary of the unit's name,
   * health points, defense points, and weight.
   * @return A formatted string representation of the unit.
   */
  override def toString: String = s"Name: $name, Hp: $hp, Defense: $defense, Weight: $weight"

  /**
   * Finds an action by its ID.
   *
   * @param id The ID of the action to find.
   * @return An option containing the action if found, None otherwise.
   */
  override def findActionById(id: String): Option[IAction] = actions.find(_.id == id)

  /**
   * Checks if the unit has positive health points. Throws an exception if the unit is not alive.
   */
  protected def positiveHP(): Unit = {
    if (!isAlive) throw new PositiveHp
  }

  /**
   * Throws an exception indicating that the unit is not a source for this action.
   * @throws NotSourceForThisAction If the unit is not a source for the action.
   */
  override def DD_exceptionsSource(): Unit = {
    throw new NotSourceForThisAction("This unit is not a source for this action")
  }

  /**
   * Throws an exception indicating that the unit is not a target for this action.
   * @throws NotTargetForThisAction If the unit is not a target for the action.
   */
  override def DD_exceptionsTarget(): Unit = {
    throw new NotTargetForThisAction("This unit is not a target for this action")
  }

  /**
   * Throws an exception indicating that the unit is not a target for consume potion by a magic character.
   *
   * @param source The magic character attempting to consume a potion.
   */
  override def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for consume potion by a common unit.
   *
   * @param source The unit attempting to consume a potion.
   */
  override def ConsumePotionUnits(source: Units): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for set weapon by black magician.
   *
   * @param source The black magician attempting to set a weapon.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for set weapon by white wizard.
   *
   * @param source The white wizard attempting to set a weapon.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for set weapon by archer.
   *
   * @param source The archer attempting to set a weapon.
   */
  override def SetWeaponByArcher(source: Archer): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for set weapon by knight.
   *
   * @param source The knight attempting to set a weapon.
   */
  override def SetWeaponByKnight(source: Knight): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for set weapon by thief.
   *
   * @param source The thief attempting to set a weapon.
   */
  override def SetWeaponByThief(source: Thief): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for move action.
   *
   * @param source The unit attempting to move.
   * @param origin The panel from which the unit is moving.
   */
  override def receiveMove(source: Units, origin: Panels): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that the unit is not a target for meteorite action.
   *
   * @param source The magic character attempting to cast a meteorite.
   */
  override def receiveMeteorite(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Handles the reception of a thunder attack from a magic character.
   * @param source The magic character performing the thunder attack.
   */
  override def receiveThunder(source: IMagicCharacter): Unit = {
    positiveHP()
    setHp(this.getUnitHp - source.getCurrentMD)
    source.setMana(source.getCharacterMana - 20)
    if (source.getUsedPowerUp) source.resetMD()
  }

  /**
   * Handles the reception of a physical attack from another unit.
   * @param source The unit performing the attack.
   */
  override def receiveAttack(source: Units): Unit = {
    positiveHP()
    setHp(this.getUnitHp - (source.getAttack - source.getUnitDefense))
  }
}
