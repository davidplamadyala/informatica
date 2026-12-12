import graphics.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Picture piantina = new Picture("piantina.png");
        piantina.draw();

        SistemaDomotico casa = new SistemaDomotico();
        casa.aggiungiStanza(new Stanza("Soggiorno", 328, 470));
        casa.aggiungiStanza(new Stanza("Ingresso", 507, 442));
        casa.aggiungiStanza(new Stanza("Cucina", 359, 128));
        casa.aggiungiStanza(new Stanza("Camera ospiti", 90, 151));
        casa.aggiungiStanza(new Stanza("Bagno ospiti", 85, 237));
        casa.aggiungiStanza(new Stanza("Bagno principale", 518, 61));
        casa.aggiungiStanza(new Stanza("Camera matrimoniale", 953, 106));
        casa.aggiungiStanza(new Stanza("Bagno", 919, 351));
        casa.aggiungiStanza(new Stanza("Studio", 716, 573));
        casa.aggiungiStanza(new Stanza("Camera da letto", 858, 526));

        int stato = casa.getNumStanze() + 1;
        int accendi = casa.getNumStanze() + 2;
        int spegni = casa.getNumStanze() + 3;
        int scelta = -1;
        while (scelta != 0) {
            casa.stampaMenu();
            scelta = in.nextInt();
            if (scelta == stato) {
                System.out.println(casa);
            } else if (scelta == accendi) {
                casa.accendiTutte();
            } else if (scelta == spegni) {
                casa.spegniTutte();
            } else if (scelta != 0 && !casa.inverti(scelta)) {
                System.out.println("Scelta non valida");
            }
        }
        in.close();
        System.exit(0);
    }
}