package ucb.estudo.escolamusica;

public abstract class InstrumentoMusical{
    protected String nome;
    protected String material;
    
    // método construtor
    public InstrumentoMusical(String nome, String material){
        this.nome = nome;
        this.material = material;
    }  
    // método abstrato que será implementado nas subclasses
    public abstract void tocar();
    
    
    // metodos que podem ser implementados nas subclasses
    public void afinar(){
        System.out.println("Afinando o(a)" + nome + "...");
    }
    
    public void mostrarInformacoes(){
        System.out.println("Instrumento: " + nome);
        System.out.println("Material: " + material);
    }
    
    //getters    
    public String getNome(){
        return nome;
    }
    
    public String getMaterial(){
        return material;
    }
}
