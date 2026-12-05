public class LampadinaIntelligente {
    private double potenza;
    private int illuminazione;
    private String colore;
    private String nome;
    private boolean accesa;

    public LampadinaIntelligente(double potenza){
        this.potenza=potenza;
        if(this.potenza<1 || this.potenza>100){
            this.potenza=10;
        }
        this.colore="bianco";
        this.illuminazione=100;
        this.accesa=false;
        this.nome="";
    }
    public LampadinaIntelligente(LampadinaIntelligente l){
        this.potenza=l.potenza;
        this.colore=l.colore;
        this.illuminazione=l.illuminazione;
        this.accesa=l.accesa;
        this.nome=l.nome;
    }
    public String getNome(){
        return nome;
    }
    public void getNome(String nome){
        this.nome=nome;
    }
    public void accendi() {
        this.accesa = true;
        this.colore = "giallo";
    }

    public void spegni() {
        this.accesa = false;
        this.colore = "bianco";
    }
    public void aumenta_luminosita(){
        this.illuminazione+=10;
        if(this.illuminazione>100){
            this.illuminazione=100;
        }
    }
    public void diminuisci_luminosita(){
        this.illuminazione-=10;
        if(this.illuminazione<0){
            this.illuminazione=0;
        }
    }
    public boolean isAccesa() {
        return this.accesa;
    }
    @Override
    public String toString(){
        String risultato;
        if(this.accesa==true){
            risultato = "accesa";
        }else{
            risultato="spenta";
        }
        return "Nome: " + this.nome + ", Potenza: " +this.potenza + " watt, Stato: " + risultato + ", Qta: " + this.illuminazione + "%, Colore: " + this.colore;
    }
}