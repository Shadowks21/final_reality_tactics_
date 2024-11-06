package model.ddtest

class DDtestMove extends DDtest {
  test("Move action within nearby panel") {
    for (unit <- gameUnits) {
      panels1.addUnitToPanel(unit)
      assertEquals(unit.getPanel.get, panels1)
      unit.doAction(move, panels2)
      assertEquals(unit.getPanel.get, panels2)
      unit.doAction(move, panels4)
      assertEquals(unit.getPanel.get, panels4)
      unit.doAction(move, panels3)
      assertEquals(unit.getPanel.get, panels3)
      unit.doAction(move, panels1)
      assertEquals(unit.getPanel.get, panels1)
    }
  }
}
