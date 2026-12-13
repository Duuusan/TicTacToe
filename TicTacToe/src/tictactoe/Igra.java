
package tictactoe;

import java.util.Random;

public abstract class Igra implements IzborPoteza {

    private char[][] tabla = new char[3][3];
    private char igrac;
    private char pobednik;
    private boolean krajIgre;
    private int brojPoteza;
    private int[][] pobednaPolja;

    public abstract char sledeciIgrac(char trenutni);

    public void novaPartija() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabla[i][j] = ' ';
            }
        }

        krajIgre = false;
        brojPoteza = 0;
        pobednik = ' ';
        pobednaPolja = null;

        Random rng = new Random();
        int broj = rng.nextInt(2);

        if (broj == 0) {
            igrac = 'X';
        } else {
            igrac = 'O';
        }
    }

    public boolean odigrajPotez(int red, int kolona) {

        if (krajIgre == true || tabla[red][kolona] != ' ') {
            return false;
        }

        tabla[red][kolona] = igrac;
        brojPoteza++;

        if (proveriPobedu() == true) {
            pobednik = igrac;
            krajIgre = true;
            return true;
        }

        if (brojPoteza == 9) {
            krajIgre = true;
            return true;
        }

        igrac = sledeciIgrac(igrac);

        return true;
    }

    private boolean proveriPobedu() {

        for (int i = 0; i < 3; i++) {

            if (tabla[i][0] == igrac &&
                tabla[i][1] == igrac &&
                tabla[i][2] == igrac) {

                pobednaPolja = new int[][] {
                    {i, 0}, {i, 1}, {i, 2}
                };
                return true;
            }

            if (tabla[0][i] == igrac &&
                tabla[1][i] == igrac &&
                tabla[2][i] == igrac) {

                pobednaPolja = new int[][] {
                    {0, i}, {1, i}, {2, i}
                };
                return true;
            }
        }

        if (tabla[0][0] == igrac &&
            tabla[1][1] == igrac &&
            tabla[2][2] == igrac) {

            pobednaPolja = new int[][] {
                {0, 0}, {1, 1}, {2, 2}
            };
            return true;
        }

        if (tabla[0][2] == igrac &&
            tabla[1][1] == igrac &&
            tabla[2][0] == igrac) {

            pobednaPolja = new int[][] {
                {0, 2}, {1, 1}, {2, 0}
            };
            return true;
        }

        return false;
    }

    public char getIgrac() {
        return igrac;
    }

    public char getPobednik() {
        return pobednik;
    }

    public boolean getKrajIgre() {
        return krajIgre;
    }

    public int[][] getPobednaPolja() {
        return pobednaPolja;
    }
}
