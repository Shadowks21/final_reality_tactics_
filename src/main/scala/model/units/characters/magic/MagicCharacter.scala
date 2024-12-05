package model.units.characters.magic

import model.units.characters.AbstractCharacter
import model.usable.weapons.magic.IMagicWeapon
import util.Json.{*, given}

import java.util.Objects

/**
 * Abstract class representing a magical character in the game. Extends the AbstractCharacter class and 
 * implements the IMagicCharacter trait to include mana functionality.
 *
 * @param name The name of the magical character.
 * @param hp The health points of the magical character.
 * @param defense The defense points of the magical character.
 * @param weight The weight of the magical character.
 * @param unit_id The unique identifier of the unit.
 * @param mana The mana points of the magical character.
 */
abstract class MagicCharacter(name: String, hp: Int, defense: Int, weight: Int, var mana: Int, unit_id: Int)
  extends AbstractCharacter(name, hp, defense, weight, unit_id) with IMagicCharacter {

  /**
   * The maximum mana points of the magical character.
   */
  val max_mana: Int = mana
  
  /**
   * Indicates whether the character has used a power-up.
   */
  var usedPowerUp: Boolean = false
  
  /**
   * Getter for the character's mana points.
   * @return The mana points of the magical character.
   */
  override def getCharacterMana: Int = mana
  
  /**
   * Setter for the character's mana points.
   *
   * @param m The new mana points of the character.
   */
  def setMana(m: Int): Unit = {
    if (m <= 0) mana = 0
    else if (m >= max_mana) mana = max_mana
    else mana = m
  }
  
  /**
   * Getter for the maximum mana points of the character.
   * @return The maximum mana points of the character.
   */
  def getMaxMana: Int = max_mana
  
  /**
   * Getter for the current magic damage.
   * @return The current magic damage.
   */
  override def getCurrentMD: Int = current_magicDamage
  
  /**
   * Setter for the current magic damage.
   * @param mana The new magic damage.
   */
  override def setCurrentMD(mana: Int): Unit = current_magicDamage = mana
  
  /**
   * Getter for the used power-up status.
   * @return True if the character has used a power-up, false otherwise.
   */
  override def getUsedPowerUp: Boolean = usedPowerUp
  
  /**
   * Setter for the used power-up status.
   * @param b The new status of the used power-up.
   */
  override def setUsedPowerUp(b: Boolean): Unit = usedPowerUp = b
  
  /**
   * Resets the magic damage to the weapon's mana value and sets usedPowerUp to false.
   */
  def resetMD(): Unit = {
    val weaponUsed = weapon.get
    weaponUsed match {
      case weaponUsed: IMagicWeapon => current_magicDamage = weaponUsed.getMagicAttack
      case _ =>
    }
    usedPowerUp = false
  }
  
  
  /**
   * Converts the MagicCharacter object into a JSON representation.
   * @return A JsObj containing the character's attributes in a structured JSON format.
   */
  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("name" -> "hp", "value" -> hp),
        JsObj("name" -> "defense", "value" -> defense),
        JsObj("name" -> "weight", "value" -> weight),
        JsObj("name" -> "mana", "value" -> mana)),
      "img" -> s"$name.gif"
    )
  }

  /**
   * Overrides the hashCode method to generate a unique hash code based on the character's attributes.
   * @return The hash code of the magical character.
   */
  override def hashCode: Int = Objects.hash(name, hp, defense, weight, unit_id, mana)

  /**
   * Converts the MagicCharacter object into a string representation.
   * @return A string containing the name, health points, defense, weight, and mana of the character.
   */
  override def toString: String = s"Name: $name, Hp: $hp, Defense: $defense, Weight: $weight, Mana: $mana"
  
  
}

