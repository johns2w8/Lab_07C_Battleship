import javax.swing.*;

public class Tile extends JButton
{
    private boolean hasShip;
    private boolean guessed;
    private boolean hit;
    private int row;
    private int col;
    private Ship ship;

    public Tile(int r, int c)
    {
        row = r;
        col = c;

        hasShip = false;
        guessed = false;
        hit = false;

        ship = null;
    }

    public void placeShip(Ship s)
    {
        ship = s;
        hasShip = true;
    }

    public boolean guess()
    {
        guessed = true;

        if(hasShip)
        {
            hit = true;

            boolean sunk = ship.registerHit();

            if(sunk)
            {
                JOptionPane.showMessageDialog(null, ship.getShipName() + " sunk!");
            }

            return true;
        }

        return false;
    }

    public boolean hasShip()
    {
        return hasShip;
    }

    public boolean isGuessed()
    {
        return guessed;
    }

    public boolean isHit()
    {
        return hit;
    }

    public int getRow()
    {
        return row;
    }

    public int getCol()
    {
        return col;
    }

}


