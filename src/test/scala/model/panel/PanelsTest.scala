package model.panel

import model.units.Enemies
import model.units.characters.magic.WhiteWizard
import model.units.characters.normal.Knight
import munit.FunSuite
import util.Json.{*,given}


class PanelsTest extends FunSuite{

  var panel1: Panels = _
  var panel2: Panels = _
  var panel3: Panels = _
  var panel4: Panels = _

  var character1: Knight = _
  var enemies: Enemies = _
  var wizard1: WhiteWizard = _

  override def beforeEach(context: BeforeEach): Unit =
    panel1 = Panels(1,1,1)
    panel2 = Panels(1,0,2)
    panel3 = Panels(0,1,3)
    panel4 = Panels(0,0,4)
    character1 = new Knight("Rubius", 100, 200, 300, 1)
    enemies = new Enemies("Sponge Bob", 100, 200, 300, 400, 2)
    wizard1 = new WhiteWizard("Gandalf", 100, 200, 300, 400, 3)

  test("addUnit") {
    panel1.addUnitToPanel(character1)
    assertEquals(panel1.getUnits.size, 1)
    assertEquals(character1.getPanel, Some(panel1))
    intercept[Exception] {
      panel2.addUnitToPanel(character1)
    }
  }
  test("A Panel must have a x-coordinate and a y-coordinate") {
    assertEquals(panel1.getX, 1)
    assertEquals(panel1.getY,1)
    assertEquals(panel2.getX, 1)
    assertEquals(panel2.getY,0)
    assertEquals(panel3.getX,0)
    assertEquals(panel3.getY,1)
    assertEquals(panel4.getX, 0)
    assertEquals(panel4.getY,0)
  }

  test("A panel must have a list of units") {
    panel1.addUnitToPanel(character1)
    panel1.addUnitToPanel(enemies)
    panel1.addUnitToPanel(wizard1)
    assertEquals(panel1.getUnits.size, 3)
  }

  test("A panel must know who to identify the panels next to him") {
    assert(panel1.near(panel2))
    assert(!panel1.near(panel4))
    assert(panel1.near(panel3))
  }

  test("toJson") {
    panel1.addUnitToPanel(character1)
    panel1.addUnitToPanel(enemies)
    panel1.addUnitToPanel(wizard1)
    assertEquals(panel1.toJson,
      JsObj(
        "id" -> panel1.id,
        "x" -> panel1.getX,
        "y" -> panel1.getY,
        "storage" -> JsArr(panel1.getUnits.map(_.toJson))
      )
    )
  }
}
