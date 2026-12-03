package Unit3Notes.src;

public class RewardsCard
{
    private String name;
    private int stars;
    private int freeDrinks;
    private boolean doubleStars;

    public RewardsCard(String name)
    {
        this.name = name;
        stars = 0;
        freeDrinks = 0;
        doubleStars = false;
    }

    public int recordPurchase(int dollars)
    {
        int earned = dollars / 2;
        if (doubleStars)
        {
            earned *= 2;
        }
        stars += earned;
        return earned;
    }

    public int getStars()
    {
        return stars;
    }

    public boolean redeemDrink()
    {
        if (stars >= 10)
        {
            stars -= 10;
            freeDrinks++;
            return true;
        }
        return false;
    }

    public void setDoubleStars(boolean on)
    {
        doubleStars = on;
    }

    public int getFreeDrinks()
    {
        return freeDrinks;
    }

    public String getSummary()
    {
        return name + ": " + stars + " stars, " + freeDrinks + " free drinks";
    }
}