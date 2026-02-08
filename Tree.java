import greenfoot.*;

public class Tree extends Actor
{
    public Tree()
    {
        createImage();
    }
    
    private void createImage()
    {
        GreenfootImage img = new GreenfootImage(25, 35);
        img.setColor(new Color(101, 67, 33));
        img.fillRect(10, 15, 5, 20);
        img.setColor(new Color(34, 139, 34));
        img.fillOval(0, 0, 25, 25);
        setImage(img);
    }
}
