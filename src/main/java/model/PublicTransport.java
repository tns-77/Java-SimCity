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

    public PublicTransport(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    private static boolean isAccessible(int x, int y, int x2, int y2, BuildingType buildingType, int side, int step) {
        if (step > metropolis.getGrilleManager().getGrille().getWidth() * metropolis.getGrilleManager().getGrille().getHeight()) {
            return false;
        }
        if (x == x2 && y == y2) {
            return true;
        }
        class Pair {
            private int x;
            private int y;
            private int side;

            public Pair(int x, int y, int side) {
                this.x = x;
                this.y = y;
                this.side = side;
            }

            public int getX() {
                return x;
            }

            public int getY() {
                return y;
            }

            public int getSide() {
                return side;
            }
        }
        ArrayList<Pair> list = new ArrayList<>();
        if (side != 1) {
            list.add(new Pair(x - 1, y, 3));
        }
        if (side != 2) {
            list.add(new Pair(x, y - 1, 4));
        }
        if (side != 3) {
            list.add(new Pair(x + 1, y, 1));
        }
        if (side != 4) {
            list.add(new Pair(x, y + 1, 2));
        }
        
        for (int i = 0; i < list.size(); i++) {
            if (isRoadOrBuildingType(list.get(i).getX(), list.get(i).getY(), buildingType)) {
                return isAccessible(list.get(i).getX(), list.get(i).getY(), x2, y2, buildingType, list.get(i).getSide(), step++);
            }
        }
        return false;
    }

    private static boolean isRoadOrBuildingType(int x, int y, BuildingType buildingType) {
        return metropolis.getGrilleManager().getGrille().getWidth() > x && x >= 0 &&
                metropolis.getGrilleManager().getGrille().getHeight() > y && y >= 0 &&
                // ROAD ?
                metropolis.getGrilleManager().getGrille().getCase(x, y).getBuildingType() == buildingType;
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
        if (isAccessible(a.getXpos(), a.getYpos(), b.getXpos(), b.getYpos(), BuildingType.BUS, 0, 0)) {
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
