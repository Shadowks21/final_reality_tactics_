package model.units.characters.magic

import model.units.characters.AbstractCharacter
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
abstract class MagicCharacter(name: String, hp: Int, defense: Int, weight: Int, unit_id: Int, val mana: Int)
  extends AbstractCharacter(name, hp, defense, weight, unit_id) with IMagicCharacter {

  /**
   * Getter for the character's mana points.
   * @return The mana points of the magical character.
   */
  override def getCharacterMana: Int = mana

  /**
   * Converts the MagicCharacter object into a JSON representation.
   * @return A JsObj containing the character's attributes in a structured JSON format.
   */
  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("hp" -> "hp", "value" -> hp),
        JsObj("defense" -> "defense", "value" -> defense),
        JsObj("weight" -> "weight", "value" -> weight),
        JsObj("mana" -> "mana", "value" -> mana)),
      "img" -> s"${name}.gif"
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
  override def toString: String = s"Name: ${name}, Hp: ${hp}, Defense: ${defense}, Weight: ${weight}, Mana: ${mana}"
}

