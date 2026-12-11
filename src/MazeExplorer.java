import java.util.Scanner;

public class MazeExplorer {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int maze[][] = {
                { 1, 1, 1, 1, 1, 1, 1 },
                { 1, 0, 0, 0, 1, 0, 1 },
                { 1, 0, 1, 0, 1, 0, 1 },
                { 1, 0, 1, 0, 0, 0, 1 },
                { 1, 0, 1, 1, 1, 0, 1 },
                { 1, 0, 0, 0, 1, 2, 1 },
                { 1, 1, 1, 1, 1, 1, 1 }
        };

        int playerRow = 1;
        int playerColumn = 1;
        int moves = 0;
        boolean finished = false;
        boolean quit = false;

        System.out.println("===== MAZE EXPLORER =====");
        System.out.println("Legend: # wall, . path, E exit, P player");
        System.out.println("Commands: up, down, left, right, exit");

        while (!finished && !quit) {
            System.out.println();
            printMaze(maze, playerRow, playerColumn);
            System.out.println("Moves: " + moves);
            System.out.print("Move: ");
            String command = scanner.next().toLowerCase();

            int newRow = playerRow;
            int newColumn = playerColumn;

            if (command.equals("up")) {
                newRow--;
            } else if (command.equals("down")) {
                newRow++;
            } else if (command.equals("left")) {
                newColumn--;
            } else if (command.equals("right")) {
                newColumn++;
            } else if (command.equals("exit")) {
                quit = true;
            } else {
                System.out.println("Invalid command. Use up, down, left, right or exit.");
            }

            if (!quit && (newRow != playerRow || newColumn != playerColumn)) {
                if (newRow < 0 || newRow >= maze.length || newColumn < 0 || newColumn >= maze[newRow].length) {
                    System.out.println("You can't move outside the maze.");
                } else if (maze[newRow][newColumn] == 1) {
                    System.out.println("There is a wall. You can't move " + command + ".");
                } else {
                    playerRow = newRow;
                    playerColumn = newColumn;
                    moves++;
                    System.out.println("Player moves one cell " + command + ".");

                    if (maze[playerRow][playerColumn] == 2) {
                        finished = true;
                    }
                }
            }
        }

        System.out.println("\n===== GAME OVER =====");
        printMaze(maze, playerRow, playerColumn);
        if (finished) {
            System.out.println("You reached the exit!");
        } else {
            System.out.println("You quit the game.");
        }
        System.out.println("Successful moves: " + moves);
    }

    public static void printMaze(int maze[][], int playerRow, int playerColumn) {
        for (int i = 0; i < maze.length; i++) {
            for (int j = 0; j < maze[i].length; j++) {
                if (i == playerRow && j == playerColumn) {
                    System.out.print("P");
                } else if (maze[i][j] == 1) {
                    System.out.print("#");
                } else if (maze[i][j] == 2) {
                    System.out.print("E");
                } else {
                    System.out.print(".");
                }
            }
            System.out.println();
        }
    }
}
