package tictactoe;

import java.util.Random;

public class NasumicnaIgra extends Igra {

    @Override
    public char sledeciIgrac(char trenutni) {

        Random rng = new Random();
        int broj = rng.nextInt(10);

        if (broj < 4) {
            return trenutni;
        } else {
            if (trenutni == 'X') {
                return 'O';
            } else {
                return 'X';
            }
        }
    }
}