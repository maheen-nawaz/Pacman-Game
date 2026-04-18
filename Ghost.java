import java.awt.*;
import java.util.Random;

public class Ghost {
    int x, y;
    Color color;
    Random r = new Random();

    Ghost(int x, int y, Color color) {
        this.x = x; this.y = y; this.color = color;
    }

    void moveSmart(int[][] maze, int px, int py) {
        int nx = x, ny = y;

        if (r.nextInt(10) < 7) {
            if (x < px && maze[x+1][y] != 0) nx++;
            else if (x > px && maze[x-1][y] != 0) nx--;
            else if (y < py && maze[x][y+1] != 0) ny++;
            else if (y > py && maze[x][y-1] != 0) ny--;
        } else {
            int dir = r.nextInt(4);
            if(dir==0) nx++; if(dir==1) nx--; if(dir==2) ny++; if(dir==3) ny--;
        }

        if(maze[nx][ny] != 0) { x = nx; y = ny; }
    }

    void draw(Graphics g, int tile) {
        g.setColor(color);
        g.fillRoundRect(x*tile+4, y*tile+4, tile-8, tile-8, 15, 15);
    }
}
