package model.usable.weapon

class dagger(override val name: String,
             override val attack: String,
             override val weight: Int,
             override val owner: String)
  extends AbstractWeapon(name, attack, weight, owner) {

}
