package pieces;

import main.Board;

import javax.imageio.IIOException;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Piece {
    public int col, row;
    public int xPos, yPos;
    public  boolean isWhite;
    public String name;
    public int value;
    public boolean isFirstMove = true;
    BufferedImage sheet;
    {
        try {

            var stream = ClassLoader.getSystemResourceAsStream("pieces.png");

            System.out.println(stream);

            sheet = ImageIO.read(stream);

            System.out.println(sheet);

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
    protected int sheetScale = sheet.getWidth()/6;
     Image sprite;

    Board board;

    public Piece(Board board){
        this.board =board;
    }

    public boolean isValidMovement(int col, int row){ return true;}
    public boolean moveCollidesWithPiece(int col, int row){return false;}

    public void paint(Graphics2D g2d){
        g2d.drawImage(sprite,xPos + 30 ,yPos + 10,null);
    }
}
