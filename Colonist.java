import greenfoot.*;

public class Colonist extends Actor
{
    private int hunger = 100;
    private int hungerTimer = 0;
    
    public Colonist()
    {
        createImage();
    }
    
    public void act()
    {
        handleMovement();
        handleHunger();
        collectResources();
    }
    
    private void handleMovement()
    {
        int dx = 0, dy = 0;
        
        if (Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("a"))
            dx = -3;
        if (Greenfoot.isKeyDown("right") || Greenfoot.isKeyDown("d"))
            dx = 3;
        if (Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("w"))
            dy = -3;
        if (Greenfoot.isKeyDown("down") || Greenfoot.isKeyDown("s"))
            dy = 3;
        
        setLocation(getX() + dx, getY() + dy);
    }
    
    private void handleHunger()
    {
        hungerTimer++;
        if (hungerTimer > 60)
        {
            hunger--;
            hungerTimer = 0;
            
            if (hunger <= 0)
            {
                getWorld().removeObject(this);
            }
            
            if (hunger < 30)
            {
                ColonyWorld world = (ColonyWorld) getWorld();
                if (world.useFood(1))
                {
                    hunger = Math.min(100, hunger + 30);
                }
            }
        }
    }
    
    private void collectResources()
    {
        if (Greenfoot.isKeyDown("space"))
        {
            ColonyWorld world = (ColonyWorld) getWorld();
            
            Actor tree = getOneIntersectingObject(Tree.class);
            if (tree != null)
            {
                world.addWood(1);
                world.removeObject(tree);
                return;
            }
            
            Actor rock = getOneIntersectingObject(Rock.class);
            if (rock != null)
            {
                world.addStone(1);
                world.removeObject(rock);
                return;
            }
            
            Actor berry = getOneIntersectingObject(Berry.class);
            if (berry != null)
            {
                world.addFood(2);
                hunger = Math.min(100, hunger + 10);
                world.removeObject(berry);
                return;
            }
        }
    }
    
    public int getHunger()
    {
        return hunger;
    }
    
private void createImage()
{
    GreenfootImage img = new GreenfootImage(30, 30);

    img.setColor(Color.BLUE);
    img.fillOval(0, 0, 30, 30);

    img.setColor(Color.WHITE);
    img.drawString("C", 10, 20);

    setImage(img);
}

}