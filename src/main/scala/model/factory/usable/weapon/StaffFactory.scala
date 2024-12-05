package model.factory.usable.weapon

import model.factory.usable.AbstractUsableFactory
import model.usable.weapons.magic.Staff

/**
 * StaffFactory is a factory for creating Staff objects. The values are set to default values for simplify the initialization.
 * @param name Name of the Staff
 * @param attack Attack power of the Staff
 * @param weight Weight of the Staff
 * @param magicAttack Magic attack power of the Staff
 */
class StaffFactory(val name: String = "Staves", val attack: Int = 100, val weight: Int = 40, val magicAttack: Int = 150) extends AbstractUsableFactory[Staff] {

  /**
   * Create a new Staff object.
   *  @return New Staff object
   */
  override def create(): Staff = {
      new Staff(name, attack, weight, magicAttack, None, counterId.nextCounterId)
  }
}
