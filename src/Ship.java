public class Ship
{
    private int shipSize;
    private int shipDamage;
    private boolean sunk;
    private String shipName;

    public Ship(String shipName, int shipSize)
    {
        this.shipName = shipName;
        this.shipSize = shipSize;
        shipDamage = 0;
        sunk = false;
    }

    public boolean registerHit()
    {
        shipDamage++;

        if(shipDamage >= shipSize)
        {
            sunk = true;
            return true;
        }
        return false;
    }

    public boolean isSunk()
    {
        return sunk;
    }
    public String getShipName()
    {
        return shipName;
    }
    public int getShipDamage()
    {
        return shipDamage;
    }
    public int getShipSize()
    {
        return shipSize;
    }

}
