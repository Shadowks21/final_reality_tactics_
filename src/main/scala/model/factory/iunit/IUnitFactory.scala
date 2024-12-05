package model.factory.iunit

import model.factory.GameObjectFactory
import model.units.IUnit

/**
 * IUnitFactory is a factory for creating IUnit objects.
 * @tparam T Type of subclass of IUnit to create
 */
trait IUnitFactory[+T <: IUnit] extends GameObjectFactory[T] {
  
}
