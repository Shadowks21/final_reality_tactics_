package api

import model.actions.withusable.IActionWU

trait Target extends GameObject {
  def receiveAction(a: IActionWU): Unit
}
