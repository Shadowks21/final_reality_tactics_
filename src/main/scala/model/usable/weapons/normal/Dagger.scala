package model.usable.weapons.normal

import model.units.characters.ICharacter
import model.usable.weapons.AbstractWeapon

/**
 * Class representing a Dagger weapon in the game. This class extends the AbstractWeapon class
 * and provides the specific implementation for a dagger.
 *
 * @param name The name of the dagger.
 * @param attack The attack power of the dagger.
 * @param weight The weight of the dagger.
 * @param owner The character that currently owns the dagger.
 * @param usable_id The unique identifier for the dagger.
 */
class Dagger(name: String,
             attack: Int,
             weight: Int,
             owner: ICharacter,
             usable_id: Int)
  extends AbstractWeapon(name, attack, weight, owner, usable_id) {

}

