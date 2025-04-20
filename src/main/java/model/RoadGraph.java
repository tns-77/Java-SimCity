package main.java.model;

public class RoadGraph {

    Grille grille ;
    public RoadGraph(Grille grille)
    {
        this.grille = grille ;
    }

    public boolean hasCycle() 
    {
        boolean[][] visited = new boolean[grille.getHeight()][grille.getWidth()];
    
        for (int i = 0 ; i < grille.getHeight() ; i++) 
        {
            for (int j = 0 ; j < grille.getWidth() ; j++) 
            {
                if (!visited[i][j] && isRoad(i, j)) 
                {
                    if (dfsCycle(i, j, -1, -1, visited)) 
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    private boolean dfsCycle(int x, int y, int fromX, int fromY, boolean[][] visited) 
    {
        visited[x][y] = true;
        int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};
        for (int[] dir : dirs) 
        {
            int nx = x + dir[0], ny = y + dir[1];
            if (nx < 0 || ny < 0 || nx >= grille.getHeight() || ny >= grille.getWidth() || !isRoad(nx, ny)) continue;
            if (!visited[nx][ny]) 
            {
                if (dfsCycle(nx, ny, x, y, visited)) return true;
            } 
            else if (nx != fromX || ny != fromY) 
            {
                return true;
            }
        }
        return false;
    }
    
    private boolean isRoad(int x, int y) {
        return grille.getCase(x, y).getBuildingType() == BuildingType.ROAD;
    }
    
}
