package model.usable.weapons

import model.units.Units
import model.units.characters.ICharacter
import model.units.characters.magic.IMagicCharacter
import model.usable.AbstractUsable
import util.Json.{*, given}

import java.util.Objects


/**
 * Abstract class representing a weapon in the game. This class serves as a blueprint for all specific 
 * types of weapons, providing common attributes and methods.
 *
 * @param name The name of the weapon.
 * @param attack The attack power of the weapon.
 * @param weight The weight of the weapon.
 * @param usable_id The unique identifier for the weapon.
 */
abstract class AbstractWeapon(name: String, protected val attack: Int, protected val weight: Int, protected var owner: Option[ICharacter],
                              usable_id: Int)
  extends AbstractUsable(name, usable_id) with Weapon {
  
  /**
   * Getter for the attack power of the weapon.
   * @return The attack power.
   */
  override def getWeaponAttack: Int = attack

  /**
   * Getter for the weight of the weapon.
   * @return The weight of the weapon.
   */
  override def getWeaponWeight: Int = weight

  /**
   * Getter for the owner of the weapon.
   * @return The character that owns the weapon.
   */
  override def getOwner: Option[ICharacter] = owner
  
  /**
   * Setter for the owner of the weapon.
   * @param o The new owner of the weapon.
   */
  override def setOwner(o: ICharacter): Unit = owner = Some(o)

  /**
   * Converts the weapon object to a JSON representation.
   * @return A JSON object containing the id, name, attack, and weight of the weapon.
   */
  override def toJson: JsObj = JsObj(
    "id" -> id,
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> name),
      JsObj("attack" -> "attack", "value" -> attack),
      JsObj("weight" -> "weight", "value" -> weight)
    )
  )

  /**
   * Computes the hash code for the weapon based on its attributes.
   * @return The computed hash code.
   */
  override def hashCode(): Int = Objects.hash(name, attack, weight, owner, usable_id)

  /**
   * Checks equality between this weapon and another object.
   * @param obj The object to compare with.
   * @return True if the object is a weapon and has the same attributes, otherwise false.
   */
  override def equals(obj: Any): Boolean = {
    obj match {
      case m: Weapon => m.## == this.##
      case _ => false
    }
  }
  
  /**
   * Throws an exception indicating that the unit cannot equip the chosen weapon.
   * @throws Exception if the unit cannot equip the weapon.
   */
  def cantEquipWeapon(): Unit = {
    throw new Exception("This unit can't equip the choose weapon")
  }
  
  /**
   * Throws an exception because a weapon cannot consume a potion by a magic character.
   * @param source The magic character attempting to consume the potion.
   * @throws NotTargetForThisAction if the action is not valid for the target.
   */
  override def ConsumePotionMagicCharacter(source: IMagicCharacter): Unit = DD_exceptionsTarget()
  
  /**
   * Throws an exception because a weapon cannot consume a potion by a unit.
   * @param source The unit attempting to consume the potion.
   * @throws NotTargetForThisAction if the action is not valid for the target.
   */
  override def ConsumePotionUnits(source: Units): Unit = DD_exceptionsTarget()
}

