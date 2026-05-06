public class DrawCondition {

    public static void main(String[] args) {

        // Create full board
        char[][] board = {
            {'X', 'O', 'X'},
            {'X', 'O', 'O'},
            {'O', 'X', 'X'}
        };

        // Print board
        printBoard(board);

        // Check draw
        if(checkDraw(board)) {

            System.out.println("Match Draw!");

        } else {

            System.out.println("Moves Remaining");
        }
    }

    // Method to print board
    public static void printBoard(char[][] board) {

        System.out.println();

        for(int i = 0; i < 3; i++) {

            for(int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println();
    }

    // Method to check draw condition
    public static boolean checkDraw(char[][] board) {

        // Traverse board
        for(int i = 0; i < 3; i++) {

            for(int j = 0; j < 3; j++) {

                // Check empty cell
                if(board[i][j] == ' ') {

                    return false;
                }
            }
        }

        return true;
    }
}