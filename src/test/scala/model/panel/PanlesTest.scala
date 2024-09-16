package model.panel

import model.units.{Enemies, Knight, WhiteWizard}
import munit.FunSuite


class PanlesTest extends FunSuite{

  var panel1: Panels = Panels(1,1)
  var panel2: Panels = Panels(1,0)
  var panel3: Panels = Panels(0,1)
  var panel4: Panels = Panels(0,0)

  var character1: Knight = new Knight("Rubiu", 100, 200, 300)
  var enemie1: Enemies = new Enemies("Sponge Bob", 100, 200, 300, 400)
  var wizard1: WhiteWizard = WhiteWizard("Gandalf", 100, 200, 300, 400)

  test("A Panel must have a x-coordinate and a y-coordinate") {
    assertEquals(panel1.x, 1)
    assertEquals(panel1.y,1)
    assertEquals(panel2.x, 1)
    assertEquals(panel2.y,0)
    assertEquals(panel3.x,0)
    assertEquals(panel3.y,1)
    assertEquals(panel4.x, 0)
    assertEquals(panel4.y,0)
  }

  test("A panel must have a list of units") {
    panel1.addUnit(character1)
    panel1.addUnit(enemie1)
    panel1.addUnit(wizard1)
    assertEquals(panel1.units.size, 3)
  }

  test("A panel must know who to identify the panels next to him") {
    assert(panel1.near(panel2))
    assert(!panel1.near(panel4))
    assert(panel1.near(panel3))
  }
}
