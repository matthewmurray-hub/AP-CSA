package Unit3Notes.src;

public class RewardsCardDemo
{
    public static void main(String[] args)
    {
        RewardsCard lena = new RewardsCard("Lena");

        System.out.println("Spent $7, earned " + lena.recordPurchase(7) + " stars");

        System.out.println("Redeem worked? " + lena.redeemDrink());

        System.out.println("Spent $15, earned " + lena.recordPurchase(15) + " stars");

        System.out.println("Redeem worked? " + lena.redeemDrink());

        System.out.println("Spent $1, earned " + lena.recordPurchase(1) + " stars");

        System.out.println("Spent $25, earned " + lena.recordPurchase(25) + " stars");

        System.out.println("Redeem worked? " + lena.redeemDrink());
        System.out.println("Redeem worked? " + lena.redeemDrink());

        lena.setDoubleStars(true);
        System.out.println("Double stars ON. Spent $6, earned " + lena.recordPurchase(6) + " stars");

        lena.setDoubleStars(false);
        System.out.println("Double stars OFF. Spent $4, earned " + lena.recordPurchase(4) + " stars");

        System.out.println(lena.getSummary());
    }
}