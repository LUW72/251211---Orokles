package program;

import modell.Henger;

import java.util.ArrayList;
import java.util.List;

public class HengerProgram
{
    private List<Henger> hengerek;

    public static void main(String[] args)
    {
        new HengerProgram().run();
    }

    public HengerProgram() { }

    public double atlagTerfogat()
    {
        return 0.0;
    };
    public double csovekSulya()
    {
        return 0.0;
    };

    public void run()
    {

    }

    private List<Henger> lista()
    {
        return new ArrayList<>();
    }

}
