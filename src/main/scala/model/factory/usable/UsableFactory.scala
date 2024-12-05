package model.factory.usable

import model.factory.GameObjectFactory
import model.usable.Usable

/**
 * UsableFactory is a factory for creating Usable objects.
 * @tparam T Type of GameObject to create
 */
trait UsableFactory[+T <: Usable] extends GameObjectFactory[T]