import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GameBoard extends JPanel implements KeyListener, ActionListener {
    int tile = 40;
    int[][] maze = {
            {0,0,0,0,0,0,0,0,0,0,0,0},
            {0,2,2,2,1,1,1,1,2,2,2,0},
            {0,2,0,2,0,0,0,1,0,0,2,0},
            {0,2,0,2,1,1,0,1,2,0,2,0},
            {0,2,0,0,0,1,0,0,2,0,2,0},
            {0,2,2,2,0,1,1,1,2,0,2,0},
            {0,0,0,2,0,0,0,1,0,0,2,0},
            {0,2,2,2,1,1,1,1,2,2,2,0},
            {0,2,0,0,0,0,0,1,0,0,2,0},
            {0,2,2,2,2,2,2,1,2,2,2,0},
            {0,0,0,0,0,0,0,0,0,0,0,0}
    };

    Pacman pacman = new Pacman(1,1);
    Ghost ghost1 = new Ghost(9, 9, Color.RED);
    Ghost ghost2 = new Ghost(1, 9, Color.PINK); // Second ghost
    Food food = new Food(maze);
    int score = 0;
    Timer timer;

    public GameBoard() {
        addKeyListener(this);
        setFocusable(true);
        setBackground(Color.BLACK);
        timer = new Timer(300, this);
        timer.start();
    }

    public void actionPerformed(ActionEvent e) {
        ghost1.moveSmart(maze, pacman.x, pacman.y);
        ghost2.moveSmart(maze, pacman.x, pacman.y);

        if(food.eat(pacman.x, pacman.y)) score++;

        // WIN:
        if(!food.anyFoodLeft()) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "YOU WIN! Score: " + score);
            System.exit(0);
        }

        // LOSE:
        if((pacman.x == ghost1.x && pacman.y == ghost1.y) || (pacman.x == ghost2.x && pacman.y == ghost2.y)) {
            timer.stop();
            JOptionPane.showMessageDialog(this, "GAME OVER! The ghosts caught you.");
            System.exit(0);
        }
        repaint();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        for(int i=0; i<maze.length; i++){
            for(int j=0; j<maze[i].length; j++){
                if(maze[i][j] == 0) {
                    g.setColor(new Color(25, 25, 166));
                    g.fillRect(i*tile, j*tile, tile, tile);
                    g.setColor(Color.BLACK);
                    g.drawRect(i*tile, j*tile, tile, tile);
                } else if(maze[i][j] == 2) {
                    g.setColor(Color.ORANGE);
                    g.fillOval(i*tile+16, j*tile+16, 8, 8);
                }
            }
        }

        g.setColor(Color.YELLOW);
        g.fillArc(pacman.x*tile, pacman.y*tile, tile, tile, 30, 300);
        ghost1.draw(g, tile);
        ghost2.draw(g, tile);
    }

    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();
        int nx = pacman.x, ny = pacman.y;
        if(k == KeyEvent.VK_LEFT) nx--;
        if(k == KeyEvent.VK_RIGHT) nx++;
        if(k == KeyEvent.VK_UP) ny--;
        if(k == KeyEvent.VK_DOWN) ny++;

        if(maze[nx][ny] != 0) { pacman.x = nx; pacman.y = ny; }
    }
    public void keyReleased(KeyEvent e){}
    public void keyTyped(KeyEvent e){}
}
