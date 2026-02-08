import greenfoot.*;

public class Berry extends Actor
{
    public Berry()
    {
        createImage();
    }
    
    private void createImage()
    {
        GreenfootImage img = new GreenfootImage(20, 25);
        img.setColor(new Color(34, 139, 34));
        img.fillOval(0, 10, 20, 15);
        img.setColor(Color.RED);
        img.fillOval(3, 12, 5, 5);
        img.fillOval(12, 12, 5, 5);
        img.fillOval(7, 7, 5, 5);
        setImage(img);
    }
}
