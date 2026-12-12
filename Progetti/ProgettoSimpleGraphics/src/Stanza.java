import graphics.*;

public class Stanza {
    private static final int diametro = 20;

    private String nome;
    private LampadinaIntelligente lampadina;
    private Ellipse ellisse;

    public Stanza(String nome, int centroX, int centroY) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome della stanza non puo' essere vuoto");
        }
        this.nome = nome;
        this.lampadina = new LampadinaIntelligente(60);
        this.lampadina.setNome(nome);
        this.ellisse = new Ellipse(centroX - diametro / 2, centroY - diametro / 2, diametro, diametro);
        aggiorna();
    }

    public String getNome() {
        return nome;
    }

    public void inverti() {
        if (lampadina.isAccesa()) {
            lampadina.spegni();
        } else {
            lampadina.accendi();
        }
        aggiorna();
    }

    public void accendi() {
        lampadina.accendi();
        aggiorna();
    }

    public void spegni() {
        lampadina.spegni();
        aggiorna();
    }

    private void aggiorna() {
        if (lampadina.isAccesa()) {
            ellisse.setColor(new Color(255, 255, 0));
        } else {
            ellisse.setColor(new Color(120, 120, 120));
        }
        ellisse.fill();
    }

    @Override
    public String toString() {
        return lampadina.toString();
    }
}