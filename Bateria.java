package ucb.estudo.escolamusica;

public class Bateria extends InstrumentoMusical{
    private int nTambores;
    private int nPratos;
    
    //construtor
    public Bateria(String nome, String material, int nTambores, int nPratos){
        super(nome, material);
        this.nTambores = nTambores; 
        this.nPratos = nPratos; 
    }
    
    //metodos sobrescritos
    @Override
    public void tocar(){
        System.out.println("Tocando a " + nome + " com " + nTambores + " tambores e "+ nPratos + " pratos.");
        System.out.println("uma frenética batida esta sendo tocada.");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Ajustando a tensao da pele da bateria...");
    }
    
    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Numero de tambores: " + nTambores);
        System.out.println("Numero de pratos: " + nPratos);
    }
    
    // getters
    public int getnTambores(){
        return nTambores;
    }
    public int getnPratos(){
        return nPratos;
    }
    
    
}
