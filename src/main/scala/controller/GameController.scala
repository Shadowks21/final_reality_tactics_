package controller

import api.{GameApi, IGameController, Target}
import model.actions.IAction
import model.actions.withoutusable.Move
import model.actions.withoutusable.spell.{Meteorite, Purification, Recovery, Thunder}
import model.actions.withusable.{Attack, ConsumePotion, SetWeapon}
import model.panel.Panels
import model.player.Players
import model.scheduler.TurnScheduler
import model.units.characters.ICharacter
import model.units.{Enemies, Units}
import model.units.characters.magic.{BlackMagician, WhiteWizard}
import model.units.characters.normal.{Archer, Knight, Thief}
import model.usable.potions.{Healing, MagicForce, Mana, Potion, Strength}
import model.usable.weapons.Weapon
import model.usable.weapons.magic.{Staff, Wand}
import model.usable.weapons.common.{Bow, Dagger, Sword}
import util.Json.{*, given}

import scala.util.Random

object GameController extends IGameController {

  private var panels: List[Panels] = List.empty

  private var turnScheduler: TurnScheduler = new TurnScheduler()

  private var gameUnits: List[Units] = List.empty

  private var targets: List[Target] = List.empty

  private var player1B: Players = new Players(20)

  private var player2B: Players = new Players(30)

  def getPlayers: JsVal = JsArr(player1B.toJson, player2B.toJson)

  def getGamePanels: JsVal = JsArr(panels.map(_.toJson))

  def getCurrentGameUnitId: String = turnScheduler.unitInTurn.id

  def decideNextGameUnitId: String = {
    if (turnScheduler.deliverCompleteAB.isEmpty) {
      turnScheduler.increaseActionBarForAll(100)
    }
    turnScheduler.deliverCompleteAB.head.id
  }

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
        source.setActionBar(0)
        "Action done"
      }
    } catch {
      case e: Exception => e.getMessage
    }
  }

  def reset(): Unit = {
    turnScheduler = new TurnScheduler()
    panels = List.empty
    gameUnits = List.empty
    targets = List.empty
    player1B = new Players(23)
    player2B = new Players(33)
  }

  private var counterId: Int = 4

  val characters: List[ICharacter] = List(
    new Knight("Setzer", 1000, 300, 200, counterId),
    new Archer("Relm", 500, 100, 50, counterId + 1),
    new Thief("Shadow", 600, 50, 10, counterId + 2),
    new WhiteWizard("Gogo", 700, 200, 100, counterId + 3, 200),
    new BlackMagician("Wizard", 500, 100, 150, counterId + 4, 400)
  )
  for (unit <- characters) {
    player1B.addUnitToPlayer(unit)
  }
  val enemies: List[Enemies] = List(
    new Enemies("Scorpion", 900, 250, 250, 150, counterId + 5),
    new Enemies("Mag Roader", 1200, 400, 300, 500, counterId + 6),
    new Enemies("Primordite", 1500, 500, 400, 250, counterId + 7))
  for (unit <- enemies) {
    player2B.addUnitToPlayer(unit)
  }
  gameUnits = characters ++ enemies
  targets = targets ++ gameUnits
  gameUnits.foreach(turnScheduler.addUnitToScheduler)
  counterId += targets.size

  panels = List(
    new Panels(1, 1, counterId),
    new Panels(1, 0, counterId + 1),
    new Panels(0, 1, counterId + 2),
    new Panels(0, 0, counterId + 3)
  )
  counterId += 4

  val weapons: List[Weapon] = List(
    new Sword("Sword", 250, 50, None, counterId),
    new Staff("Staff", 150, 30, None, counterId + 1, 200),
    new Wand("Wand", 200, 50, None, counterId + 2, 400),
    new Bow("Bow", 400, 200, None, counterId + 3),
    new Dagger("Dagger", 500, 250, None, counterId + 4)
  )
  targets = targets ++ weapons
  counterId += weapons.size

  val potions: List[Potion] = List(
    new Healing("Healing", counterId),
    new MagicForce("Magic Force", counterId + 1),
    new Mana("Mana", counterId + 2),
    new Strength("Strength", counterId + 3)
  )
  targets = targets ++ potions
  counterId += potions.size

  var actions: List[IAction] = List(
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
    unit.setActions(actions.toVector)
  }
  counterId += (actions.size - 1)

  val units: List[Units] = gameUnits.filter(u => u.getPanel.isEmpty)
  val panel1: Panels = panels.head
  val panel2: Panels = panels(1)
  val panel3: Panels = panels(2)
  val panel4: Panels = panels(3)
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
  panels = List(panel1, panel2, panel3, panel4)
  
  turnScheduler.increaseActionBarForAll(1000)

  def main(args: Array[String]): Unit = {
    GameApi.run(args)
  }
}
