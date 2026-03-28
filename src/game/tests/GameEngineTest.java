package game.tests;

import game.engine.GameEngine;
import game.engine.GameMove;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameEngineTest {
    private GameEngine gameEngine;

    @BeforeEach
    void setUp() {
        gameEngine = new GameEngine("1234");
    }

    @Test
    void testGameWin() {
        GameMove move = gameEngine.newMove("1234", 1);
        assertEquals(4, move.getBulls());
        assertEquals(0, move.getCows());
    }

    @Test
    void testGameMove() {
        GameMove move = gameEngine.newMove("3456", 1);
        assertEquals(0, move.getBulls());
        assertEquals(2, move.getCows());
    }

    @Test
    void testLongInput() {
        GameMove move = gameEngine.newMove("1as2asd", 1);
        assertEquals(1, move.getBulls());
        assertEquals(1, move.getCows());
    }

    @Test
    void testShortInput() {
        GameMove move = gameEngine.newMove("1ad", 1);
        assertEquals(1, move.getBulls());
        assertEquals(0, move.getCows());
    }
}