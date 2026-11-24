public class SistemaDomotico {
    private LampadinaIntelligente[] lampadine;
    private int numLampadine;

    public SistemaDomotico() {
        this.lampadine = new LampadinaIntelligente[100];
        this.numLampadine = 0;
    }

    public void accendiTutte() {
        for (int i = 0; i < numLampadine; i++) {
            lampadine[i].accendi();
        }
    }

    public void spegniTutte() {
        for (int i = 0; i < numLampadine; i++) {
            lampadine[i].spegni();
        }
    }
}