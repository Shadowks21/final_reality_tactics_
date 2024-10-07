package model.usable.weapons.normal

import model.units.characters.ICharacter
import model.usable.weapons.AbstractWeapon

/**
 * Class representing a Sword weapon in the game. This class extends the AbstractWeapon class
 * and provides the specific implementation for a sword.
 *
 * @param name The name of the sword.
 * @param attack The attack power of the sword.
 * @param weight The weight of the sword.
 * @param owner The character that currently owns the sword.
 * @param usable_id The unique identifier for the sword.
 */
class Sword(name: String,
            attack: Int,
            weight: Int,
            owner: ICharacter,
            usable_id: Int) extends AbstractWeapon(name, attack, weight, owner, usable_id) {

}

