package model.usable.weapons.normal

import model.units.characters.ICharacter
import model.usable.weapons.AbstractWeapon


/**
 * Class representing a Bow weapon in the game. This class extends the AbstractWeapon class
 * and provides the specific implementation for a bow.
 *
 * @param name The name of the bow.
 * @param attack The attack power of the bow.
 * @param weight The weight of the bow.
 * @param owner The character that currently owns the bow.
 * @param usable_id The unique identifier for the bow.
 */
class Bow(name: String,
          attack: Int,
          weight: Int,
          owner: ICharacter,
          usable_id: Int)
  extends AbstractWeapon(name, attack, weight, owner, usable_id) {

}

