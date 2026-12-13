package tictactoe;

public class KlasicnaIgra extends Igra {

    @Override
    public char sledeciIgrac(char trenutni) {

        if (trenutni == 'X') {
            return 'O';
        } else {
            return 'X';
        }
    }
}
