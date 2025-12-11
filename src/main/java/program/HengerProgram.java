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
        double terfogatSzum = 0;
        for (Henger henger : hengerek)
        {
            terfogatSzum += henger.terfogat();
        }
        return terfogatSzum / Henger.getHengerDarab();
    };
    public double csovekSulya()
    {
        double lyukasHengerekSulya = 0;
        for (Henger henger : hengerek)
        {
            if (henger instanceof LyukasHenger)
            {
                lyukasHengerekSulya += ((LyukasHenger) henger).suly();
            }
        }

        return lyukasHengerekSulya;
    };

    public void run()
    {
        hengerek.add(new Henger(1, 1));
        hengerek.add(new Henger(1, 1));
        hengerek.add(new TomorHenger(1, 1 ));
        hengerek.add(new TomorHenger(1, 1, .5));
        hengerek.add(new LyukasHenger(1, 1, 1,.5));
        hengerek.add(new LyukasHenger(1, 1, .5, 0.3));

        //System.out.println("V: " + hengerek.get(3).terfogat());

        int db = Henger.getHengerDarab();

        System.out.println("Hengerek: ");
        for (Henger henger : hengerek)
        {
            System.out.println("- " + henger);
        }

        System.out.printf("\n\tA hengerek átlagos térfogata: %10.2f%n", atlagTerfogat());

        System.out.printf("\tA csövek/lyukas hengerek súlya: %8.2f%n", csovekSulya());

        System.out.println("\nÖssz db: " + db);

    }

    private List<Henger> lista()
    {
        return List.copyOf(hengerek);
    }

}
