package com.bowling.frame;

import com.bowling.generator.IGenerateur;
import com.bowling.model.Roll;

import java.util.ArrayList;
import java.util.List;

public class Frame {
    private int score;
    private boolean lastFrame;
    private IGenerateur generateur;
    private List<Roll> rolls;

    public Frame(IGenerateur generateur, boolean lastFrame) {
        this.lastFrame = lastFrame;
        this.generateur = generateur;
        this.rolls = new ArrayList<>();
        this.score = 0;
    }

    public boolean makeRoll() {
        int nbRolls = rolls.size();

        // serie standard
        if (!lastFrame) {
            // si strike on peut plus lancer
            if (nbRolls == 1 && rolls.get(0).getPins() == 10) {
                return false;
            }
            // max 2 lancers
            if (nbRolls >= 2) {
                return false;
            }
        }

        // serie finale
        if (lastFrame) {
            // max 3 lancers dans tous les cas
            if (nbRolls >= 3) {
                return false;
            }

            // au 3eme lancer on verifie si on a le droit
            if (nbRolls == 2) {
                boolean strike = rolls.get(0).getPins() == 10;
                boolean spare = rolls.get(0).getPins() + rolls.get(1).getPins() == 10;

                if (!strike && !spare) {
                    return false;
                }
            }
        }

        int pins = generateur.randomPin(10);
        rolls.add(new Roll(pins));
        return false;
    }
}
