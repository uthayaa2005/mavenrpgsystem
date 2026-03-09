package org.example.rpgsystem;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

    class PlayerTest {

        @Test
        void testHealthNotBelowZero() {

            Warrior warrior = new Warrior("Arun");

            // deal heavy damage
            warrior.takeDamage(200);

            // health should not go below 0
            assertEquals(0, warrior.health);
        }
    }
}
