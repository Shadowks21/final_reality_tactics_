package model.ddtest

/**
 * Test set of the attack action
 */
class DDtestAttack extends DDtest {
  test("Attack whit Knight") {
    knight.doAction(setweapon, sword)
    knight.doAction(attack, enemies)
    assertEquals(enemies.getUnitHp, 30)
    knight.doAction(attack, thief)
    assertEquals(thief.getUnitHp, 30)
    knight.doAction(attack, archer)
    assertEquals(archer.getUnitHp, 30)
    knight.doAction(attack, blackmagician)
    assertEquals(blackmagician.getUnitHp, 30)
    knight.doAction(attack, whitewizard)
    assertEquals(whitewizard.getUnitHp, 30)
  }
  
  test("Attack whit Archer") {
    archer.doAction(setweapon, bow)
    archer.doAction(attack, enemies)
    assertEquals(enemies.getUnitHp, 30)
    archer.doAction(attack, knight)
    assertEquals(knight.getUnitHp, 30)
    archer.doAction(attack, thief)
    assertEquals(thief.getUnitHp, 30)
    archer.doAction(attack, blackmagician)
    assertEquals(blackmagician.getUnitHp, 30)
    archer.doAction(attack, whitewizard)
    assertEquals(whitewizard.getUnitHp, 30)
  }
  
  test("Attack whit Thief") {
    thief.doAction(setweapon, dagger)
    thief.doAction(attack, enemies)
    assertEquals(enemies.getUnitHp, 30)
    thief.doAction(attack, knight)
    assertEquals(knight.getUnitHp, 30)
    thief.doAction(attack, archer)
    assertEquals(archer.getUnitHp, 30)
    thief.doAction(attack, blackmagician)
    assertEquals(blackmagician.getUnitHp, 30)
    thief.doAction(attack, whitewizard)
    assertEquals(whitewizard.getUnitHp, 30)
  }
  
  test("Attack whit BlackMagician") {
    blackmagician.doAction(setweapon, staff)
    blackmagician.doAction(attack, enemies)
    assertEquals(enemies.getUnitHp, 30)
    blackmagician.doAction(attack, knight)
    assertEquals(knight.getUnitHp, 30)
    blackmagician.doAction(attack, archer)
    assertEquals(archer.getUnitHp, 30)
    blackmagician.doAction(attack, thief)
    assertEquals(thief.getUnitHp, 30)
    blackmagician.doAction(attack, whitewizard)
    assertEquals(whitewizard.getUnitHp, 30)
  }
  
  test("Attack whit WhiteWizard") {
    whitewizard.doAction(setweapon, wand)
    whitewizard.doAction(attack, enemies)
    assertEquals(enemies.getUnitHp, 30)
    whitewizard.doAction(attack, knight)
    assertEquals(knight.getUnitHp, 30)
    whitewizard.doAction(attack, archer)
    assertEquals(archer.getUnitHp, 30)
    whitewizard.doAction(attack, thief)
    assertEquals(thief.getUnitHp, 30)
    whitewizard.doAction(attack, blackmagician)
    assertEquals(blackmagician.getUnitHp, 30)
  }
  
  test("Attack whit Enemies") {
    enemies.doAction(attack, knight)
    assertEquals(knight.getUnitHp, 30)
    enemies.doAction(attack, archer)
    assertEquals(archer.getUnitHp, 30)
    enemies.doAction(attack, thief)
    assertEquals(thief.getUnitHp, 30)
    enemies.doAction(attack, blackmagician)
    assertEquals(blackmagician.getUnitHp, 30)
    enemies.doAction(attack, whitewizard)
    assertEquals(whitewizard.getUnitHp, 30)
  }
}
