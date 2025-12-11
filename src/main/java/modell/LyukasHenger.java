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
        this(sugar, magassag, 1, falvastagsag);
        //this.falvastagsag = falvastagsag;
    }

    public double getFalvastagsag()
    {
        return falvastagsag;
    }

    @Override
    public double terfogat()
    {
        double teljesV = super.terfogat();
        double belsoV = new Henger(this.getSugar()-this.falvastagsag,this.getMagassag() ).terfogat();
        Henger.hengerDarabcsokkent();
        return teljesV - belsoV;
    }

    @Override
    public String toString()
    {
        String s = super.toString();
        return s +" Cso{" +
                "falvastagsag=" + falvastagsag +
                '}';
    }
}
