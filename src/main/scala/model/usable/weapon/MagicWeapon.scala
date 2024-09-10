package model.usable.weapon

class MagicWeapon(override val name: String,
                  override val attack: String,
                  override val weight: Int,
                  override val owner: String,
                  val magic_attack: String)
  extends AbstractWeapon(name, attack, weight, owner) {

}
