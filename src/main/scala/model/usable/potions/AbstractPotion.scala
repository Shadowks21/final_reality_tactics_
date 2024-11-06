package model.usable.potions

import model.exceptions.NotSourceForThisAction
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.AbstractUsable
import util.Json.{*, given}

import java.util.Objects

/**
 * Abstract class representing every potion in the game. This class serves as a blueprint for all specific 
 * types of potions, providing common functionality and attributes.
 *
 * @param name The name of the potion.
 * @param usable_id The unique identifier for the potion.
 */
abstract class AbstractPotion(name: String, usable_id: Int) extends AbstractUsable(name, usable_id) with Potion {

  /**
   * Converts the potion object to a JSON representation.
   * @return A JSON object containing the id and name of the potion.
   */
  override def toJson: JsObj = JsObj("id" -> id, "name" -> name)

  /**
   * Computes the hash code for the potion based on its attributes.
   * @return The computed hash code.
   */
  override def hashCode(): Int = Objects.hash(name, usable_id)

  /**
   * Checks equality between this potion and another object.
   * @param obj The object to compare with.
   * @return True if the object is a potion and has the same attributes, otherwise false.
   */
  override def equals(obj: Any): Boolean = {
    obj match {
      case m: Potion => m.## == this.##
      case _ => false
    }
  }

  /**
   * Throws an exception indicating that non-magic units cannot use a particular potion.
   */
  protected def cantUseThisPotion(): Unit = {
    throw new NotSourceForThisAction("Units who are not magic can't use this potion")
  }
  
  /**
   * Throws an exception indicating that a potion is not a weapon that a White Wizard can set.
   * @param source The White Wizard attempting to set the weapon.
   */
  override def SetWeaponByWhiteWizard(source: WhiteWizard): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that a potion is not a weapon that a Archer can set.
   * @param source The Archer attempting to set the weapon.
   */
  override def SetWeaponByArcher(source: Archer): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that a potion is not a weapon that a Thief can set.
   * @param source The Thief attempting to set the weapon.
   */
  override def SetWeaponByThief(source: Thief): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that a potion is not a weapon that a Knight can set.
   * @param source The Knight attempting to set the weapon.
   */
  override def SetWeaponByKnight(source: Knight): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception indicating that a potion is not a weapon that a Black Magician can set.
   * @param source The Black Magician attempting to set the weapon.
   */
  override def SetWeaponByBlackMagician(source: BlackMagician): Unit = DD_exceptionsTarget()
}
