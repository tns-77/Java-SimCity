package main.java.model;

import java.awt.Point;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class RoadGraph {

    Grille grille ;
    private List<Point> cyclePath = new ArrayList<>();
    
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
                    Deque<Point> path = new ArrayDeque<>();
                    if (dfsCycle(i, j, -1, -1, visited,path)) 
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    private boolean dfsCycle(int x, int y, int fromX, int fromY, boolean[][] visited, Deque<Point> path) 
    {
        visited[x][y] = true;
        path.push(new Point(x, y));

        int[][] dirs = {{0,1},{1,0},{0,-1},{-1,0}};
        for (int[] dir : dirs) {
            int nx = x + dir[0], ny = y + dir[1];
            if (nx < 0 || ny < 0 || nx >= grille.getHeight() || ny >= grille.getWidth() || !isRoad(nx, ny)) continue;
            if (!visited[nx][ny]) 
            {
                if (dfsCycle(nx, ny, x, y, visited,path)) return true;
            } 
            else if (nx != fromX || ny != fromY) 
            {
                cyclePath = extractCycle(path, new Point(nx, ny));
                return true;
            }
        }
        path.pop();
        return false;
    }

    private List<Point> extractCycle(Deque<Point> path, Point start) {
        List<Point> cycle = new ArrayList<>();
        for (Point p : path) {
            cycle.add(p);
            if (p.equals(start)) break;
        }
        Collections.reverse(cycle);
        return cycle;
    }

    public boolean areBuildingsConnected(Point batA, Point batB) 
    {
        List<Point> routesA = getAdjacentRoads(batA);
        List<Point> routesB = getAdjacentRoads(batB);

        for (Point routeA : routesA) 
        {
            for (Point routeB : routesB) 
            {
                if (areConnected(routeA, routeB)) 
                {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean areConnected(Point start, Point end) 
    {
        boolean[][] visited = new boolean[grille.getHeight()][grille.getWidth()];
        return dfs(start.x, start.y, end, visited);
    }

    private boolean dfs(int x, int y, Point target, boolean[][] visited) 
    {
        if (x == target.x && y == target.y) return true;
        visited[x][y] = true;

        int[][] dirs = {{0,1}, {1,0}, {0,-1}, {-1,0}};
        for (int[] dir : dirs) 
        {
            int nx = x + dir[0];
            int ny = y + dir[1];
            if (nx < 0 || ny < 0 || nx >= grille.getHeight() || ny >= grille.getWidth()) continue;
            if (!isRoad(nx, ny) || visited[nx][ny]) continue;
            if (dfs(nx, ny, target, visited)) return true;
        }
        return false;
    }

    private List<Point> getAdjacentRoads(Point p) 
    {
        List<Point> result = new ArrayList<>();
        int[][] dirs = {{0,1}, {1,0}, {0,-1}, {-1,0}};
        for (int[] dir : dirs) {
            int nx = p.x + dir[0];
            int ny = p.y + dir[1];
            if (nx >= 0 && ny >= 0 && nx < grille.getHeight() && ny < grille.getWidth()) {
                if (isRoad(nx, ny)) {
                    result.add(new Point(nx, ny));
                }
            }
        }
        return result;
    }
    
    private boolean isRoad(int x, int y) {
        return grille.getCase(x, y).getBuildingType() == BuildingType.ROAD;
    }
    public List<Point> getCyclePath() {
        return cyclePath;
    }
    
}
