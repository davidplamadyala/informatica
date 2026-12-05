import graphics.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Picture piantina = new Picture("piantina.png");
        piantina.draw();

        SistemaDomotico casa = new SistemaDomotico();
        casa.aggiungiStanza(new Stanza("Soggiorno", 400, 750));
        casa.aggiungiStanza(new Stanza("Ingresso", 718, 700));
        casa.aggiungiStanza(new Stanza("Cucina", 520, 300));
        casa.aggiungiStanza(new Stanza("Camera ospiti", 190, 340));
        casa.aggiungiStanza(new Stanza("Bagno ospiti", 170, 420));
        casa.aggiungiStanza(new Stanza("Bagno principale", 790, 280));
        casa.aggiungiStanza(new Stanza("Camera matrimoniale", 1217, 360));
        casa.aggiungiStanza(new Stanza("Bagno", 1280, 560));
        casa.aggiungiStanza(new Stanza("Studio", 957, 850));
        casa.aggiungiStanza(new Stanza("Camera da letto", 1150, 830));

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