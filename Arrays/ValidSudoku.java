package Arrays;
/*
You are given a 9 x 9 Sudoku board board. A Sudoku board is valid if the following rules are followed:

Each row must contain the digits 1-9 without duplicates.
Each column must contain the digits 1-9 without duplicates.
Each of the nine 3 x 3 sub-boxes of the grid must contain the digits 1-9 without duplicates.
Return true if the Sudoku board is valid, otherwise return false

Note: A board does not need to be full or be solvable to be valid.

Input: board =
[["1","2",".",".","3",".",".",".","."],
 ["4",".",".","5",".",".",".",".","."],
 [".","9","8",".",".",".",".",".","3"],
 ["5",".",".",".","6",".",".",".","4"],
 [".",".",".","8",".","3",".",".","5"],
 ["7",".",".",".","2",".",".",".","6"],
 [".",".",".",".",".",".","2",".","."],
 [".",".",".","4","1","9",".",".","8"],
 [".",".",".",".","8",".",".","7","9"]]

Output: true
 */
import java.util.*;
public class ValidSudoku {
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            Set<Character> seenRow = new HashSet<>();
            Set<Character> seenCol = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.')
                {
                    if (board[j][i] == '.') continue;
                    if (seenCol.contains(board[j][i])) return false;
                    seenCol.add(board[j][i]);
                    continue;
                }
                if (seenRow.contains(board[i][j])) return false;
                seenRow.add(board[i][j]);

                if (board[j][i] == '.') continue;
                if (seenCol.contains(board[j][i])) return false;
                seenCol.add(board[j][i]);


            }
        }
        // for (int col = 0; col < 9; col++) {
        //     Set<Character> seen = new HashSet<>();
        //     for (int i = 0; i < 9; i++) {
        //         if (board[i][col] == '.') continue;
        //         if (seen.contains(board[i][col])) return false;
        //         seen.add(board[i][col]);
        //     }
        // }

        for (int square = 0; square < 9; square++) {
            Set<Character> seen = new HashSet<>();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    int row = (square / 3) * 3 + i;
                    int col = (square % 3) * 3 + j;
                    if (board[row][col] == '.') continue;
                    if (seen.contains(board[row][col])) return false;
                    seen.add(board[row][col]);
                }
            }
        }
        return true;

    }
    /*
    +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    Other Solution
    +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') continue;
                char num = board[i][j];
                board[i][j] = '.';
                if (!isValid(board, i, j, num)) return false;
                board[i][j] = num;
            }
        }
        return true;
    }
    public boolean isValid(char[][] board, int row, int col, char num) {
        // Check row
        for (int j = 0; j < 9; j++) {
            if (board[row][j] == num) return false;
        }
        // Check column
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == num) return false;
        }
        // Check 3x3 grid
        int sRow = (row / 3) * 3;
        int sCol = (col / 3) * 3;
        for (int i = sRow; i < sRow + 3; i++) {
            for (int j = sCol; j < sCol + 3; j++) {
                if (board[i][j] == num) return false;
            }
        }
        return true;
    }
     */

}
