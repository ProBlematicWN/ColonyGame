import greenfoot.*;

public class Rock extends Actor
{
    public Rock()
    {
        createImage();
    }
    
    private void createImage()
    {
        GreenfootImage img = new GreenfootImage(30, 25);
        img.setColor(Color.GRAY);
        img.fillOval(0, 5, 30, 20);
        img.setColor(Color.DARK_GRAY);
        img.fillOval(5, 0, 15, 15);
        setImage(img);
    }
}
