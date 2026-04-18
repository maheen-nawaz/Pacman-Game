public class Food {
    int[][] maze;
    Food(int[][] maze) { this.maze = maze; }

    boolean eat(int x, int y) {
        if(maze[x][y] == 2) {
            maze[x][y] = 1;
            return true;
        }
        return false;
    }

    boolean anyFoodLeft() {
        for(int[] row : maze) {
            for(int cell : row) {
                if(cell == 2) return true;
            }
        }
        return false;
    }
}
