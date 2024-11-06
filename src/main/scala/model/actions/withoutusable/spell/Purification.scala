package model.actions.withoutusable.spell
import api.Target
import model.exceptions.NotEnoughMana
import model.units.characters.magic.{IMagicCharacter, WhiteWizard}

/**
 * Class representing the Purification action in the game. This action does not involve any usable objects,
 * and it extends the WhiteSpells abstract class.
 *
 * @param name The name of the action.
 * @param action_id The unique identifier for the action.
 */
class Purification(name: String, action_id: Int) extends WhiteSpells(name, action_id){

  /**
   * Checks if the source has enough mana to perform the purification spell.
   *
   * @param source The magic character attempting to perform the spell.
   * @throws NotEnoughMana if the source does not have enough mana.
   */
  override def NoEnoughMana(source: IMagicCharacter): Unit = {
    if (source.getCharacterMana < 25) throw new NotEnoughMana
  }
  
  /**
   * Performs the purification spell action by a white wizard.
   *
   * @param target The target of the purification spell.
   * @param source The white wizard performing the spell.
   * @throws NotWeaponEquipped if the source does not have a weapon equipped.
   * @throws NotMagic          if the source does not have a magic weapon equipped.
   * @throws NotEnoughMana     if the source does not have enough mana.
   */
  override def doActionByWhiteWizard(target: Target, source: WhiteWizard): Unit = {
    weaponRequired(source)
    magicWeaponRequired(source)
    NoEnoughMana(source)
    target.receivePurification(source)
  }
}
