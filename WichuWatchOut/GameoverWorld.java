import greenfoot.*;

public class GameoverWorld extends World
{
    private final greenfoot.Color COLOR_BLUE = new greenfoot.Color(137, 207, 240); 
    private final greenfoot.Color COLOR_TOSCA = new greenfoot.Color(175, 238, 238); 

    public GameoverWorld(int finalScore)
    {   super(600, 500, 1); 
        drawGradientBackground();
        
        getBackground().setColor(greenfoot.Color.DARK_GRAY);
        
        showText("GAME OVER!", getWidth() / 2, 200);
        showText("Skor Akhir: " + finalScore, getWidth() / 2, 250);
        
        replaybutton restartButton = new replaybutton();
        addObject(restartButton, getWidth() / 2, 350); 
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
}