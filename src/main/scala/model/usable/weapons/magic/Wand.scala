package model.usable.weapons.magic

import model.units.characters.ICharacter


/**
 * Class representing a Wand weapon in the game. This class extends the MagicWeapon class
 * and defines the characteristics specific to a wand, which includes both physical and magical 
 * attack capabilities.
 *
 * @param name The name of the wand.
 * @param attack The physical attack power of the wand.
 * @param weight The weight of the wand.
 * @param owner The character that currently owns the wand.
 * @param usable_id The unique identifier for the wand.
 * @param magic_attack The magical attack power of the wand.
 */
class Wand(name: String,
           attack: Int,
           weight: Int,
           owner: ICharacter,
           usable_id: Int,
           magic_attack: Int)
  extends MagicWeapon(name, attack, weight, owner, usable_id, magic_attack) {

}

