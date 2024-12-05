package model.factory.iunit

import model.factory.AbstractGOFactory
import model.units.IUnit

/**
 * AbstractIUnitFactory is a factory for creating IUnit objects.
 * @tparam T Type of GameObject to create
 */
abstract class AbstractIUnitFactory[+T <: IUnit] extends AbstractGOFactory[T] with IUnitFactory[T] {

}
