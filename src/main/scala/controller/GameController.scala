package controller

import api.{GameApi, IGameController}
import util.Json.{*, given}

object GameController extends IGameController {
  // Definimos los jugadores
  val character1: JsObj = JsObj(
    "id" -> "c1",
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> "Relm"),
      JsObj("name" -> "hp", "value" -> "100" ),
      JsObj("name" -> "atk", "value" -> "50"),
    ),
    "img" -> "Relm.gif"
  )
  val character2: JsObj = JsObj(
    "id" -> "c2",
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> "Setzer"),
      JsObj("name" -> "hp", "value" -> "150" ),
      JsObj("name" -> "atk", "value" -> "40"),
      JsObj("name" -> "def", "value" -> "10")
    ),
    "img" -> "Setzer.gif"
  )
  val character3: JsObj = JsObj(
    "id" -> "c3",
    "attributes" -> JsArr(
      JsObj("name" -> "name", "value" -> "Terra"),
      JsObj("name" -> "hp", "value" -> "200" ),
      JsObj("name" -> "atk", "value" -> "30"),
      JsObj("name" -> "def", "value" -> "20"),
      JsObj("name" -> "mp", "value" -> "20")
    ),
    "img" -> "Terra.gif"
  )
  val player1: JsObj = JsObj(
    "characters" -> JsArr(
      character1,
      character2,
      character3
    )
  )

  val player2: JsObj = JsObj(
    "characters" -> JsArr()
  )
  private val Jugadores: JsVal = JsArr(player1, player2)

  // Ahora definimos los paneles
  val panel1: JsObj = JsObj(
    "id" -> "p1",
    "x" -> 1,
    "y" -> 1,
    "storage" -> JsArr(
      "c1"
    )
  )
  val panel2: JsObj = JsObj(
    "id" -> "p2",
    "x" -> 2,
    "y" -> 1,
    "storage" -> JsArr(
      "c2"
    )
  )
  val panel3: JsObj = JsObj(
    "id" -> "p3",
    "x" -> 2,
    "y" -> 2,
    "storage" -> JsArr()
  )
  val panel4: JsObj = JsObj(
    "id" -> "p3",
    "x" -> 1,
    "y" -> 2,
    "storage" -> JsArr(
      "c3"
    )
  )
  private val paneles: JsVal = JsArr(panel1, panel2, panel3, panel4)

  def getPlayers: JsVal = Jugadores

  def getGamePanels: JsVal = paneles

  def getCurrentGameUnitId: String = 

  def main(args: Array[String]): Unit = {

    GameApi.run(args)

  }
}
