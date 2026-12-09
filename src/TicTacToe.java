import java.util.Scanner;

public class TicTacToe {
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];

    public static void main(String[] args)
    {


        Scanner console = new Scanner(System.in);
        boolean playAgain;

        do
        {



            clearBoard();
            String player = "X";
            boolean done = false;
            int moveCount = 0;
            int rowMove;
            int colMove;

            System.out.println("Welcome to Tic Tac Toe!");




            do
            {
                display();
                System.out.println("Player " + player + "'s turn.");




                do
                {
                    rowMove = SafeInput.getRangedInt(console,
                            "Enter your row", 1, ROW) - 1;

                    colMove = SafeInput.getRangedInt(console,
                            "Enter your column", 1, COL) - 1;

                    if (!isValidMove(rowMove, colMove))
                    {
                        System.out.println("Invalid move! Try again.");
                    }

                } while (!isValidMove(rowMove, colMove));


                board[rowMove][colMove] = player;
                moveCount++;






                if (moveCount >= 5 && isWin(player))
                {
                    display();
                    System.out.println("Player " + player + " wins!");
                    done = true;
                }
                else if (moveCount >= 5 && isTie())
                {
                    display();
                    System.out.println("It's a tie!");
                    done = true;
                }
                else
                {

                    if (player.equals("X"))
                    {
                        player = "O";
                    }
                    else
                    {
                        player = "X";
                    }
                }




            } while (!done);




            playAgain = SafeInput.getYNConfirm(console,
                    "Would you like to play again?");



        } while (playAgain);

        System.out.println("Thanks for playing Tic Tac Toe!");
    }





    private static void clearBoard()
    {
        for (int row = 0; row < ROW; row++)
        {
            for (int col = 0; col < COL; col++)
            {
                board[row][col] = " ";
            }
        }
    }




    private static void display()
    {
        System.out.println();
        System.out.print("    ");

        for (int col = 0; col < COL; col++)
        {
            System.out.print((col + 1) + "   ");
        }

        System.out.println();




        for (int row = 0; row < ROW; row++)
        {
            System.out.print((row + 1) + "   ");

            for (int col = 0; col < COL; col++)
            {
                System.out.print(board[row][col]);

                if (col < COL - 1)
                {
                    System.out.print(" | ");
                }
            }

            System.out.println();

            if (row < ROW - 1)
            {
                System.out.println("   ---+---+---");
            }
        }

        System.out.println();
    }





    private static boolean isValidMove(int row, int col)
    {
        return board[row][col].equals(" ");
    }




    private static boolean isWin(String player)
    {
        return isRowWin(player) || isColWin(player)
                || isDiagnalWin(player);
    }




    private static boolean isRowWin(String player)
    {
        for (int row = 0; row < ROW; row++)
        {
            boolean win = true;

            for (int col = 0; col < COL; col++)
            {
                if (!board[row][col].equals(player))
                {
                    win = false;
                }
            }

            if (win)
            {
                return true;
            }
        }

        return false;
    }





    private static boolean isColWin(String player)
    {
        for (int col = 0; col < COL; col++)
        {
            boolean win = true;

            for (int row = 0; row < ROW; row++)
            {
                if (!board[row][col].equals(player))
                {
                    win = false;
                }
            }

            if (win)
            {
                return true;
            }
        }

        return false;
    }





    private static boolean isDiagnalWin(String player)
    {
        boolean leftDiagonal = true;
        boolean rightDiagonal = true;

        for (int row = 0; row < ROW; row++)
        {
            if (!board[row][row].equals(player))
            {
                leftDiagonal = false;
            }

            if (!board[row][COL - 1 - row].equals(player))
            {
                rightDiagonal = false;
            }
        }

        return leftDiagonal || rightDiagonal;
    }




    private static boolean isTie()
    {




        for (int row = 0; row < ROW; row++)
        {
            boolean xFound = false;
            boolean oFound = false;

            for (int col = 0; col < COL; col++)
            {
                if (board[row][col].equals("X"))
                {
                    xFound = true;
                }
                else if (board[row][col].equals("O"))
                {
                    oFound = true;
                }
            }

            if (!xFound || !oFound)
            {
                return false;
            }
        }





        for (int col = 0; col < COL; col++)
        {
            boolean xFound = false;
            boolean oFound = false;

            for (int row = 0; row < ROW; row++)
            {
                if (board[row][col].equals("X"))
                {
                    xFound = true;
                }
                else if (board[row][col].equals("O"))
                {
                    oFound = true;
                }
            }

            if (!xFound || !oFound)
            {
                return false;
            }
        }





        boolean leftX = false;
        boolean leftO = false;
        boolean rightX = false;
        boolean rightO = false;




        for (int row = 0; row < ROW; row++)
        {
            if (board[row][row].equals("X"))
            {
                leftX = true;
            }
            else if (board[row][row].equals("O"))
            {
                leftO = true;
            }

            if (board[row][COL - 1 - row].equals("X"))
            {
                rightX = true;
            }
            else if (board[row][COL - 1 - row].equals("O"))
            {
                rightO = true;
            }
        }

        return leftX && leftO && rightX && rightO;
    }
}
