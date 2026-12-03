package Unit3Notes.src;

public class DeliveryDroneDemo
{
    public static void main(String[] args)
    {
        DeliveryDrone d1 = new DeliveryDrone("D-7", 12);
        System.out.println("d1.loadPackage(5): " + d1.loadPackage(5));
        System.out.println("d1.loadPackage(9): " + d1.loadPackage(9));
        System.out.println("d1.loadPackage(0): " + d1.loadPackage(0));
        System.out.println("d1.loadPackage(4): " + d1.loadPackage(4));
        System.out.println("d1.makeDelivery(6): " + d1.makeDelivery(6));
        System.out.println("d1.makeDelivery(3): " + d1.makeDelivery(3));
        System.out.println("d1.loadPackage(12): " + d1.loadPackage(12));
        System.out.println("d1.makeDelivery(25): " + d1.makeDelivery(25));
        System.out.println("d1.getBattery(): " + d1.getBattery());
        d1.recharge(30);
        System.out.println("d1.recharge(30), battery is now " + d1.getBattery());
        System.out.println("d1.makeDelivery(25): " + d1.makeDelivery(25));
        System.out.println("d1.getStatus(): " + d1.getStatus());

        DeliveryDrone d2 = new DeliveryDrone("D-9", 8);
        System.out.println("d2.loadPackage(3): " + d2.loadPackage(3));
        System.out.println("d2.getStatus(): " + d2.getStatus());
        System.out.println("d2.makeDelivery(4): " + d2.makeDelivery(4));
        System.out.println("d2.getDeliveries(): " + d2.getDeliveries());
        System.out.println("DeliveryDrone.getFleetDeliveries(): "+ DeliveryDrone.getFleetDeliveries());
    }
}