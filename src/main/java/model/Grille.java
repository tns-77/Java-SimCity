package main.java.model;

public class Grille 
{
    private Case[][] grid ;
    private int width ; 
    private int height ;

    public Grille (int width , int height )
    {
        this.height = height ;
        this.width = width ;
        this.grid = new Case[height][width] ;

        //initialisation des cases :
        for (int i = 0 ; i < height ; i++)
        {
            for (int j = 0 ; j < width ; j++)
            {
                grid[i][j] = new Case(CaseType.EMPTY) ;
            }
        }
    }

    public int countSpecificTileType (CaseType type)
    {
        int count = 0 ;
        for (int i = 0 ; i < this.height ; i++)
        {
            for (int j = 0 ; j < this.width ; j++)
            {
                if (grid[i][j].getCaseType() == type)
                {
                    count ++ ;
                }
            }
        }
        return count ;
    }
    
    public int getWidth ()
    {
        return this.width ;
    }
    public int getHeight ()
    {
        return this.height ;
    }
    public Case getCase(int x , int y)
    {
        return grid[x][y];
    }
    public void setCase (int x , int y , CaseType type)
    {
        grid[x][y].SetType(type);
    }
    public void setElectricityCable (int x , int y)
    {
        grid[x][y].setElectricityCable(!getCase(x,y).isElectricityCable());;
    }
}
