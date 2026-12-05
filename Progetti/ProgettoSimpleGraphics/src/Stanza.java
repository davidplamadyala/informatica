import graphics.*;
public class Stanza {
    private String nome;
    private LampadinaIntelligente lampadina;
    private Ellipse ellisse;

    public Stanza(String nome, int x, int y) {
        this.nome = nome;
        this.lampadina = new LampadinaIntelligente(60);
        this.lampadina.getNome(nome);
        this.ellisse = new Ellipse(x, y, 30, 30);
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