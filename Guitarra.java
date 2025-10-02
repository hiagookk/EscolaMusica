package ucb.estudo.escolamusica;
public class Guitarra extends InstrumentoMusical{
    private int nCordas;
    
    //construtor
    public Guitarra (String nome, String material, int nCordas){
        super(nome, material);
        this.nCordas = nCordas;
    }
    
    //metodos sobrescritos
    @Override
    public void tocar(){
        System.out.println("Tocando a " + nome + " com " + nCordas + " cordas");
        System.out.println("Tocando um solo pesado.");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Afinando as "+ nCordas +" cordas da guitarra...");
    }
    
    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Numero de cordas: " + nCordas);
    }
    
    // getter 
    public int getnCordas(){
        return nCordas;
    }
    
}
