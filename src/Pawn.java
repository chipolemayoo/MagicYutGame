import javax.swing.*;
import java.awt.*;

public class Pawn extends JLabel {
    private int         currentIndex;
    private boolean     isFinished;
    private String       pawnImg;
    public int pawnNumber;

    public Pawn(){setBounds(0,0,90,90);}
    public Pawn(String img, int x, int y, int width, int height, int number){
        currentIndex = 0;
        isFinished = false;
        pawnImg = img;
        setBounds(x,y,width,height);

        pawnNumber = number;
        
        ImageIcon originalIcon = new ImageIcon(img);
        Image image = originalIcon.getImage();
        Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(img));
    }// constructor

    //  get, set

    public int getCurrentIndex(){ return currentIndex; }
    public boolean isFinished(){ return isFinished; }
    public String ImgSource(){ return pawnImg; }
    public void setIndex(int idx){ currentIndex = idx;}
    public void setFinished(boolean a){ isFinished = a; }

    //  methods
    public void setPawnImg(String img){
        pawnImg= img;
        // setIcon(new ImageIcon(img));
        if (this.getWidth() > 0 && this.getHeight() > 0) {
            ImageIcon originalIcon = new ImageIcon(img);
            Image image = originalIcon.getImage();

            Image resizedImage = image.getScaledInstance(this.getWidth(), this.getHeight(), Image.SCALE_SMOOTH);
            setIcon(new ImageIcon(resizedImage));
        } else {
            setIcon(new ImageIcon(img));
        }
    }

    public void Pawn_init(){
        this.currentIndex=0;
        this.isFinished=false;
    }
}
