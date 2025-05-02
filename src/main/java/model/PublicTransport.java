package main.java.model;

import java.util.ArrayList;

import main.java.model.Building.Airport;
import main.java.model.Building.Bus;
import main.java.model.Building.Subway;
import main.java.model.Building.Transport;
import main.java.view.Metropolis;

public class PublicTransport {

    private static Metropolis metropolis;
    private static Transport transport;
    private static boolean[][] visited;

    public PublicTransport(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    private static boolean isAccessible(int x, int y, int x2, int y2, BuildingType buildingType) {
        visited = new boolean[metropolis.getGrilleManager().getGrille().getWidth()][metropolis.getGrilleManager().getGrille().getHeight()];
        return isAccessible2(x, y, x2, y2, buildingType);
    }

    private static boolean isAccessible2(int x, int y, int x2, int y2, BuildingType buildingType) {
        if (x == x2 && y == y2) {
            return true;
        }
        visited[x][y] = true;
        class Pair {
            private int x;
            private int y;

            public Pair(int x, int y) {
                this.x = x;
                this.y = y;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }
        }
        ArrayList<Pair> list = new ArrayList<>();
        list.add(new Pair(x - 1, y));
        list.add(new Pair(x, y - 1));
        list.add(new Pair(x + 1, y));
        list.add(new Pair(x, y + 1));
        for (int i = 0; i < list.size(); i++) {
            if (isRoadOrBuildingType(list.get(i).getX(), list.get(i).getY(), buildingType)) {
                if (isAccessible2(list.get(i).getX(), list.get(i).getY(), x2, y2, buildingType)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isRoadOrBuildingType(int x, int y, BuildingType buildingType) {
        return metropolis.getGrilleManager().getGrille().getWidth() > x && x >= 0 &&
                metropolis.getGrilleManager().getGrille().getHeight() > y && y >= 0 &&
                !visited[x][y] &&
                (metropolis.getGrilleManager().getGrille().getCase(x, y).getBuildingType() == BuildingType.ROAD ||
                metropolis.getGrilleManager().getGrille().getCase(x, y).getBuildingType() == buildingType);
    }
    
    public static void linkAirport(Airport a, Airport b) {
        a.addDestination(b);
        b.addDestination(a);
    }

    public static void unlinkAirport(Airport a, Airport b) {
        a.removeDestination(b);
        b.removeDestination(a);
    }

    public static void linkBus(Bus a, Bus b) {
        if (isAccessible(a.getXpos(), a.getYpos(), b.getXpos(), b.getYpos(), BuildingType.BUS)) {
            a.addDestination(b);
            b.addDestination(a);
        }
    }

    public static void unlinkBus(Bus a, Bus b) {
        a.removeDestination(b);
        b.removeDestination(a);
    }

    public static void linkSubway(Subway a, Subway b) {
        a.addDestination(b);
        b.addDestination(a);
    }

    public static void unlinkSubway(Subway a, Subway b) {
        a.removeDestination(b);
        b.removeDestination(a);
    }

    public static void setTransport(Transport transport) {
        PublicTransport.transport = transport;
    }

    public static Transport getTransport() {
        return transport;
    }
}
