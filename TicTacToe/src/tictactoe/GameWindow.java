
package tictactoe;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

public class GameWindow extends JFrame {

    private JPanel contentPane;
    private JButton[][] dugmad;
    private JLabel lblPotez;
    private JLabel lblRezultat;
    private JComboBox<String> izborRezima;

    private Igra igra;

    private int scoreX = 0;
    private int scoreO = 0;

    private Timer animacija;
    private int brojTreptaja;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    GameWindow frame = new GameWindow();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public GameWindow() {
        setResizable(false);
        setTitle("Tic-Tac-Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 500, 600);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        JPanel panel = new JPanel();
        contentPane.add(panel, BorderLayout.CENTER);
        panel.setLayout(new GridLayout(3, 3, 5, 5));

        JButton btn00 = new JButton("");
        btn00.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn00);

        JButton btn01 = new JButton("");
        btn01.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn01);

        JButton btn02 = new JButton("");
        btn02.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn02);

        JButton btn10 = new JButton("");
        btn10.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn10);

        JButton btn11 = new JButton("");
        btn11.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn11);

        JButton btn12 = new JButton("");
        btn12.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn12);

        JButton btn20 = new JButton("");
        btn20.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn20);

        JButton btn21 = new JButton("");
        btn21.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn21);

        JButton btn22 = new JButton("");
        btn22.setFont(new Font("Arial", Font.BOLD, 64));
        panel.add(btn22);

        JPanel gornjiPanel = new JPanel();
        gornjiPanel.setLayout(new GridLayout(2, 1));
        contentPane.add(gornjiPanel, BorderLayout.NORTH);

        lblPotez = new JLabel("Igrac X potez");
        lblPotez.setHorizontalAlignment(SwingConstants.CENTER);
        lblPotez.setFont(new Font("Arial", Font.BOLD, 32));
        gornjiPanel.add(lblPotez);

        lblRezultat = new JLabel("X: 0   |   O: 0");
        lblRezultat.setHorizontalAlignment(SwingConstants.CENTER);
        lblRezultat.setFont(new Font("Arial", Font.BOLD, 24));
        gornjiPanel.add(lblRezultat);

        JPanel donjiPanel = new JPanel();
        donjiPanel.setLayout(new BorderLayout(5, 0));
        contentPane.add(donjiPanel, BorderLayout.SOUTH);

        izborRezima = new JComboBox<String>();
        izborRezima.addItem("Klasicna igra");
        izborRezima.addItem("Nasumicna igra");
        izborRezima.setFont(new Font("Arial", Font.BOLD, 16));
        donjiPanel.add(izborRezima, BorderLayout.WEST);

        JButton btnRestart = new JButton("Nova partija");
        btnRestart.setFont(new Font("Arial", Font.BOLD, 30));
        donjiPanel.add(btnRestart, BorderLayout.CENTER);

        dugmad = new JButton[][] {
            {btn00, btn01, btn02},
            {btn10, btn11, btn12},
            {btn20, btn21, btn22}
        };

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                final int red = i;
                final int kolona = j;

                dugmad[i][j].setFocusPainted(false);

                dugmad[i][j].addActionListener(
                    e -> odigrajPotez(red, kolona)
                );
            }
        }

        btnRestart.addActionListener(e -> novaPartija());
        izborRezima.addActionListener(e -> novaPartija());

        novaPartija();
    }

    private void odigrajPotez(int red, int kolona) {

        char trenutni = igra.getIgrac();

        if (igra.odigrajPotez(red, kolona) == false) {
            return;
        }

        dugmad[red][kolona].setText("" + trenutni);

        if (trenutni == 'X') {
            dugmad[red][kolona].setForeground(Color.RED);
        } else {
            dugmad[red][kolona].setForeground(Color.BLUE);
        }

        if (igra.getKrajIgre() == true) {

            if (igra.getPobednik() != ' ') {

                if (igra.getPobednik() == 'X') {
                    scoreX++;
                } else {
                    scoreO++;
                }

                lblRezultat.setText("X: " + scoreX + "   |   O: " + scoreO);
                lblPotez.setText("Igrac " + igra.getPobednik() + " je pobedio!");

                oznaciPobednaPolja();

            } else {
                lblPotez.setText("Nereseno!");
            }

        } else {
            lblPotez.setText("Igrac " + igra.getIgrac() + " potez");
        }
    }

    private void novaPartija() {

        if (animacija != null) {
            animacija.stop();
        }

        if (izborRezima.getSelectedIndex() == 0) {
            igra = new KlasicnaIgra();
        } else {
            igra = new NasumicnaIgra();
        }

        igra.novaPartija();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                dugmad[i][j].setText("");
                dugmad[i][j].setForeground(Color.BLACK);
            }
        }

        lblPotez.setText("Igrac " + igra.getIgrac() + " potez");
        lblRezultat.setText("X: " + scoreX + "   |   O: " + scoreO);
    }

    private void oznaciPobednaPolja() {

        int[][] polja = igra.getPobednaPolja();

        if (polja == null) {
            return;
        }

        Color zlatna = new Color(255, 190, 0);
        Color originalna;

        if (igra.getPobednik() == 'X') {
            originalna = Color.RED;
        } else {
            originalna = Color.BLUE;
        }

        brojTreptaja = 0;

        animacija = new Timer(200, e -> {

            for (int i = 0; i < polja.length; i++) {

                int red = polja[i][0];
                int kolona = polja[i][1];

                if (brojTreptaja % 2 == 0) {
                    dugmad[red][kolona].setForeground(zlatna);
                } else {
                    dugmad[red][kolona].setForeground(originalna);
                }
            }

            brojTreptaja++;

            if (brojTreptaja == 7) {
                animacija.stop();
            }
        });

        animacija.start();
    }
}
