import greenfoot.*;

public class playbutton extends Actor
{
    public playbutton()
    {   GreenfootImage image = getImage();
        image.scale(40, 40);
        setImage(image);
    }
    
    public void act()
    {   if (Greenfoot.mouseClicked(this))
        {   Greenfoot.setWorld(new play());
        }
    }
}