package modell;

public class Henger
{
    public static int hengerDarab = 0;
    private double sugar, magassag;

    public Henger(double sugar, double magassag)
    {
        this.sugar = sugar;
        this.magassag = magassag;
        hengerDarab++;
    }

    public static int getHengerDarab() { return hengerDarab; }

    public double getSugar() { return sugar; }

    public double getMagassag() { return magassag;}

    public double terfogat()
    {
        return Math.pow(sugar, 2) * Math.PI * magassag;
    }

    protected static void hengerDarabcsokkent()
    {
        Henger.hengerDarab--;
    }

    @Override
    public String toString()
    {
        return "Henger{" +
                "sugar=" + sugar +
                ", magassag=" + magassag +
                '}';
    }
}
