package semestr1.practice12;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class RouteDispatcher {
    private ArrayList<String> cities;
    private int[][] distances;
    private HashSet<String> closedCities;
    private ArrayList<TripOrder> orders = new ArrayList<>();
    private int removedCount = 0;

    public RouteDispatcher(ArrayList<String> cities, int[][] distances, HashSet<String> closedCities) {
        this.cities = new ArrayList<>(cities);
        this.closedCities = new HashSet<>(closedCities);
        this.distances = new int[distances.length][];
        for (int i = 0; i < distances.length; i++) {
            this.distances[i] = distances[i].clone();
        }
    }

    public void addOrder(TripOrder order) {
        orders.add(order);
    }

    public HashSet<String> getClosedCitiesCopy() {
        return new HashSet<>(closedCities);
    }

    public int getDistance(String from, String to) {
        int i = cities.indexOf(from);
        int j = cities.indexOf(to);
        if (i == -1 || j == -1) {
            return 0;
        }
        return distances[i][j];
    }

    public HashSet<String> getDirectNeighbors(String city) {
        HashSet<String> result = new HashSet<>();
        int idx = cities.indexOf(city);
        if (idx == -1) {
            return result;
        }
        for (int j = 0; j < distances[idx].length; j++) {
            if (distances[idx][j] > 0) {
                result.add(cities.get(j));
            }
        }

        return result;
    }

    public HashSet<String> getCommonNeighbors(String cityA, String cityB) {
        HashSet<String> result = new HashSet<>(getDirectNeighbors(cityA));
        result.retainAll(getDirectNeighbors(cityB));
        return result;
    }

    public HashSet<String> getExclusiveNeighbors(String cityA, String cityB) {
        HashSet<String> result = new HashSet<>(getDirectNeighbors(cityA));
        result.removeAll(getDirectNeighbors(cityB));
        return result;
    }
    public int filterInvalidOrders() {
        HashSet<String> seenIds = new HashSet<>();
        int removed = 0;
        Iterator<TripOrder> it = orders.iterator();
        while (it.hasNext()) {
            TripOrder o = it.next();
            String route = o.getOrderId() + " (" + o.getFromCity() + " -> " + o.getToCity() + ")";
            if (!seenIds.add(o.getOrderId())) {
                System.out.println("  ❌ [ДУБЛІКАТ]       " + route + " — видалено!");
                it.remove();
                removed++;
            } else if (closedCities.contains(o.getFromCity()) || closedCities.contains(o.getToCity())) {
                System.out.println("  ❌ [МІСТО ЗАКРИТЕ]  " + route + " — видалено!");
                it.remove();
                removed++;
            } else if (getDistance(o.getFromCity(), o.getToCity()) <= 0) {
                System.out.println("  ❌ [НЕМАЄ ДОРОГИ]   " + route + " — видалено!");
                it.remove();
                removed++;
            }
        }
        removedCount = removed;

        return removed;
    }

    public void printReport() {
        System.out.println("--- 3. Схвалені рейси (залишилось " + orders.size() + ") ---");
        int totalDistance = 0;
        double totalCost = 0;
        for (TripOrder o : orders) {
            int d = getDistance(o.getFromCity(), o.getToCity());
            Transport t = o.getTransport();
            double time = t.calculateTimeHours(d);
            double cost = t.calculateCostUah(d);
            totalDistance += d;
            totalCost += cost;
            System.out.println("  ✅ " + o.getOrderId() + " | " + o.getFromCity() + " -> " + o.getToCity()
                    + " | " + d + " км | " + t.getName()
                    + " | Час: " + round(time) + " год | Вартість: " + round(cost) + " грн");
        }
        System.out.println();
        System.out.println("--- Підсумок --- ");
        System.out.println("Видалено заявок: " + removedCount + " | Схвалено: " + orders.size());
        System.out.println("Загальна відстань: " + totalDistance + " км | Загальна вартість перевезень: " + round(totalCost) + " грн");
    }

    private double round(double value) {
        return Math.round(value * 100) / 100.0;
    }
}
