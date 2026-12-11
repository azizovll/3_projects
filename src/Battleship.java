import java.util.Scanner;

public class Battleship {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        char playerBoard[][] = new char[10][10];
        char computerBoard[][] = new char[10][10];

        fillBoard(playerBoard);
        fillBoard(computerBoard);

        System.out.println("===== BATTLESHIP =====");
        System.out.println("~ = water, S = ship, X = hit, o = miss");

        int placed = 0;
        while (placed < 3) {
            System.out.println("\nPlace ship " + (placed + 1) + " of 3");
            System.out.print("Row (0-9): ");
            int row = scanner.nextInt();
            System.out.print("Column (0-9): ");
            int column = scanner.nextInt();

            if (row < 0 || row > 9 || column < 0 || column > 9) {
                System.out.println("Invalid coordinates. Try again.");
            } else if (playerBoard[row][column] == 'S') {
                System.out.println("There is already a ship here. Try again.");
            } else {
                playerBoard[row][column] = 'S';
                placed++;
            }
        }

        placed = 0;
        while (placed < 3) {
            int row = (int) (Math.random() * 10);
            int column = (int) (Math.random() * 10);
            if (computerBoard[row][column] != 'S') {
                computerBoard[row][column] = 'S';
                placed++;
            }
        }

        int playerShipsLeft = 3;
        int computerShipsLeft = 3;
        int playerShots = 0;
        int computerShots = 0;

        while (playerShipsLeft > 0 && computerShipsLeft > 0) {
            System.out.println("\n===== YOUR BOARD =====");
            printBoard(playerBoard, false);
            System.out.println("\n===== COMPUTER BOARD =====");
            printBoard(computerBoard, true);
            System.out.println("Your ships left: " + playerShipsLeft + " | Computer ships left: " + computerShipsLeft);

            boolean validShot = false;
            while (!validShot) {
                System.out.println("\nYour shot");
                System.out.print("Row (0-9): ");
                int row = scanner.nextInt();
                System.out.print("Column (0-9): ");
                int column = scanner.nextInt();

                if (row < 0 || row > 9 || column < 0 || column > 9) {
                    System.out.println("Invalid coordinates. Try again.");
                } else if (computerBoard[row][column] == 'X' || computerBoard[row][column] == 'o') {
                    System.out.println("You already shot there. Try again.");
                } else {
                    validShot = true;
                    playerShots++;
                    System.out.println("Your shot: row " + row + ", column " + column);

                    if (computerBoard[row][column] == 'S') {
                        computerBoard[row][column] = 'X';
                        computerShipsLeft--;
                        System.out.println("Hit!");
                    } else {
                        computerBoard[row][column] = 'o';
                        System.out.println("Miss.");
                    }
                }
            }

            if (computerShipsLeft > 0) {
                int row = (int) (Math.random() * 10);
                int column = (int) (Math.random() * 10);
                while (playerBoard[row][column] == 'X' || playerBoard[row][column] == 'o') {
                    row = (int) (Math.random() * 10);
                    column = (int) (Math.random() * 10);
                }
                computerShots++;
                System.out.println("Computer shot: row " + row + ", column " + column);

                if (playerBoard[row][column] == 'S') {
                    playerBoard[row][column] = 'X';
                    playerShipsLeft--;
                    System.out.println("Hit!");
                } else {
                    playerBoard[row][column] = 'o';
                    System.out.println("Miss.");
                }
            }
        }

        System.out.println("\n===== GAME OVER =====");
        System.out.println("\n===== YOUR BOARD =====");
        printBoard(playerBoard, false);
        System.out.println("\n===== COMPUTER BOARD =====");
        printBoard(computerBoard, false);

        if (computerShipsLeft == 0) {
            System.out.println("\nYou win!");
        } else {
            System.out.println("\nComputer wins!");
        }
        System.out.println("Your valid shots: " + playerShots);
        System.out.println("Computer valid shots: " + computerShots);
    }

    public static void fillBoard(char board[][]) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '~';
            }
        }
    }

    public static void printBoard(char board[][], boolean hideShips) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < board.length; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < board[i].length; j++) {
                if (hideShips && board[i][j] == 'S') {
                    System.out.print("~ ");
                } else {
                    System.out.print(board[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
