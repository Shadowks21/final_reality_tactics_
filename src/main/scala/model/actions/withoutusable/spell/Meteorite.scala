package model.actions.withoutusable.spell

import api.Target
import model.exceptions.NotEnoughMana
import model.units.characters.magic.{BlackMagician, IMagicCharacter}
import model.panel.Panels

/**
 * Class representing the Meteorite action in the game. This action does not involve any usable objects,
 * and it extends the ActionWithOutUsable abstract class.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
class Meteorite(name: String, action_id: Int) extends BlackSpells(name, action_id) {
  
  /**
   * Checks if the source has enough mana to perform the Meteorite spell.
   *
   * @param source The magic character attempting to perform the spell.
   * @throws NotEnoughMana if the source does not have enough mana.
   */
  override def NoEnoughMana(source: IMagicCharacter): Unit = {
    if (source.getCharacterMana < 50) throw new NotEnoughMana
  }
  
  /**
   * Performs the Meteorite spell action by a black magician.
   *
   * @param target The target of the Meteorite spell.
   * @param source The black magician performing the spell.
   * @throws NotWeaponEquipped if the source does not have a weapon equipped.
   * @throws NotMagic          if the source does not have a magic weapon equipped.
   * @throws NotEnoughMana     if the source does not have enough mana.
   */
  override def doActionByBlackMagician(target: Target, source: BlackMagician): Unit = {
    weaponRequired(source)
    magicWeaponRequired(source)
    NoEnoughMana(source)
    target.receiveMeteorite(source)
  }
}

