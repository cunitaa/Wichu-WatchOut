import greenfoot.*;

public class play extends World
{   public boolean isGameOver = false; 
    private int score = 0;              
    private int scoreTimer = 0;         
    private int spawnCounter = 0;       
    private int spawnRate = 100;        
    private int difficultyTimer = 0;    
    private final greenfoot.Color COLOR_BLUE = new greenfoot.Color(137, 207, 240); 
    private final greenfoot.Color COLOR_TOSCA = new greenfoot.Color(175, 238, 238); 
    
    public play()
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
    {   Wichu wichu = new Wichu();
        addObject(wichu, getWidth() / 2, getHeight() - 50);
    }

    public void act()
    {   if (!isGameOver) 
        {   scoreTimer++;
            if (scoreTimer >= 60)
            {   score++;
                scoreTimer = 0; 
                checkDifficulty(); 
            }
            spawnCounter++;
            if (spawnCounter >= spawnRate) { 
                spawnRandomGummy(); 
                spawnCounter = 0;
            }
            showScore(); 
        }
    }

    private void spawnRandomGummy()
    {   int x = Greenfoot.getRandomNumber(getWidth());
        int randomGummy = Greenfoot.getRandomNumber(4) + 1; // Menghasilkan 1-4
        
        if (randomGummy == 1) {
            addObject(new gummy1(), x, 0);
        } 
        else if (randomGummy == 2) {
            addObject(new gummy2(), x, 0);
        } 
        else if (randomGummy == 3) {
            addObject(new gummy3(), x, 0);
        } 
        else {
            addObject(new gummy4(), x, 0);
        }
    }
    
    private void showScore()
    {   getBackground().setColor(greenfoot.Color.DARK_GRAY);
        showText("Score: " + score, 50, 25);
    }

    private void checkDifficulty()
    {   difficultyTimer++;
        
        if (difficultyTimer >= 10 && spawnRate > 15) 
        {   spawnRate = spawnRate - 5; 
            difficultyTimer = 0;
        }
    }
    
    public void gameOverScreen()
    {   Greenfoot.setWorld(new GameoverWorld(score));
    }
}