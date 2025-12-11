package modell;

public class LyukasHenger extends TomorHenger
{
    private double falvastagsag;


    public LyukasHenger(double sugar, double magassag, double fajsuly, double falvastagsag)
    {
        super(sugar, magassag, fajsuly);
        this.falvastagsag = falvastagsag;
    }

    public LyukasHenger(double sugar, double magassag, double falvastagsag)
    {
        super(sugar, magassag);
        this.falvastagsag = falvastagsag;
    }

    public double getFalvastagsag()
    {
        return falvastagsag;
    }

    @Override
    public double terfogat()
    {
        return 0.0;
    }

    @Override
    public String toString() {
        return "Cso{" +
                "falvastagsag=" + falvastagsag +
                '}';
    }
}
