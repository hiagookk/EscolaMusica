package ucb.estudo.escolamusica;

public class Piano extends InstrumentoMusical{
    private int nTeclas;
    
    //construtor
    public Piano(String nome, String material, int nTeclas){
        super(nome, material);
        this.nTeclas = nTeclas;
    }
    
    //metodos sobrescritos
    @Override
    public void tocar(){
        System.out.println("Tocando o " + nome + " com " + nTeclas + " teclas.");
        System.out.println("Uma melodia envolvente está sendo tocada.");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Afinando as cordas do piano...");
    }
    
    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Numero de teclas: " + nTeclas);
    }
    
    // getter 
    public int getnTeclas(){
        return nTeclas;
    }
    
}
