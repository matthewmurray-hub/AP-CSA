package Unit3Notes.src;

public class DeliveryDrone
{
    private String droneId;
    private int maxPayload;
    private int battery;
    private int load;
    private int deliveries;
    private static int fleetDeliveries = 0;

    public DeliveryDrone(String droneId, int maxPayload)
    {
        this.droneId = droneId;
        this.maxPayload = maxPayload;
        battery = 100;
        load = 0;
        deliveries = 0;
    }

    public boolean loadPackage(int weight)
    {
        if (weight > 0 && load + weight <= maxPayload)
        {
            load += weight;
            return true;
        }
        return false;
    }

    public boolean makeDelivery(int distance)
    {
        int cost = distance * (2 + load / 5);
        if (load == 0 || cost > battery)
        {
            return false;
        }
        battery -= cost;
        load = 0;
        deliveries++;
        fleetDeliveries++;
        return true;
    }

    public void recharge(int amount)
    {
        battery += amount;
        if (battery > 100)
        {
            battery = 100;
        }
    }

    public int getBattery()
    {
        return battery;
    }

    public int getDeliveries()
    {
        return deliveries;
    }

    public String getStatus()
    {
        return droneId + ": " + battery + "% battery, " + load + " kg loaded, "
            + deliveries + " deliveries";
    }

    public static int getFleetDeliveries()
    {
        return fleetDeliveries;
    }
}