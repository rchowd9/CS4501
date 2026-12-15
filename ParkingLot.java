import java.util.*;​

​

public class ParkingLotSystem {​

  public static HashMap<String, Vehicle> vehicles = new HashMap<>();​

  public static int capacity = 200;​

​

  public static void enter(String plate, String model, long timeIn) {​

    if (vehicles.size() >= capacity) throw new RuntimeException("FULL");​

    vehicles.put(plate, new Vehicle(plate, model, timeIn));​

  }​

​

  public static double exit(String plate, long timeOut) {​

    Vehicle v = vehicles.get(plate);​

    long minutes = (timeOut - v.timeIn) / 60;​

    double fee = minutes * 0.05;​

    System.out.println("EXIT " + plate + " fee=" + fee);​

    vehicles.remove(plate);​

    return fee;​

  }​

​

  public static List<String> reportSortedPlates() {​

    ArrayList<String> plates = new ArrayList<>(vehicles.keySet());​

    Collections.sort(plates);​

    return plates;​

  }​

​

  public static class Vehicle {​

    public String plate;​

    public String model;​

    public long timeIn;​

    public Vehicle(String p, String m, long t) { plate=p; model=m; timeIn=t; }​

  }​
