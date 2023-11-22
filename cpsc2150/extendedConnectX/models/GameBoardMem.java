package cpsc2150.extendedConnectX.models;

/*
  Janani Salai (jsalai), Janki Patel (janki7143), Dev Shah (devrshah)
  CPSC 2150 001 Project 3
  November 3, 2023
*/

import java.util.HashMap;
import java.util.*;
import java.util.Map;
import java.util.ArrayList;

public class GameBoardMem extends AbsGameBoard {
    private Map<Character, List<BoardPosition>> mapBoard = new HashMap<Character, List<BoardPosition>>();
    private int numRows, numCols, numToWin;

    public GameBoardMem(int row, int col, int win) {
        numRows = row;
        numCols = col;
        numToWin = win;
    }

    /**
     * Returns the number of rows that is in our Game Board
     * @pre minToWin <= return < maxRows
     * @post Returns the number of rows in our Game Board
     * @return number of rows in game board
     */
    public int getNumRows() {
        return numRows;
    }

    /**
     * Returns the number of columns that is in our Game Board
     * @pre minToWin <= return < maxCols
     * @post Returns the number of columns in our Game Board
     * @return number of columns in game board
     */
    public int getNumColumns() {
        return numCols;
    }

    /**
     * Returns the number of tokens in a row needed to win the game
     * @pre minToWin <= return <= maxToWin
     * @post Returns the tokens in a row needed to win the game
     * @return number of tokens in a row needed to win the game
     */
    public int getNumToWin() {
        return numToWin;
    }

    /**
     * Function to place specific character token in given position
     * @param p is the token to be placed on the game board
     * @param c is the column in which the token will be placed
     * @pre p is existing character token, c is a valid column in which a token can be placed
     * @post given character token will be placed in specified column
     */
    public void dropToken(char p, int c) {
        if(!mapBoard.containsKey(p)) {
            mapBoard.put(p, new ArrayList<>());
        }
        for(int i = 0; i < getNumRows(); i++) {
            BoardPosition board = new BoardPosition(i, c);
            if (whatsAtPos(board) == ' ') {
                mapBoard.get(p).add(board);
                break;
            }
        }
    }

    /**
     * Function to determine what is at the given position
     * @param pos is a BoardPosition object that gives the coordinates of a cell
     * @pre minToWin <= pos.getRow() < maxRows; minToWin <= pos.getColumn < maxCols
     * @post will return token of a player, or ' '
     * @return the character token of a player at position, or ' ' if blank
     */
    public char whatsAtPos(BoardPosition pos) {
        for(HashMap.Entry<Character, List<BoardPosition>> map : mapBoard.entrySet()) {
            if(isPlayerAtPos(pos, map.getKey())) {
                return map.getKey();
            }
        }
        return ' ';
    }

    /**
     * Overridden function to determine if the player is at the given position
     * @param pos is a position in grid
     * @param p is the character token of the player
     * @pre character must be existing token character, and pos is of format (row, col)
     * @post true iff pos on board is available, false otherwise
     * @return true if player is at given position, false otherwise
     */
    @Override
    public boolean isPlayerAtPos(BoardPosition pos, char p) {
        if(!mapBoard.containsKey(p)) {
            return false;
        }else {
            for(BoardPosition boardpos : mapBoard.get(p)) {
                if(boardpos.equals(pos)) {
                    return true;
                }
            }
        }
        return false;
    }
}