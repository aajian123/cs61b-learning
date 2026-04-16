package cs61b.proj0.game2048logic;

import cs61b.proj0.game2048rendering.Side;
import static cs61b.proj0.game2048logic.MatrixUtils.rotateLeft;
import static cs61b.proj0.game2048logic.MatrixUtils.rotateRight;

public class GameLogic {
      /** Moves the given tile up as far as possible, subject to the minR constraint.
     *
     * @param board the current state of the board
     * @param r     the row number of the tile to move up
     * @param c -   the column number of the tile to move up
     * @param minR  the minimum row number that the tile can land in, e.g.
     *              if minR is 2, the moving tile should move no higher than row 2.
     * @return      if there is a merge, returns the 1 + the row number where the merge occurred.
     *              if no merge occurs, then return 0.
     */
    public static int moveTileUpAsFarAsPossible(int[][] board, int r, int c, int minR) {
        // TODO: Fill this in in tasks 2, 3, 4
        int a=0;
        if(r>0)
        {
            while(board[r-1][c]==0&&(r-1)>=minR)
            {
                board[r-1][c]=board[r][c];
                board[r][c]=0;
                r=r-1;
                if(r==0)
                {
                    break;
                }
            }
        }
        if(r>0)
        {
            if(board[r-1][c]==board[r][c]&&(r-1)>=minR)
            {
                board[r-1][c]=board[r-1][c]*2;
                a=1;
                board[r][c]=0;
            }
        }
        if(a==1)
        {
            return r;
        }
        else
        {
            return 0;
        }
    }

    /**
     * Modifies the board to simulate the process of tilting column c
     * upwards.
     *
     * @param board     the current state of the board
     * @param c         the column to tilt up.
     */
    public static void tiltColumn(int[][] board, int c) {
        // TODO: fill this in in task 5
        int m=0;
        for(int i=1;i<4;i++)
        {
            m=moveTileUpAsFarAsPossible(board, i, c, m);
        }
        return;
    }

    /**
     * Modifies the board to simulate tilting all columns upwards.
     *
     * @param board     the current state of the board.
     */
    public static void tiltUp(int[][] board) {
        // TODO: fill this in in task 6
        for(int i=0;i<4;i++)
        {
            tiltColumn(board, i);
        }
        return;
    }

    /**
     * Modifies the board to simulate tilting the entire board to
     * the given side.
     *
     * @param board the current state of the board
     * @param side  the direction to tilt
     */
    public static void tilt(int[][] board, Side side) {
        // TODO: fill this in in task 7
        if (side == Side.EAST) 
        {
            rotateLeft(board);
            tiltUp(board);
            rotateRight(board);
            return;
        } 
        else if (side == Side.WEST) 
        {
            rotateRight(board);
            tiltUp(board);
            rotateLeft(board);
            return;
        } 
        else if (side == Side.SOUTH) 
        {
            rotateLeft(board);
            rotateLeft(board);
            tiltUp(board);
            rotateLeft(board);
            rotateLeft(board);
            return;
        }
        else
        {
            tiltUp(board);
            return;
        }
    }
}
