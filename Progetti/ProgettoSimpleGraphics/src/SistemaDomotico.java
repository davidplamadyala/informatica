public class SistemaDomotico {
    private Stanza[] stanze;
    private int numStanze;

    public SistemaDomotico() {
        this.stanze = new Stanza[100];
        this.numStanze = 0;
    }

    public void aggiungiStanza(Stanza s) {
        if (numStanze < stanze.length) {
            stanze[numStanze] = s;
            numStanze++;
        }
    }

    public int getNumStanze() {
        return numStanze;
    }

    public boolean inverti(int numero) {
        if (numero < 1 || numero > numStanze) {
            return false;
        }
        stanze[numero - 1].inverti();
        return true;
    }

    public void accendiTutte() {
        for (int i = 0; i < numStanze; i++) {
            stanze[i].accendi();
        }
    }

    public void spegniTutte() {
        for (int i = 0; i < numStanze; i++) {
            stanze[i].spegni();
        }
    }

    public void stampaMenu() {
        System.out.println("\nIn quale stanza vuoi accendere/spegnere la luce?\n");
        for (int i = 0; i < numStanze; i++) {
            System.out.println((i + 1) + " - " + stanze[i].getNome());
        }
        System.out.println("\nALTRE FUNZIONI\n");
        System.out.println((numStanze + 1) + " - Stato della casa");
        System.out.println((numStanze + 2) + " - Accendi tutte");
        System.out.println((numStanze + 3) + " - Spegni tutte");
        System.out.println("0 - Esci");
    }

    @Override
    public String toString() {
        StringBuilder risultato = new StringBuilder("Sistema domotico (" + numStanze + " stanze)");
        for (int i = 0; i < numStanze; i++) {
            risultato.append("\n").append(i + 1).append(" - ").append(stanze[i]);
        }
        return risultato.toString();
    }
}