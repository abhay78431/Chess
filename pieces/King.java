package pieces;
import main.Board;
import main.Move;

import java.awt.image.BufferedImage;

public class King extends Piece{
    public King(Board board, int col, int row, boolean isWhite){
        super(board);
        this.col =col;
        this.row =row;
        this.xPos =   col* board.tileSize;
        this.yPos =  row* board.tileSize;
        this.isWhite=isWhite;
        this.name="King";
        this.sprite = sheet.getSubimage(0, isWhite ? 0 : sheetScale,sheetScale, sheetScale ).getScaledInstance(board.tileSize, board.tileSize, BufferedImage.SCALE_SMOOTH);
    }

    public boolean isValidMovement(int col, int row){
        return Math.abs(col - this.col) <= 1 &&
                Math.abs(row - this.row) <= 1 &&
                !(col == this.col && row == this.row) ||
                canCastle(col, row);
    }

    private boolean canCastle(int col, int row){
        if (this.row == row){

            // King side
            if (col == 6){
                Piece rook = board.getPiece(7, row);
                if (rook != null &&
                        rook.isFirstMove &&
                        isFirstMove){
                    return board.getPiece(5, row) == null &&
                            board.getPiece(6, row) == null;
                }
            }

            // Queen side
            else if (col == 2){
                Piece rook = board.getPiece(0, row);
                if (rook != null &&
                        rook.isFirstMove &&
                        isFirstMove){
                    return board.getPiece(1, row) == null &&
                            board.getPiece(2, row) == null &&
                            board.getPiece(3, row) == null;
                }
            }
        }

        return false;
    }
}
