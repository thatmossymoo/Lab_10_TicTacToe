/**
 * Moss LaFountain
 *
 *
 *
 * class TicTacToe
 * final int ROW = 3
 * final int COL = 3
 * String board [][] = new String[ROW][COL]
 *  main()
 *  boolean playAgain = false
 *  boolean win = false
 *  boolean validMove = false
 * String userInput = ""
 * String player = ""
 * int moveCount = 1
 * clearBoard()
 * output "Let's play Tic Tac Toe!"
 * output (blank line)
 * display()
 * do
 *    do
 *       if moveCount % 2 == 0 then
 *          player = "O"
 *       else
 *          player = "X"
 *       do
 *          output "What row would you like to play?(1-3): "
 *          input
 *          int userRow = input - 1
 *          output "What column?:"
 *          int userCol = input - 1
 *          userInput = userRow + ", " + userCol
 *          validMove = userInput
 *       while(!validMove)
 *       switch (userInput) {
 *          case "0, 0":
 *            board[0][0] = player
 *            break
 *          case "0, 1":
 *            board[0][1] = player
 *            break
 *          case "0, 2":
 *            board[0][2] = player
 *            break
 *          case "1, 0":
 *            board[1][0] = player
 *            break
 *          case "1, 1":
 *            board[1][1] = player;
 *            break
 *          case "1, 2":
 *            board[1][2] = player;
 *            break
 *          case "2, 0":
 *            board[2][0] = player;
 *            break
 *          case "2, 1":
 *            board[2][1] = player;
 *            break
 *          case "2, 2":
 *            board[2][2] = player;
 *            break
 *       display
 *       moveCount++
 *       win = isWin
 *    while(!win)
 *    clearBoard
 *    moveCount = 1
 *    output "Would you like to play again?"
 *    playAgain = getYNConfirm
 * while(playAgain)
 * return
 * endClass
 *
*/


public class Main {
    private static final int ROW = 3;
    private static final int COL = 3;
    private static String board [][] = new String[ROW][COL];

}

void main() {
    boolean playAgain = false;
    boolean win = false;
    boolean validMove = false;
    String userInput = "";
    int moveCount = 1;
    String player = "";
    Scanner in = new Scanner(System.in);
    clearBoard();
    SafeInput.prettyHeader(in, "Let's play Tic Tac Toe!");
    System.out.println();
    display();
    do {
        do {

            if (moveCount % 2 == 0) {
                player = "O";
            } else {
                player = "X";
            }

            do {
                int userRow = SafeInput.getRangedInt(in, "Which row would you like to play?", 1, 3);
                userRow = userRow - 1;
                int userCol = SafeInput.getRangedInt(in, "Which column?", 1, 3);
                userCol = userCol - 1;
                userInput = userRow + ", " + userCol;
                validMove = isValidMove(userRow,userCol);
            }while(!validMove);
            switch (userInput) {
                case "0, 0":
                    Main.board[0][0] = player;
                    break;
                case "0, 1":
                    Main.board[0][1] = player;
                    break;
                case "0, 2":
                    Main.board[0][2] = player;
                    break;
                case "1, 0":
                    Main.board[1][0] = player;
                    break;
                case "1, 1":
                    Main.board[1][1] = player;
                    break;
                case "1, 2":
                    Main.board[1][2] = player;
                    break;
                case "2, 0":
                    Main.board[2][0] = player;
                    break;
                case "2, 1":
                    Main.board[2][1] = player;
                    break;
                case "2, 2":
                    Main.board[2][2] = player;
                    break;
            }
            display();
            moveCount++;
            win = isWin(player,moveCount);
        } while (!win);
        clearBoard();
        moveCount = 1;
        playAgain = SafeInput.getYNConfirm(in, "Would you like to play again?");
    }while(playAgain);
}

private static void clearBoard()
{
    for(int row = 0; row < Main.ROW; row++)
    {
        for(int col = 0; col< Main.COL; col++)
        {
            Main.board[row][col]=" ";
        }
    }
}
private static void display()
{
    System.out.println(Main.board[0][0] + "|" + Main.board[0][1] + "|" + Main.board[0][2]);
    System.out.println("-----");
    System.out.println(Main.board[1][0] + "|" + Main.board[1][1] + "|" + Main.board[1][2]);
    System.out.println("-----");
    System.out.println(Main.board[2][0] + "|" + Main.board[2][1] + "|" + Main.board[2][2]);

}

private static boolean isValidMove(int row, int col)
{
boolean retVal = false;
if(Main.board[row][col].equals(" ")){
    retVal = true;
}
else
    System.out.println("Not a valid move! Try again!");
return retVal;
}

private static boolean isWin (String player, int moveCount)
{
    boolean retVal = false;
    if(moveCount >= 5) {
        if (isColWin(player)) {
            if (player.equals("X")) {
                System.out.println("X wins!");
            } else {
                System.out.println("O wins!");
            }
            retVal = true;
        } else if (isRowWin(player)) {
            if (player.equals("X")) {
                System.out.println("X wins!");
            } else {
                System.out.println("O wins!");
            }
            retVal = true;
        } else if (isDiagonalWin(player)) {
            if (player.equals("X")) {
                System.out.println("X wins!");
            } else {
                System.out.println("O wins!");
            }
            retVal = true;
        } else if (isTie(moveCount)) {
            System.out.println("It's a tie!");
            retVal = true;
        }
    }
    return retVal;
}

private static boolean isColWin(String player)
{
    boolean retVal = false;
    if((Main.board[0][0] == "X" && Main.board [1][0] == "X" && Main.board [2][0] == "X") ||
            (Main.board[0][1] == "X" && Main.board [1][1] == "X" && Main.board [2][1] == "X") ||
            (Main.board[0][2] == "X" && Main.board [1][2] == "X" && Main.board [2][2] == "X"))
    {
        retVal = true;
    }
    if((Main.board[0][0] == "O" && Main.board [1][0] == "O" && Main.board [2][0] == "O") ||
            (Main.board[0][1] == "O" && Main.board [1][1] == "O" && Main.board [2][1] == "O") ||
            (Main.board[0][2] == "O" && Main.board [1][2] == "O" && Main.board [2][2] == "O"))
    {
        retVal = true;
    }
    return retVal;
}
private static boolean isRowWin(String player)
{
    boolean retVal = false;
    if((Main.board[0][0] == "X" && Main.board [0][1] == "X" && Main.board [0][2] == "X") ||
            (Main.board[1][0] == "X" && Main.board [1][1] == "X" && Main.board [1][2] == "X") ||
            (Main.board[2][0] == "X" && Main.board [2][1] == "X" && Main.board [2][2] == "X"))
    {
        retVal = true;
    }
    if((Main.board[0][0] == "O" && Main.board [0][1] == "O" && Main.board [0][2] == "O") ||
            (Main.board[1][0] == "O" && Main.board [1][1] == "O" && Main.board [1][2] == "O") ||
            (Main.board[2][0] == "O" && Main.board [2][1] == "O" && Main.board [2][2] == "O"))
    {
        retVal = true;
    }

    return retVal;
}
private static boolean isDiagonalWin(String player)
{
    boolean retVal = false;
    if((Main.board[0][0] == "X" && Main.board [1][1] == "X" && Main.board [2][2] == "X") ||
            (Main.board[0][2] == "X" && Main.board [1][1] == "X" && Main.board [2][0] == "X"))
    {
        retVal = true;
    }
    if((Main.board[0][0] == "O" && Main.board [1][1] == "O" && Main.board [2][2] == "O") ||
            (Main.board[0][2] == "O" && Main.board [1][1] == "O" && Main.board [2][0] == "O"))
    {
        retVal = true;
    }

    return retVal;
}
private static boolean isTie(int moveCount)
{
    boolean retVal = false;
    if(moveCount == 10){
        retVal = true;
    }
    return retVal;
}