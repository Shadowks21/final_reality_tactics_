package model.factory.usable.weapon

import model.factory.usable.AbstractUsableFactory
import model.usable.weapons.magic.Wand

/**
 * WandFactory is a factory for creating Wand objects. The values are set to default values for simplify the initialization.
 * @param name Name of the Wand
 * @param attack Attack power of the Wand
 * @param weight Weight of the Wand
 * @param magicAttack Magic attack power of the Wand
 */
class WandFactory(val name: String = "Wonder Wand", val attack: Int = 68, val weight: Int = 40, val magicAttack: Int = 140) extends AbstractUsableFactory[Wand] {

  /**
   * Create a new Wand object.
   *  @return New Wand object
   */
  override def create(): Wand = {
      new Wand(name, attack, weight, magicAttack, None, counterId.nextCounterId)
  }
}
