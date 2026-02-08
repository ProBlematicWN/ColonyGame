import greenfoot.*;

public class ColonyWorld extends World
{
    private int wood = 0;
    private int stone = 0;
    private int food = 0;
    private int score = 0;
    
    private int timeFrames = 0;
    private int timeSeconds = 0;

    
    public ColonyWorld()
    {    
        super(800, 600, 1);
        prepare();
    }
    
    private void prepare() //генерация мира
    {
        addObject(new Colonist(), 400, 300);
        
        food = 5;
        
        spawnResources();
    }
    
    public void act()
    {
        
        timeFrames++;
        if (timeFrames >= 60)
        {
            timeSeconds++;
            timeFrames = 0;
        }

        showText(
            "Время: " + timeSeconds + "с | Дерево: " + wood +
            " | Камень: " + stone +
            " | Еда: " + food +
            " | Очки: " + score,
            400, 20);

        
        boolean noTrees = getObjects(Tree.class).isEmpty();
        boolean noRocks = getObjects(Rock.class).isEmpty();

        if (noTrees && noRocks /* && noFood */)
        {           
            showText(
                "Игра окончена!\nВремя: " + timeSeconds + " сек\nСчёт: " + score,
                400, 300
            );
            Greenfoot.stop();

        }
    }
    
    private void spawnResources()
    {
        for (int i = 0; i < 8; i++)
        {
            addObject(new Tree(), Greenfoot.getRandomNumber(760) + 20, Greenfoot.getRandomNumber(560) + 20);
        }
        
        for (int i = 0; i < 6; i++)
        {
            addObject(new Rock(), Greenfoot.getRandomNumber(760) + 20, Greenfoot.getRandomNumber(560) + 20);
        }
        
        for (int i = 0; i < 5; i++)
        {
            addObject(new Berry(), Greenfoot.getRandomNumber(760) + 20, Greenfoot.getRandomNumber(560) + 20);
        }
    }
    
    public void addWood(int amount) 
    { 
        wood += amount; 
        score += amount * 2;
    }
    
    public void addStone(int amount) 
    { 
        stone += amount; 
        score += amount * 3;
    }
    
    public void addFood(int amount) 
    { 
        food += amount; 
        score += amount * 5;
    }
    
    public int getFood() 
    { 
        return food; 
    }
    
    public boolean useFood(int amount)
    {
        if (food >= amount)
        {
            food -= amount;
            return true;
        }
        return false;
    }
    
    public boolean useWood(int amount)
    {
        if (wood >= amount)
        {
            wood -= amount;
            return true;
        }
        return false;
    }
    
    public int getWood()
    {
        return wood;
    }
}
