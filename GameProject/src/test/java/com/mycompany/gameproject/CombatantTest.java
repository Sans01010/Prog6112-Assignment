package com.mycompany.gameproject;

import com.mycompany.rpg.Combatant;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CombatantTest {

    @Test
    public void testCombatantStartsWithCorrectStats() { // This tests the combatant's correct stats
        Combatant c = new Combatant("Skeleton", 100, 50);
        assertEquals("Skeleton", c.getName());
        assertEquals(100, c.getHealth());
        assertEquals(50, c.getAttackDamage());
    }

    @Test
    public void takeDamageReduceHealth() { // This tests the damage taken to reduce health
        Combatant c = new Combatant("Skeleton", 100, 50);
        c.takeDamage(30);
        assertEquals(70, c.getHealth());
    }

    @Test
    public void testIsAliveWhenHealthAboveZero() { // This tests when the healtth is anove 0, combatant is considered alive
        Combatant c = new Combatant("Skeleton", 10, 50);
        assertTrue(c.isAlive());
    }

    @Test
    public void testIsAliveWhenHealthZero() { // This tests is aluve when combatant health is 0
        Combatant c = new Combatant("Skeleton", 10, 50);
        c.takeDamage(10);
        assertFalse(c.isAlive());
    }

    @Test
    public void testSetHealthChangesHealth() { // This tests the set health and changes to the health
        Combatant c = new Combatant("Skeleton", 50, 50);
        c.setHealth(80);
        assertEquals(80, c.getHealth());
    }
}
