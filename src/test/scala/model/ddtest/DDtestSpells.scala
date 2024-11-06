package model.ddtest

class DDtestSpells extends DDtest {
  test("Black Magician can cast Meteorite to every panel") {
    blackmagician.doAction(setweapon, staff)
    panels1.addUnitToPanel(blackmagician)
    for (unit <- gameUnits.slice(0, gameUnits.length - 2)) {
      panels2.addUnitToPanel(unit)
    }
    blackmagician.doAction(consumepotion, magicforce)
    blackmagician.doAction(meteorite, panels2)
    for (unit <- panels2.getUnits) {
      assertEquals(unit.getUnitHp, 0)
    }
    // Because panels1, panels2, panels3, and panels4 have the same type, the result will be the same por all of them.
  }

  test("Black Magician can cast Thunder to a unit") {
    blackmagician.doAction(setweapon, wand)
    var counterMana = blackmagician.getCharacterMana
    blackmagician.doAction(consumepotion, magicforce)
    for (unit <- gameUnits.slice(0, gameUnits.length - 2)) {
      blackmagician.doAction(thunder, unit)
      counterMana -= 20
      assertEquals(unit.getUnitHp, 0)
      assertEquals(counterMana, blackmagician.getCharacterMana)
    }
  }

  test("White Wizard can cast Purification to a enemies") {
    whitewizard.doAction(setweapon, wand)
    whitewizard.doAction(purification, enemies)
    whitewizard.doAction(consumepotion, magicforce)
    assertEquals(enemies.getUnitHp, 0)
    assertEquals(whitewizard.getCharacterMana, 375)
    enemies.setHp(100)
    whitewizard.doAction(purification, enemies)
    assertEquals(enemies.getUnitHp, 0)
  }

  test("White Wizard can cast Recovery to a characters") {
    whitewizard.doAction(setweapon, staff)
    var counterMana = whitewizard.getCharacterMana
    whitewizard.doAction(consumepotion, magicforce)
    for (unit <- gameUnits.slice(1, gameUnits.length - 1)) {
      unit.setHp(1)
      whitewizard.doAction(recovery, unit)
      counterMana -= 15
      assertEquals(unit.getUnitHp, 100)
      assertEquals(counterMana, whitewizard.getCharacterMana)
    }
  }
}
