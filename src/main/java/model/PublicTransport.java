package main.java.model;

import java.util.ArrayList;
import java.util.List;

import main.java.model.Building.Airport;
import main.java.model.Building.BusStation;
import main.java.model.Building.Subway;
import main.java.model.Building.Transport;
import main.java.view.Metropolis;
import main.java.model.Vehicle;
import java.awt.Point;

public class PublicTransport {

    private static Metropolis metropolis;
    private static Transport transport;
    private static boolean[][] visited;
    private static ArrayList<Point> path = new ArrayList<>();

    public PublicTransport(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    private static boolean isAccessible(int x, int y, int x2, int y2, BuildingType buildingType) {
        visited = new boolean[metropolis.getGrilleManager().getGrille().getWidth()][metropolis.getGrilleManager().getGrille().getHeight()];
        path.clear();
        return isAccessible2(x, y, x2, y2, buildingType, true);
    }

    private static boolean isAccessible2(int x, int y, int x2, int y2, BuildingType buildingType, boolean start) {
        if (x == x2 && y == y2) {
            return true;
        }
        if (!start && metropolis.getGrilleManager().getGrille().getCase(x, y).getBuildingType() == buildingType) {
            return false;
        }
        visited[x][y] = true;
        Point p = new Point(x, y);
        path.add(p);

        ArrayList<Point> list = new ArrayList<>();
        list.add(new Point(x - 1, y));
        list.add(new Point(x, y - 1));
        list.add(new Point(x + 1, y));
        list.add(new Point(x, y + 1));
        for (int i = 0; i < list.size(); i++) {
            if (isRoadOrBuildingType(list.get(i).x, list.get(i).y, buildingType)) {
                if (isAccessible2(list.get(i).x, list.get(i).y, x2, y2, buildingType, false)) {
                    return true;
                }
            }
        }
        path.remove(p);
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

    public static void linkBus(BusStation a, BusStation b) {
        if (!a.getDestinations().contains(b) && isAccessible(a.getXpos(), a.getYpos(), b.getXpos(), b.getYpos(), BuildingType.BUSSTATION)) {
            ArrayList<Point> path3 = new ArrayList<>();
            for (Point point : path) {
                path3.add(point);
            }
            a.addDestination(b);
            b.addDestination(a);
            
            for (Vehicle v : metropolis.getGrilleManager().getVehiculeList()) {
                if (v instanceof Bus) {
                    Bus bus = (Bus) v;
                    if (bus.getDestinations().contains(a) || bus.getDestinations().contains(b)) {
                        if (bus.getDestinations().contains(b)) {
                            BusStation tmp = a;
                            a = b;
                            b = tmp;
                        }
                        if (isAccessible(bus.getPath().get((bus.getPath().size() / 2) - 1).x, bus.getPath().get((bus.getPath().size() / 2) - 1).y, b.getXpos(), b.getYpos(), BuildingType.BUSSTATION)) {
                            ArrayList<Point> path2 = new ArrayList<>();
                            path.remove(0);
                            for (Point point : path) {
                                path2.add(point);
                            }
                            for (int i = path.size() - 1; i >= 0; i--) {
                                path2.add(path.get(i));
                            }
                            addPathToBus(path2, a, b, bus);
                            return;
                        }
                    }
                }
            }
            ArrayList<Point> path2 = new ArrayList<>();
            path3.remove(0);
            for (Point point : path3) {
                path2.add(point);
            }
            for (int i = path3.size() - 1; i >= 0; i--) {
                path2.add(path3.get(i));
            }
            addBus(path2, a, b);
        }
    }

    private static void addPathToBus(List<Point> path, BusStation a, BusStation b, Bus bus) {
        if (bus.getDestinations().contains(a)) {
            bus.addDestinations(b);
            int center = bus.getPath().size() / 2;
            for (int i = path.size() - 1; i >= 0; i--) {
                bus.getPath().add(center, path.get(i));
            }

            return;
        }
        else if (bus.getDestinations().contains(b)) {
            bus.addDestinations(a);
            int center = bus.getPath().size() / 2;
            for (int i = 0; i < path.size(); i++) {
                bus.getPath().add(center, path.get(((path.size() / 2) + i) % path.size()));
            }

            return;
        }
        addBus(path, a, b);
    }

    private static void addBus(List<Point> path, BusStation a, BusStation b) {
        Bus bus = new Bus(path);
        bus.addDestinations(a);
        bus.addDestinations(b);
        metropolis.getGrilleManager().addVehiculeToList(bus);
    }

    public static void unlinkBus(BusStation a, BusStation b) {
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
