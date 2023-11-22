package cpsc2150.extendedConnectX.models;

import cpsc2150.extendedConnectX.models.BoardPosition;
import cpsc2150.extendedConnectX.models.GameBoard;
import cpsc2150.extendedConnectX.models.IGameBoard;
import org.junit.Test;

import static org.junit.Assert.*;

public class TestGameBoard {
    private IGameBoard gameBoard(int row, int col, int numToWin) {
        return new GameBoard(row, col, numToWin);
    }

    private String boardToString(char [][] boardArray, int row, int col) {
        String temp = "";
        for(int i = 0; i < col; i++) {
            if(i < 10) {
                temp += "| " + i;
            }else {
                temp += "| " + i;
            }
        }
        temp += "|\n";

        for(int i = row - 1; i >= 0; i--) {
            for(int j = 0; j < col; j++) {
                temp += "|" + boardArray[i][j] + " ";
            }
            temp += "|\n";
        }

        return temp;
    }

    /*****TEST CONSTRUCTOR*****/
    @Test
    //test constructor - build game board with minimum dimension
    public void test_min_dim() {
        int min = 3;
        char [][] boardArray = new char [min][min];
        for(int i = 0; i < min; i++) {
            for(int j = 0; j < min; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(min, min, min);
        assertEquals(board.toString(), boardToString(boardArray, min, min));
        assertEquals(min, board.getNumToWin());
    }

    @Test
    //test constructor - build game board with maximum dimension
    public void test_max_dim() {
        int max = 100;
        char [][] boardArray = new char [max][max];
        for(int i = 0; i < max; i++) {
            for(int j = 0; j < max; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(max, max, max);
        assertEquals(board.toString(), boardToString(boardArray, max, max));
        assertEquals(max, board.getNumToWin());
    }

    @Test
    //test constructor - build game board with different row and column values
    public void test_diff_dim() {
        char [][] boardArray = new char [4][5];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 5; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 5, 3);
        assertEquals(board.toString(), boardToString(boardArray, 4, 5));
    }

    /*****TEST CHECKIFFREE*****/
    @Test
    //test checkIfFree when column is empty
    public void test_checkIfFree_empty_col() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        assertTrue(board.checkIfFree(2));
    }

    @Test
    //test checkIfFree when column is full
    public void test_checkIfFree_full_col() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 4; i++) {
            board.dropToken('O', 2);
        }
        assertFalse(board.checkIfFree(2));
    }

    @Test
    //test checkIfFree when column is almost full
    public void test_checkIfFree_almost_full_col() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 3; i++) {
            board.dropToken('O', 2);
        }
        assertTrue(board.checkIfFree(2));
    }

    /*****TEST CHECKHORIZWIN*****/
    @Test
    //test horizWin when there is horizontal win
    public void test_checkHorizWin_win() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 3; i++) {
            board.dropToken('O', i);
        }
        assertTrue(board.checkHorizWin(new BoardPosition(0, 2), 'O'));
    }

    @Test
    //test horizWin when there is no horizontal win
    public void test_checkHorizWin_no_win() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        assertFalse(board.checkHorizWin(new BoardPosition(0, 2), 'O'));
    }

    @Test
    //tests checkHorizWin with board that does not have 3 in a row yet
    public void test_checkHorizWin_no_win_yet() {
        char [][] boardArray;
        boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 2; i++) {
            board.dropToken('O', i);
        }
        assertFalse(board.checkHorizWin(new BoardPosition(0, 3), 'O'));
    }

    @Test
    //tests checkHorizWin with board that contains a vertical win
    public void test_checkHorizWin_vert_win() {
        char [][] boardArray;
        boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 3; i++) {
            board.dropToken('O', 2);
        }
        assertFalse(board.checkHorizWin(new BoardPosition(0, 3), 'O'));
    }

    /*****TEST CHECKVERTWIN*****/
    @Test
    //test horizWin when there is horizontal win
    public void test_vertWin_win() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 3; i++) {
            board.dropToken('O', 2);
        }
        assertTrue(board.checkVertWin(new BoardPosition(0, 2), 'O'));
    }

    @Test
    //test horizWin when there is no horizontal win
    public void test_vertWin_no_win() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        assertFalse(board.checkVertWin(new BoardPosition(0, 2), 'O'));
    }

    @Test
    //tests checkHorizWin with board that does not have 3 in a row yet
    public void test_checkVertWin_no_win_yet() {
        char [][] boardArray;
        boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 2; i++) {
            board.dropToken('O', 2);
        }
        assertFalse(board.checkVertWin(new BoardPosition(0, 2), 'O'));
    }

    @Test
    //tests checkHorizWin with board that contains a vertical win
    public void test_checkVertWin_horiz_win() {
        char [][] boardArray;
        boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 3; i++) {
            board.dropToken('O', i);
        }
        assertFalse(board.checkVertWin(new BoardPosition(0, 2), 'O'));
    }

    /*****TEST CHECKDIAGWIN*****/
    @Test
    //tests checkDiagWin with no win
    public void test_checkDiagWin_no_win() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        assertFalse(board.checkDiagWin(new BoardPosition(0, 0), 'O'));
    }

    @Test
    //tests checkDiagWin with left diagonal no win
    public void test_checkDiagWin_left_no_win() {
        char [][] boardArray = new char [3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                boardArray[i][j] = ' ';
            }
        }

        //dropToken
        boardArray[0][0] = 'O';
        boardArray[0][1] = 'X';
        boardArray[0][2] = 'O';

        IGameBoard board = gameBoard(3, 3, 3);
        board.dropToken('O', 0);
        board.dropToken('X', 1);
        board.dropToken('O', 2);

        assertFalse(board.checkDiagWin(new BoardPosition(1, 2), 'O'));
    }

    @Test
    //tests checkDiagWin with right diagonal no win
    public void test_checkDiagWin_right_no_win() {
        char [][] boardArray = new char [3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                boardArray[i][j] = ' ';
            }
        }

        //gameplay
        boardArray[0][2] = 'O';
        boardArray[0][1] = 'X';
        boardArray[0][0] = 'O';

        IGameBoard board = gameBoard(3, 3, 3);
        board.dropToken('O', 2);
        board.dropToken('X', 1);
        board.dropToken('O', 0);

        assertFalse(board.checkDiagWin(new BoardPosition(2, 0), 'O'));
    }

    @Test
    //tests checkDiagWin with left diagonal win
    public void test_checkDiagWin_left_win() {
        char [][] boardArray = new char [3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                boardArray[i][j] = ' ';
            }
        }

        //gameplay
        boardArray[0][0] = 'O';
        boardArray[0][1] = 'X';
        boardArray[1][1] = 'O';
        boardArray[2][1] = 'X';
        boardArray[0][2] = 'O';
        boardArray[1][2] = 'X';
        boardArray[2][2] = 'O';

        IGameBoard board = gameBoard(3, 3, 3);
        board.dropToken('O', 0);
        board.dropToken('X', 1);
        board.dropToken('O', 1);
        board.dropToken('X', 1);
        board.dropToken('O', 2);
        board.dropToken('X', 2);
        board.dropToken('O', 2);

        assertTrue(board.checkDiagWin(new BoardPosition(2, 2), 'O'));
    }

    @Test
    //tests checkDiagWin with right diagonal win
    public void test_checkDiagWin_right_win() {
        char [][] boardArray = new char [3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                boardArray[i][j] = ' ';
            }
        }

        //gameplay
        boardArray[0][2] = 'O';
        boardArray[0][1] = 'X';
        boardArray[0][0] = 'O';
        boardArray[1][0] = 'X';
        boardArray[1][1] = 'O';
        boardArray[2][1] = 'X';
        boardArray[2][0] = 'O';

        IGameBoard board = gameBoard(3, 3, 3);
        board.dropToken('O', 2);
        board.dropToken('X', 1);
        board.dropToken('O', 0);
        board.dropToken('X', 0);
        board.dropToken('O', 1);
        board.dropToken('X', 1);
        board.dropToken('O', 0);

        assertTrue(board.checkDiagWin(new BoardPosition(2, 0), 'O'));
    }

    @Test
    //tests checkDiagWin with almost left diagonal win
    public void test_checkDiagWin_left_almost_win() {
        char [][] boardArray = new char [3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                boardArray[i][j] = ' ';
            }
        }

        //gameplay
        boardArray[0][0] = 'O';
        boardArray[0][1] = 'X';
        boardArray[1][1] = 'O';
        boardArray[1][2] = 'X';
        boardArray[0][2] = 'O';

        IGameBoard board = gameBoard(3, 3, 3);
        board.dropToken('O', 0);
        board.dropToken('X', 1);
        board.dropToken('O', 1);
        board.dropToken('X', 2);
        board.dropToken('O', 2);

        assertTrue(board.checkDiagWin(new BoardPosition(2, 2), 'O'));
    }

    @Test
    //tests checkDiagWin with almost right diagonal win
    public void test_checkDiagWin_right_almost_win() {
        char [][] boardArray = new char [3][3];
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                boardArray[i][j] = ' ';
            }
        }

        //gameplay
        boardArray[0][2] = 'O';
        boardArray[0][1] = 'X';
        boardArray[0][0] = 'O';
        boardArray[1][0] = 'X';
        boardArray[1][1] = 'O';

        IGameBoard board = gameBoard(3, 3, 3);
        board.dropToken('O', 2);
        board.dropToken('X', 1);
        board.dropToken('O', 0);
        board.dropToken('X', 0);
        board.dropToken('O', 1);

        assertTrue(!(board.checkDiagWin(new BoardPosition(0, 2), 'O')));
    }

    @Test
    //tests checkDiagWin right diagonal more than 3 in a row
    public void test_checkDiagWin_right_extra_win() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }

        //gameplay
        boardArray[0][3] = 'O';
        boardArray[0][2] = 'X';
        boardArray[1][2] = 'O';
        boardArray[0][1] = 'X';
        boardArray[0][0] = 'O';
        boardArray[1][1] = 'X';
        boardArray[2][1] = 'O';
        boardArray[1][0] = 'X';
        boardArray[2][0] = 'O';
        boardArray[3][1] = 'X';
        boardArray[3][0] = 'O';

        IGameBoard board = gameBoard(4, 4, 3);
        board.dropToken('O', 3);
        board.dropToken('X', 2);
        board.dropToken('O', 2);
        board.dropToken('X', 1);
        board.dropToken('O', 0);
        board.dropToken('X', 1);
        board.dropToken('O', 1);
        board.dropToken('X', 0);
        board.dropToken('O', 0);
        board.dropToken('X', 1);
        board.dropToken('O', 0);

        assertFalse(board.checkDiagWin(new BoardPosition(3, 3), 'O'));
    }

    /*****TEST CHECKTIE*****/
    @Test
    //tests checkTie with an empty board
    public void test_checkTie_empty() {
        char[][] boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        assertFalse(board.checkTie());
    }

    @Test
    //tests checkTie with a full board
    public void test_checkTie_full() {
        char[][] boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = 'O';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                board.dropToken('O', i);
            }
        }
        assertTrue(board.checkTie());
    }

    @Test
    //tests checkTie with a board that has tokens, but is not full
    public void test_checkTie_no_tie() {
        char[][] boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = 'O';
                if(j == 3) {
                    boardArray[i][j] = ' ';
                }
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                board.dropToken('O', i);
            }
        }
        assertFalse(board.checkTie());
    }

    @Test
    //tests checkTie with a board that contains a horizontal win
    public void test_checkTie_horiz_win() {
        char [][] boardArray = new char [4][4];
        for(int i = 0; i < 4; i++) {
            for(int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }
        IGameBoard board = gameBoard(4, 4, 3);
        for(int i = 0; i < 3; i++) {
            board.dropToken('O', i);
        }
        assertFalse(board.checkTie());
    }

    /*****TEST WHATSATPOS*****/
    @Test
    public void test_whatsAtPos_empty(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);

        assertEquals(' ', board.whatsAtPos(new BoardPosition(0, 0)));

    }

    @Test
    public void test_whatsAtPos_playerX(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);
        board.dropToken('X',0);
        assertEquals('X', board.whatsAtPos(new BoardPosition(0, 0)));

    }
    @Test
    public void test_whatsAtPos_noPlayer(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);
        board.dropToken('X',0);
        assertEquals(' ', board.whatsAtPos(new BoardPosition(0, 1)));

    }

    @Test
    public void test_whatsAtPos_playerB(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);
        board.dropToken('B',0);
        assertEquals('B', board.whatsAtPos(new BoardPosition(0, 0)));

    }

    @Test
    public void test_whatsAtPos_plyerO(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);
        board.dropToken('X',0);
        board.dropToken('O',2);
                assertEquals('O', board.whatsAtPos(new BoardPosition(0, 2)));

    }


    /*****TEST ISPLAYERATPOS*****/
    @Test
    //tests for a char in an empty board
    public void test_isPlayerAtPos_empty(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);

        assertFalse(board.isPlayerAtPos(new BoardPosition(0, 0), 'X'));
    }

    @Test
    //tests for a char that is in the board at the position chosen
    public void test_isPlayerAtPos_playerX(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);

        board.dropToken('X',0);

        assertTrue(board.isPlayerAtPos(new BoardPosition(0, 0), 'X'));
    }

    @Test
    //tests for a char that not X or O but is in the board at the position chosen
    public void test_isPlayerAtPos_playerM(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);

        board.dropToken('M',0);

        assertTrue(board.isPlayerAtPos(new BoardPosition(0, 0), 'M'));
    }

    @Test
    //tests for a char that is in the board but is at a different than the position chosen
    public void test_isPlayerAtPos_wrongCell(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);

        board.dropToken('X',0);

        assertFalse(board.isPlayerAtPos(new BoardPosition(0, 1), 'X'));
    }
    @Test
    //tests for a char that is in the board at the position chosen
    public void test_isPlayerAtPos_2Player(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                boardArray[i][j] = ' ';
            }
        }

        IGameBoard board = gameBoard(4, 4, 3);

        board.dropToken('X',0);
        board.dropToken('O',1);

        assertTrue(board.isPlayerAtPos(new BoardPosition(0, 1), 'O'));
    }
    /*****TEST DROPTOKEN*****/
    @Test
    public void test_dropToken_leftMost(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }

        boardArray[0][0] = 'X';

        IGameBoard board = gameBoard(4,4,3);
        board.dropToken('X',0);
        assertEquals(board.toString(), boardToString(boardArray, 4, 4));
    }

    @Test
    public void test_dropToken_rightMost(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }

        boardArray[0][3] = 'X';

        IGameBoard board = gameBoard(4,4,3);
        board.dropToken('X',3);
        assertEquals(board.toString(), boardToString(boardArray, 4, 4));
    }

    @Test
    public void test_dropToken_allX(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = 'X';
            }
        }

        IGameBoard board = gameBoard(4,4,3);
        int rows = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++){
                board.dropToken('X', i);
            }
        }
        assertEquals(board.toString(), boardToString(boardArray, 4, 4));
    }
    @Test
    public void test_dropToken_2Players(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }

        boardArray[0][0] = 'X';
        boardArray[0][1] = 'O';

        IGameBoard board = gameBoard(4,4,3);
        board.dropToken('X',0);
        board.dropToken('O',1);
        assertEquals(board.toString(), boardToString(boardArray, 4, 4));
    }

    @Test
    public void test_dropToken_randChar(){
        char[][] boardArray;
        boardArray = new char[4][4];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                boardArray[i][j] = ' ';
            }
        }

        boardArray[0][0] = 'H';
        boardArray[0][1] = 'R';
        boardArray[0][2] = 'T';
        boardArray[1][0] = 'T';

        IGameBoard board = gameBoard(4,4,3);
        board.dropToken('H',0);
        board.dropToken('R',1);
        board.dropToken('T',2);
        board.dropToken('T',0);
        assertEquals(board.toString(), boardToString(boardArray, 4, 4));
    }
}
