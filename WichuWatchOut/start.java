import greenfoot.*;

public class start extends World
{   private final greenfoot.Color COLOR_BLUE = new greenfoot.Color(137, 207, 240); // Baby Blue
    private final greenfoot.Color COLOR_TOSCA = new greenfoot.Color(175, 238, 238); // Baby Tosca

    public start()
    {   super(600, 500, 1); 
        drawGradientBackground(); 
        prepare();
    }
    
    private void drawGradientBackground()
    {   GreenfootImage bg = new GreenfootImage(getWidth(), getHeight());
        
        for (int y = 0; y < getHeight(); y++)
        {   double ratio = (double)y / getHeight();
            
            int r = (int)(COLOR_BLUE.getRed() * (1 - ratio) + COLOR_TOSCA.getRed() * ratio);
            int g = (int)(COLOR_BLUE.getGreen() * (1 - ratio) + COLOR_TOSCA.getGreen() * ratio);
            int b = (int)(COLOR_BLUE.getBlue() * (1 - ratio) + COLOR_TOSCA.getBlue() * ratio);
            
            greenfoot.Color gradientColor = new greenfoot.Color(r, g, b);
            bg.setColor(gradientColor);
            bg.drawLine(0, y, getWidth(), y);
        }
        setBackground(bg);
    }

    private void prepare()
    {   playbutton startButton = new playbutton();
        addObject(startButton, getWidth() / 2, 300); 
        
        getBackground().setColor(greenfoot.Color.DARK_GRAY); 
        
        showText("WICHU WATCHOUT", getWidth() / 2, 150);
        showText("Press START to Play", getWidth() / 2, 200);
    }
}