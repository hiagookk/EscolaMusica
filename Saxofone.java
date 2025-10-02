package ucb.estudo.escolamusica;

public class Saxofone extends InstrumentoMusical {
    private int nChaves;
    
    //construtor
    public Saxofone(String nome, String material, int nChaves){
        super(nome, material);
        this.nChaves = nChaves; 
    }

    //metodos sobrescritos
    @Override
    public void tocar(){
        System.out.println("Tocando o " + nome + " com " + nChaves + " chaves.");
        System.out.println("Notas suaves e melódicas estão sendo tocadas.");
    }
    
    @Override
    public void afinar(){
        super.afinar();
        System.out.println("Afinando a palheta e calibrando as "+ nChaves +"  chaves do saxofone...");
    }
    
    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Numero de chaves: " + nChaves);
    }
    
    // getter 
    public int getnChaves(){
        return nChaves;
    }
}
