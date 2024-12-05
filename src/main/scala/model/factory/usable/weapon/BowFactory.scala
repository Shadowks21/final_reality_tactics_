package model.factory.usable.weapon

import model.factory.usable.AbstractUsableFactory
import model.usable.weapons.common.Bow

class BowFactory(val name: String = "Dark Bow", val attack: Int = 60, val weight: Int = 20) extends AbstractUsableFactory[Bow] {
    
  override def create(): Bow = {
      new Bow(name, attack, weight, None, counterId.nextCounterId)
  }
}
