import java.util.Objects;
import java.util.ArrayList;
public class Polisa {

    private String numerPolisy;
    private String klient;
    private double skladkaBazowa = 147.70;
    private int poziomRyzyka;
    private double wartoscPojazdu;
    private boolean czyMaAlarm;
    private boolean czyBezszkodowyKlient;
    private static int liczbaUtworzonychPolis;
    private static final double OPLATA_ADMINISTRACYJNA = 49.99;

    public Polisa(String numerPolisy, String klient, double skladkaBazowa, int poziomRyzyka, double wartoscPojazdu, boolean czyMaAlarm, boolean czyBezszkodowyKlient) {
        this.numerPolisy = numerPolisy;
        this.klient = klient;
        this.skladkaBazowa = skladkaBazowa;
        this.poziomRyzyka = poziomRyzyka;
        this.wartoscPojazdu = wartoscPojazdu;
        this.czyMaAlarm = czyMaAlarm;
        this.czyBezszkodowyKlient = czyBezszkodowyKlient;
        liczbaUtworzonychPolis++;
    }

    public String getNumerPolisy() {
        return this.numerPolisy;
    }

    public String getKlient() {
        return this.klient;
    }

    public double getSkladkaBazowa() {
        return this.skladkaBazowa;
    }

    public int getPoziomRyzyka() {
        return this.poziomRyzyka;
    }

    public boolean getczyMaAlarm () {
        return this.czyMaAlarm;
    }

    public boolean CzyBezszkodowyKlient() {
        return czyBezszkodowyKlient;
    }

    public double obliczSkladkeKoncowa(){
        double suma = skladkaBazowa + OPLATA_ADMINISTRACYJNA;
        suma += poziomRyzyka * 120;

        if (wartoscPojazdu > 50000) {
            suma += 150;
        }

        if (czyMaAlarm) {
            suma -= 100;
        }

        if (czyBezszkodowyKlient) {
            suma *= 0.90;
        }

        return suma;
    }


    public double obliczSkladkeOdnowieniowa(){
        double skladkaKoncowa = obliczSkladkeKoncowa();

        double skladkaOdnowieniowa = skladkaKoncowa;

        if (poziomRyzyka >= 4) {
            skladkaOdnowieniowa *= 1.10;
        }
        else if (poziomRyzyka == 5) {
            skladkaOdnowieniowa *= 1.20;
        }

        if (czyBezszkodowyKlient) {
            skladkaOdnowieniowa *= 0.90;
        }

        if (czyMaAlarm) {
            skladkaOdnowieniowa *= 0.93;
        }

    double maxProg = skladkaKoncowa * 1.25;
        if (skladkaOdnowieniowa > maxProg) {
            skladkaOdnowieniowa = maxProg;
        }

    return  Math.round(skladkaOdnowieniowa  * 100.0) / 100.0;

    }


    public int pobierzPodsumowanieRyzyka() {
        return poziomRyzyka;

    }

    public static int pobierzLiczbeUtworzonychPolis(){
        return liczbaUtworzonychPolis;
    }

    @Override
    public String toString(){
        return "----- POLISA -----"
                +"\nNumer Polisy: " + this.numerPolisy
                +"\nKlient: " + this.klient
                +"\nSkładka Bazowa: " + this.skladkaBazowa
                +"\nPoziom Ryzyka: " + this.poziomRyzyka
                +"\nWartosc Pojazdu" + this.wartoscPojazdu
                +"\nCzy ma alarm: " + this.czyMaAlarm
                +"\nCzy bezszkodowy klient: " + this.czyBezszkodowyKlient;
    }

    @Override
    public boolean equals(Object o) {
        Polisa that = (Polisa) o;
        return this.numerPolisy == that.numerPolisy;
    }

    @Override
    public int hashCode(){
        return Objects.hash(numerPolisy);

    }


}
