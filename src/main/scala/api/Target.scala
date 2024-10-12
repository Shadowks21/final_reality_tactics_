package api

import model.actions.IAction

trait Target extends GameObject {
  def receiveAction(a: IAction, source: Source): Unit
}
