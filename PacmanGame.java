import javax.swing.*;

public class PacmanGame {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Pacman Game OOP");

        GameBoard board = new GameBoard();

        frame.add(board);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}