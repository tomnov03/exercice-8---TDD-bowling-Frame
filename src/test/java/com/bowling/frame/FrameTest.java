package com.bowling.frame;

import com.bowling.generator.IGenerateur;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class FrameTest {

    // ---- tests serie standard ----

    @Test
    void shouldIncreaseScoreWhenFirstRollIsMadeInStandardFrame() {
        // on mock le generateur pour controler le resultat
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(5);

        Frame frame = new Frame(gen, false);
        frame.makeRoll();

        // le score doit etre 5
        assertEquals(5, frame.getScore());
    }

    @Test
    void shouldIncreaseScoreWhenSecondRollIsMadeInStandardFrame() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        // premier lancer = 3, deuxieme = 4
        Mockito.when(gen.randomPin(10)).thenReturn(3).thenReturn(4);

        Frame frame = new Frame(gen, false);
        frame.makeRoll();
        frame.makeRoll();

        // score total doit etre 7
        assertEquals(7, frame.getScore());
    }

    @Test
    void shouldRejectSecondRollWhenStandardFrameStartsWithStrike() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        // strike = 10 broches
        Mockito.when(gen.randomPin(10)).thenReturn(10);

        Frame frame = new Frame(gen, false);
        frame.makeRoll(); // premier lancer = strike
        boolean result = frame.makeRoll(); // ne doit pas etre accepte

        assertFalse(result);
    }

    @Test
    void shouldRejectThirdRollWhenStandardFrameAlreadyHasTwoRolls() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(3).thenReturn(4);

        Frame frame = new Frame(gen, false);
        frame.makeRoll();
        frame.makeRoll();
        boolean result = frame.makeRoll(); // 3eme lancer interdit en serie standard

        assertFalse(result);
    }

    // ---- tests serie finale ----

    @Test
    void shouldAcceptSecondRollWhenLastFrameStartsWithStrike() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(10).thenReturn(5);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // strike
        boolean result = frame.makeRoll(); // doit etre accepte

        assertTrue(result);
    }

    @Test
    void shouldIncreaseScoreWhenSecondRollIsMadeAfterStrikeInLastFrame() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(10).thenReturn(5);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // strike = 10
        frame.makeRoll(); // 5 broches

        // 10 + 5 = 15
        assertEquals(15, frame.getScore());
    }

    @Test
    void shouldAcceptThirdRollWhenLastFrameStartsWithStrike() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(10).thenReturn(5).thenReturn(3);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // strike
        frame.makeRoll(); // 5
        boolean result = frame.makeRoll(); // doit etre accepte

        assertTrue(result);
    }

    @Test
    void shouldIncreaseScoreWhenThirdRollIsMadeAfterStrikeInLastFrame() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(10).thenReturn(5).thenReturn(3);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // 10
        frame.makeRoll(); // 5
        frame.makeRoll(); // 3

        // 10 + 5 + 3 = 18
        assertEquals(18, frame.getScore());
    }

    @Test
    void shouldAcceptThirdRollWhenLastFrameStartsWithSpare() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        // 6 + 4 = spare
        Mockito.when(gen.randomPin(10)).thenReturn(6).thenReturn(4).thenReturn(5);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // 6
        frame.makeRoll(); // 4 = spare
        boolean result = frame.makeRoll(); // doit etre accepte

        assertTrue(result);
    }

    @Test
    void shouldIncreaseScoreWhenThirdRollIsMadeAfterSpareInLastFrame() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(6).thenReturn(4).thenReturn(5);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // 6
        frame.makeRoll(); // 4
        frame.makeRoll(); // 5

        // 6 + 4 + 5 = 15
        assertEquals(15, frame.getScore());
    }

    @Test
    void shouldRejectThirdRollWhenLastFrameHasNoStrikeOrSpare() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        // 3 + 4 = ni strike ni spare
        Mockito.when(gen.randomPin(10)).thenReturn(3).thenReturn(4);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // 3
        frame.makeRoll(); // 4
        boolean result = frame.makeRoll(); // doit etre refuse

        assertFalse(result);
    }

    @Test
    void shouldRejectFourthRollInLastFrame() {
        IGenerateur gen = Mockito.mock(IGenerateur.class);
        Mockito.when(gen.randomPin(10)).thenReturn(10).thenReturn(5).thenReturn(3);

        Frame frame = new Frame(gen, true);
        frame.makeRoll(); // strike
        frame.makeRoll(); // 5
        frame.makeRoll(); // 3
        boolean result = frame.makeRoll(); // 4eme lancer = toujours interdit

        assertFalse(result);
    }
}