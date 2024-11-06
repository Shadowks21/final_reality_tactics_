package controller

import api.{GameApi, IGameController, Target}
import model.actions.withoutusable.Move
import model.actions.withoutusable.spell.{Meteorite, Purification, Recovery, Thunder}
import model.actions.withusable.{Attack, ConsumePotion, SetWeapon}
import model.panel.Panels
import model.player.Players
import model.scheduler.TurnScheduler
import model.units.{Enemies, Units}
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.potions.{Healing, MagicForce, Mana, Strength}
import model.usable.weapons.magic.{Staff, Wand}
import model.usable.weapons.common.{Bow, Dagger, Sword}
import util.Json.{*, given}
import scala.util.Random


object GameController extends IGameController {

  private var panels: Vector[Panels] = Vector.empty

  private var turnScheduler: TurnScheduler = new TurnScheduler()

  private var gameUnits : Vector[Units] = Vector.empty

  private var targets: Vector[Target] = Vector.empty

  private var player1: Players = new Players(20)

  private var player2: Players = new Players(30)

  def getPlayers: JsVal = JsArr(player1.toJson, player2.toJson)

  def getGamePanels: JsVal = JsArr(panels(0).toJson, panels(1).toJson, panels(2).toJson, panels(3).toJson)

  def getCurrentGameUnitId: String = turnScheduler.unitInTurn.id

  def decideNextGameUnitId: String = turnScheduler.deliverCompleteAB.tail.head.id

  def findActionsByGameUnitId(id: String): Option[JsVal] = {
    val search = gameUnits.filter(u => u.id == id)
    if (search.isEmpty) {
      None
    } else {
      val foundCH = search.head
      Some(JsObj("actions" -> JsArr(foundCH.actions.map(_.toJson))))
    }
  }

  def doAction(actionId: String, sourceId: String, targetId: String): String = {
    try {
      val source = gameUnits.filter(u => u.id == sourceId).head
      val target = gameUnits.filter(u => u.id == targetId).head
      val action = source.findActionById(actionId)
      if (action.isEmpty) {
        "Action not found"
      } else {
        source.doAction(action.get, target)
        "Action done"
      }
    } catch {
      case e: Exception => e.getMessage
    }
  }

  def reset(): Unit = {
    turnScheduler = new TurnScheduler()
    panels = Vector.empty
    gameUnits = Vector.empty
    targets = Vector.empty
    player1 = new Players(23)
    player2 = new Players(33)
  }

  private var counterId = 4

  private def createUnits(): Unit = {
    val characters: Vector[Units] = Vector(
      new Knight("Setzer", 1000, 300, 200, counterId),
      new Archer("Relm", 500, 100, 50, counterId + 1),
      new Thief("Shadow", 600, 50, 10, counterId + 2),
      new WhiteWizard("Gogo", 700, 200, 100, counterId + 3, 200),
      new BlackMagician("Wizard", 500, 100, 150, counterId + 4, 400)
    )
    for (unit <- characters) {
      player1.addUnitToPlayer(unit)
    }
    val enemies = Vector(
      new Enemies("Scorpion", 900, 250, 250, 150, counterId + 5),
      new Enemies("Mag Roader", 1200, 400, 300, 500, counterId + 6),
      new Enemies("Primordite", 1500, 500, 400, 250, counterId + 7))
    for (unit <- enemies) {
      player2.addUnitToPlayer(unit)
    }
    gameUnits = characters ++ enemies
    targets = targets ++ gameUnits
    gameUnits.foreach(turnScheduler.addUnitToScheduler)
    counterId += characters.size
  }

  private def creatPanels(): Unit = {
    panels = Vector(
      new Panels(1, 1, counterId),
      new Panels(1, 0, counterId + 1),
      new Panels(0, 1, counterId + 2),
      new Panels(0, 0, counterId + 3)
    )
    counterId += 4
  }

  private def createWeapons(): Unit = {
    val weapons = Vector(
      new Sword("Sword", 250, 50, None, counterId),
      new Staff("Staff", 150, 30, None, counterId + 1, 200),
      new Wand("Wand", 200, 50, None, counterId + 2, 400),
      new Bow("Bow", 400, 200, None, counterId + 3),
      new Dagger("Dagger", 500, 250, None, counterId + 4)
    )
    targets = targets ++ weapons
    counterId += weapons.size
  }

  private def createPotions(): Unit = {
    val potions = Vector(
      new Healing("Healing", counterId),
      new MagicForce("Magic Force", counterId + 1),
      new Mana("Mana", counterId + 2),
      new Strength("Strength", counterId + 3)
    )
    targets = targets ++ potions
    counterId += potions.size
  }

  private def creatActions(): Unit = {
    var actions = Vector(
      new ConsumePotion("Consume Potion", counterId),
      new SetWeapon("Equip Weapon", counterId + 1),
      new Attack("Attack", counterId + 2),
      new Meteorite("Meteorite", 3),
      new Move("Move", 2),
      new Purification("Purification", counterId + 4),
      new Recovery("Recovery", counterId + 5),
      new Thunder("Thunder", counterId + 6)
    )
    for (unit <- gameUnits) {
      val name = unit.getUnitName
      if (name == "Setzer" || name == "Relm" || name == "Shadow" || name == "Scorpion" || name == "Mag Roader" || name == "Primordite") {
        actions = actions.filterNot(a => a.getActionName == "Meteorite" || a.getActionName == "Purification" || a.getActionName == "Recovery" || a.getActionName == "Thunder")
      }
      else if (name == "Gogo") {
        actions = actions.filterNot(a => a.getActionName == "Meteorite" || a.getActionName == "Thunder")
      }
      else if (name == "Wizard") {
        actions = actions.filterNot(a => a.getActionName == "Purification" || a.getActionName == "Recovery")
      }
      unit.setActions(actions)
    }
    counterId += (actions.size - 1)
  }

  private def putUnitsInPanels(): Unit = {
    val units = gameUnits.filter(u => u.getPanel.isEmpty)
    val panel1 = panels.head
    val panel2 = panels(1)
    val panel3 = panels(2)
    val panel4 = panels(3)
    for (unit <- units) {
      val n = Random.between(1, 5)
      if (n == 1) {
        panel1.addUnitToPanel(unit)
      }
      else if (n == 2) {
        panel2.addUnitToPanel(unit)
      }
      else if (n == 3) {
        panel3.addUnitToPanel(unit)
      }
      else {
        panel4.addUnitToPanel(unit)
      }
    }
    panels = Vector(panel1, panel2, panel3, panel4)
  }

  private def inicializateGame(): Unit = {
    createUnits()
    createWeapons()
    createPotions()
    creatActions()
    creatPanels()
    putUnitsInPanels()
  }
  inicializateGame()
  
  def main(args: Array[String]): Unit = {

    GameApi.run(args)

  }
}
