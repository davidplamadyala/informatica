public class LampadinaIntelligente {
    private double potenza;
    private int illuminazione;
    private String colore;
    private String nome;
    private boolean accesa;

    public LampadinaIntelligente(double potenza) {
        if (potenza < 1 || potenza > 100) {
            throw new IllegalArgumentException("Potenza non valida: " + potenza + " (deve essere tra 1 e 100)");
        }
        this.potenza = potenza;
        this.colore = "bianco";
        this.illuminazione = 100;
        this.accesa = false;
        this.nome = "";
    }

    public LampadinaIntelligente(LampadinaIntelligente l) {
        if (l == null) {
            throw new IllegalArgumentException("La lampadina da copiare non puo' essere null");
        }
        this.potenza = l.potenza;
        this.colore = l.colore;
        this.illuminazione = l.illuminazione;
        this.accesa = l.accesa;
        this.nome = l.nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome non puo' essere vuoto");
        }
        this.nome = nome;
    }

    public void accendi() {
        this.accesa = true;
        this.colore = "giallo";
    }

    public void spegni() {
        this.accesa = false;
        this.colore = "bianco";
    }

    public void aumenta_luminosita() {
        if (!this.accesa) {
            throw new IllegalStateException("Non puoi regolare la luminosita' di una lampadina spenta");
        }
        this.illuminazione += 10;
        if (this.illuminazione > 100) {
            this.illuminazione = 100;
        }
    }

    public void diminuisci_luminosita() {
        if (!this.accesa) {
            throw new IllegalStateException("Non puoi regolare la luminosita' di una lampadina spenta");
        }
        this.illuminazione -= 10;
        if (this.illuminazione < 0) {
            this.illuminazione = 0;
        }
    }

    public boolean isAccesa() {
        return this.accesa;
    }

    @Override
    public String toString() {
        String risultato;
        if (this.accesa) {
            risultato = "accesa";
        } else {
            risultato = "spenta";
        }
        return "Nome: " + this.nome + ", Potenza: " + this.potenza + " watt, Stato: " + risultato
                + ", Qta: " + this.illuminazione + "%, Colore: " + this.colore;
    }
}