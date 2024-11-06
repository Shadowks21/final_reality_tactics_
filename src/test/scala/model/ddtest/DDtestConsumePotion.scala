package model.ddtest

class DDtestConsumePotion extends DDtest{
  test("Consume potion for  Healing") {
    knight.doAction(setweapon, sword)
    for (unit <- gameUnits) {
      knight.doAction(attack, unit)
      assertEquals(unit.getUnitHp, 30)
      unit.doAction(consumepotion, healing)
      // 30 + 100*0.20 = 50
      assertEquals(unit.getUnitHp, 50)
    }
  }

  test("Consume potion for MagicForce") {
    // Magic Damage == 400
    blackmagician.doAction(setweapon, staff)
    whitewizard.doAction(setweapon, wand)
    for (unit <- targetsMagicUnits) {
      unit.doAction(consumepotion, magicforce)
      assertEquals(unit.getCurrentMD, 600)
      assert(unit.getUsedPowerUp)
    }
  }

  test("Consume potion for Mana") {
    // Initial mana == 400
    for (unit <- targetsMagicUnits) {
      unit.setMana(100)
      unit.doAction(consumepotion, mana)
      assertEquals(unit.getCharacterMana, 220)
    }
  }

  test("Consume potion for Strength") {
    // Defense == 100
    for (unit <- gameUnits) {
      unit.doAction(consumepotion, strength)
      assertEquals(unit.getUnitDefense, 34)
    }
  }
}
