import greenfoot.*; 

public class Wichu extends Actor
{   private final int MOVE_SPEED = 5; 
    
    public Wichu()
    {   GreenfootImage image = getImage();
        image.scale(120, 70); 
        setImage(image);
    }
    
    public void act()
    {   checkMovement();
        checkGameOver(); 
    }

    private void checkMovement()
    {   int halfWidth = getImage().getWidth() / 2;
        int worldWidth = getWorld().getWidth();
        
        if (Greenfoot.isKeyDown("left"))
        {   if (getX() > halfWidth) { 
                setLocation(getX() - MOVE_SPEED, getY());
            }
        }
        
        if (Greenfoot.isKeyDown("right"))
        {   if (getX() < worldWidth - halfWidth) {
                setLocation(getX() + MOVE_SPEED, getY());
            }
        }
    }
    
    public void checkGameOver()
    {   if (isTouching(gummy1.class) || isTouching(gummy2.class) || isTouching(gummy3.class) || isTouching(gummy4.class))
        {   play myWorld = (play)getWorld();

            myWorld.isGameOver = true; 
            
            removeTouching(gummy1.class);
            removeTouching(gummy2.class);
            removeTouching(gummy3.class);
            removeTouching(gummy4.class);
            
            getWorld().removeObject(this);
            
            myWorld.gameOverScreen(); 
        }
    }
}