package program;

import modell.Henger;
import modell.LyukasHenger;
import modell.TomorHenger;

import java.util.ArrayList;
import java.util.List;

public class HengerProgram
{
    private List<Henger> hengerek;

    public HengerProgram()
    {
        hengerek = new ArrayList<>();
    }

    public static void main(String[] args) { new HengerProgram().run();}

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
        Henger h1 = new Henger(2, 5);
        Henger h2 = new Henger(3, 10);
        Henger th1 = new TomorHenger(2, 6, .2);
        Henger th2 = new TomorHenger(5, 2 );
        Henger lyh1 = new LyukasHenger(2, 5, 2, 0.2);
        Henger lyh2 = new LyukasHenger(7, 15, 12);

        hengerek.add(h1);
        hengerek.add(h2);
        hengerek.add(th1);
        hengerek.add(lyh1);

        int db = Henger.getHengerDarab();
        System.out.println("Hengerek: ");
        for (Henger henger : hengerek)
        {
            System.out.println("- " + henger);
        }

        System.out.printf("\n\tA hengerek átlagos térfogata: %10.2f%n", atlagTerfogat());

        System.out.printf("\tA csövek/lyukas hengerek súlya: %8.2f%n", csovekSulya());

    }

    private List<Henger> lista()
    {
        return List.copyOf(hengerek);
    }

}
