package model.units.characters

import api.{Source, Target}
import model.actions.IAction
import model.units.characters.magic.IMagicCharacter
import model.units.{AbstractUnit, Units}
import model.usable.Usable
import model.usable.weapons.Weapon
import util.Json.{*, given}

/**
 * Abstract class representing characters in the game. Inherits from AbstractUnit and implements the ICharacter trait.
 *
 * @param name    Name of the character.
 * @param hp      Health points of the character.
 * @param defense Defense of the character.
 * @param weight  Weight of the character.
 * @param unit_id Unique identifier for the unit.
 */
abstract class AbstractCharacter(name: String, hp: Int, defense: Int,
                                 weight: Int, unit_id: Int)
  extends AbstractUnit(name, hp, defense, weight, unit_id) with ICharacter {

  /**
   * Private variable holding the weapon equipped by the character, if any.
   * Initially, it is None (no weapon equipped).
   */
  protected var weapon: Option[Weapon] = None

  /**
   * Private variable representing the character's inventory, containing a list of usable items.
   * Initially, the inventory is empty.
   */
  protected var inventory: List[Usable] = List.empty

  /**
   * The current magic damage value of the character.
   * This value is initially set to 0 and can be modified when a weapon is equipped.
   */
  protected var current_magicDamage: Int = 0

  /**
   * Getter for the character's weapon.
   * @return An Option containing the weapon if equipped, or None if no weapon is equipped.
   */
  override def getWeapon: Option[Weapon] = weapon

  /**
   * Getter for the character's inventory.
   * @return A list of usable items in the character's inventory.
   */
  override def getInventory: List[Usable] = inventory
  
  /**
   * Getter for the character's attack value.
   * If a weapon is equipped, returns the weapon's attack value.
   * Otherwise, returns 0.
   * @return The attack value of the character.
   */
  override def getAttack: Int = {
    if (weapon.isDefined) {
      weapon.get.getWeaponAttack
    } else 0
  }

  /**
   * Getter for the character's maximum action bar value. This value is calculated based on the character's weight,
   * with an additional factor if a weapon is equipped (half the weapon's weight is added).
   * @return The maximum action bar value as a Double.
   */
  override def getMaxActionBar: Double = {
    if (weapon.isDefined) {
      weight + 0.5 * weapon.get.getWeaponWeight
    } else weight
  }

  /**
   * Temporary setter of the weapon that the Character can use. This function is made it for the test
   * @param w The weapon to be equipped by the character.
   */
  override def setWeapon(w: Weapon): Unit = {
    weapon = Some(w)
    inventory = inventory :+ w
    if (weapon.get.isMagic) {
      current_magicDamage = weapon.get.getWeaponMana
    }
  }

  /**
   * Throws an exception indicating that the unit is not a target for purification.
   *
   * @param source The magic character attempting to purify the unit.
   */
  override def receivePurification(source: IMagicCharacter): Unit = DD_exceptionsTarget()

  /**
   * Handles the reception of a recovery action from a magic character.
   * Increases the unit's health points by 20% of its maximum health points plus a quarter of the source's current magic damage.
   * Reduces the source's mana by 15 points. If the source has used a power-up, it resets the source's magic damage.
   *
   * @param source The magic character performing the recovery action.
   */
  override def receiveRecovery(source: IMagicCharacter): Unit = {
    positiveHP()
    setHp(this.getUnitHp + (this.getMaxHp * 0.20).toInt + (source.getCurrentMD >> 2))
    source.setMana(source.getCharacterMana - 15)
    if (source.getUsedPowerUp) source.resetMD()
  }

  /**
   * Converts the character's data into a JSON object, including ID, name, health points, defense, and weight.
   * The image URL is constructed based on the character's name.
   * @return A JsObj representing the character's data in JSON format.
   */
  override def toJson: JsObj = {
    JsObj(
      "id" -> id,
      "attributes" -> JsArr(
        JsObj("name" -> "name", "value" -> name),
        JsObj("hp" -> "hp", "value" -> hp),
        JsObj("defense" -> "defense", "value" -> defense),
        JsObj("weight" -> "weight", "value" -> weight)
      ),
      "img" -> s"$name.gif"
    )
  }
}
