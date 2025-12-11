package modell;

public class TomorHenger extends Henger
{
    private double fajsuly;

    public TomorHenger(double sugar, double magassag, double fajsuly)
    {
        super(sugar, magassag);
        this.fajsuly = fajsuly;
    }

    public TomorHenger(double sugar, double magassag)
    {
        this(sugar, magassag, 1);
    }

    public double getFajsuly()
    {
        return fajsuly;
    }

    public double suly()
    {
        return super.terfogat() * fajsuly;

    }



    @Override
    public String toString()
    {
        String s = super.toString();
        return s + " TomorHenger{" +
                "fajsuly=" + fajsuly +
                '}';
    }
}
