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
        this.illuminazione = 0;
        this.accesa = false;
        this.nome = "";
    }

    public void accendi() {
        this.accesa = true;
        this.colore = "giallo";
        this.illuminazione = 100;
    }

    public void spegni() {
        this.accesa = false;
        this.colore = "bianco";
        this.illuminazione = 0;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome non puo' essere vuoto");
        }
        this.nome = nome;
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