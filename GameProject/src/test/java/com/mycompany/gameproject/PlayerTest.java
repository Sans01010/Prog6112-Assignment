package com.mycompany.gameproject;

import com.mycompany.rpg.Player;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

// Title: Unit test combatant stats
// Author: ChatGPT
// Date: 04/09/2025
// Version: GPT-4
// Available: https://chatgpt.com/c/68b98c89-5fbc-8330-8857-2f526d041d80 
    @Test
    public void testValidPlayerStratingSats() {     // This tests for the correct player starting stats for this rpg game 
        Player player = new Player("Hero", 50, 20);
        assertEquals("Hero", player.getName());
        assertEquals(50, player.getHealth());
        assertEquals(20, player.getAttackDamage());
    }

    @Test

    public void testTakeDamageReducesHealth() {      // This tests the damage and its effects on health reduction
        Player player = new Player("Hero", 50, 20);
        player.takeDamage(15);
        assertEquals(35, player.getHealth());
    }

    @Test
    public void isAliveWhenHealthReachesZero() {     // This tests the method for when the player is dead, using assert false and if it passes then the method works correctly

        Player player = new Player("Hero", 5, 20);
        player.takeDamage(10);
        assertFalse(player.isAlive());
    }
}
