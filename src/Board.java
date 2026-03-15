import javax.swing.*;
import java.util.Random;

public class Board
{
    private Tile[][] board;        // 10x10 board
    private Ship[] ships;         // all ships in the game
    private final int BOARD_SIZE = 10;
    private Random rand = new Random();

    public Board()
    {
            board = new Tile[BOARD_SIZE][BOARD_SIZE];

            for(int row = 0; row < BOARD_SIZE; row++)
            {
                for(int col = 0; col < BOARD_SIZE; col++)
                {
                    board[row][col] = new Tile(row, col);
                }
            }

            createShips();
            placeShips();
            //printBoard(); (test for checking if the ships were placed)
    }

    public void createShips()
    {
        ships = new Ship[5];

        ships[0] = new Ship("Carrier", 5);
        ships[1] = new Ship("Battleship", 4);
        ships[2] = new Ship("Cruiser", 3);
        ships[3] = new Ship("Submarine", 3);
        ships[4] = new Ship("Destroyer", 2);
    }

    private void placeShips()
    {
        for(Ship ship : ships)
        {
            boolean placed = false;

            while(!placed)
            {
                int row = rand.nextInt(BOARD_SIZE);
                int col = rand.nextInt(BOARD_SIZE);

                boolean horizontal = rand.nextBoolean();

                if(canPlaceShip(row, col, ship.getShipSize(), horizontal))
                {
                    placeShip(row, col, ship, horizontal);
                    placed = true;
//                    System.out.println("Placing " + ship.getShipName()); (test for checking if the ships were placed)
                }
            }
        }
    }

    private boolean canPlaceShip(int row, int col, int size, boolean horizontal)
    {
        if(horizontal)
        {
            if(col + size > BOARD_SIZE)
                return false;

            for(int i = 0; i < size; i++)
            {
                if(board[row][col+i].hasShip())
                    return false;
            }
        }
        else
        {
            if(row + size > BOARD_SIZE)
                return false;

            for(int i = 0; i < size; i++)
            {
                if(board[row+i][col].hasShip())
                    return false;
            }
        }

        return true;
    }

    private void placeShip(int row, int col, Ship ship, boolean horizontal)
    {
        int size = ship.getShipSize();

        for(int i = 0; i < size; i++)
        {
            Tile tile;

            if(horizontal)
                tile = board[row][col+i];
            else
                tile = board[row+i][col];

            tile.placeShip(ship);
        }
    }

    public Boolean attack(int row, int col)
    {
        Tile tile = board[row][col];

        if(tile.isGuessed())
        {
            return null;
        }

        return tile.guess();
    }

//    public void printBoard()
//    {
//        for(int row = 0; row < BOARD_SIZE; row++)
//        {
//            for(int col = 0; col < BOARD_SIZE; col++)
//            {
//                if(board[row][col].hasShip())
//                    System.out.print("S ");
//                else
//                    System.out.print(". ");
//            }
//            System.out.println();
//        }
//    } help with seeing the board during testing

}
