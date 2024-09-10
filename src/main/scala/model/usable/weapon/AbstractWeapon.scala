package model.usable.weapon

import model.usable.AbstractUsable

abstract class AbstractWeapon(override val name: String, val attack: String, val weight: Int, val owner: String) 
  extends AbstractUsable(name) {
  
}
