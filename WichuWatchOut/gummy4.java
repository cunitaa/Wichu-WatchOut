import greenfoot.*;

public class gummy4 extends Actor
{   private int fallSpeed = 2;
    
    public gummy4() 
    {   GreenfootImage image = getImage();
        image.scale(40, 40); 
        setImage(image);
    }
    
    public void act()
    {   setLocation(getX(), getY() + fallSpeed);
        if (getY() >= getWorld().getHeight() - 1)
        {   getWorld().removeObject(this);
        }
    }
}