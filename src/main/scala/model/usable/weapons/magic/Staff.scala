package model.usable.weapons.magic

import model.units.characters.ICharacter

/**
 * Class representing a Staff weapon in the game. This class extends the MagicWeapon class
 * and provides the specific implementation for a staff, which includes both physical and magical 
 * attack capabilities.
 *
 * @param name The name of the staff.
 * @param attack The physical attack power of the staff.
 * @param weight The weight of the staff.
 * @param owner The character that currently owns the staff.
 * @param usable_id The unique identifier for the staff.
 * @param magic_attack The magical attack power of the staff.
 */
class Staff(name: String,
            attack: Int,
            weight: Int,
            owner: ICharacter,
            usable_id: Int,
            magic_attack: Int)
  extends MagicWeapon(name, attack, weight, owner, usable_id, magic_attack) {

}

