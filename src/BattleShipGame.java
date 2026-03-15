import javax.swing.*;

public class BattleShipGame
{
    private Board board;
    private int totalHit, totalMiss, misses, strikes;
    private final int MAX_STRIKES = 3;
    private final int MISSES_FOR_STRIKE = 5;
    private boolean gameOver;

    public  BattleShipGame()
    {
        gameOver = false;
        board = new Board();
        totalHit = 0;
        totalMiss = 0;
        misses = 0;
        strikes = 0;

    }

    public Boolean processTurn(int row, int col)
    {
        if(gameOver)
        {
            return null;
        }

        Boolean hit = board.attack(row, col);

        if(hit)
        {
            totalHit++;
            misses = 0;
        }
        else
        {
            totalMiss++;
            misses++;

            if(misses >= MISSES_FOR_STRIKE)
            {
                strikes++;
                misses = 0;
            }
        }

        if (strikes >= MAX_STRIKES)
        {
            gameOver = true;
        }
        else if(totalHit >= 17)
        {
            gameOver = true;
        }

        return hit;
    }

    public int getTotalHit()
    {
        return totalHit;
    }

    public int getTotalMiss()
    {
        return totalMiss;
    }
    public int getMisses()
    {
        return misses;
    }
    public int getStrikes()
    {
        return strikes;
    }

    public int getMAX_STRIKES()
    {
        return MAX_STRIKES;
    }

    public boolean getGameOver()
    {
        return gameOver;
    }

}
