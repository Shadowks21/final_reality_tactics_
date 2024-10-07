package model.usable

abstract class AbstractUsable(protected val name: String, protected val usable_id: Int) extends Usable {
  /**
   * Getter for the name of the usable item.
   *
   * @return The name of the usable item.
   */
  def getUsableName: String = name

  /**
   * Getter for the unique identifier of the weapon.
   *
   * @return The unique identifier as a string.
   */
  override def id: String = usable_id.toString
}
