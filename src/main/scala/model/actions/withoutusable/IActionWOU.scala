package model.actions.withoutusable

import api.Source
import model.actions.IAction

/**
 * Trait for actions that do not involve any usable objects.
 * Extends the IAction trait and represents actions that don't rely on additional usable elements.
 */
trait IActionWOU extends IAction with Source{
  
}

