package ucb.estudo.escolamusica;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class EscolaMusica {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        // criando os instrumentos
        Guitarra guitarra = new Guitarra("Guitarra Fender", "Madeira", 6);
        Bateria bateria = new Bateria("Bateria Pearl", "Metal e Plástico", 5, 3);
        Piano piano = new Piano("Piano Yamaha", "Madeira", 88);
        Saxofone sax = new Saxofone("Saxofone Selmer", "Latão", 20);

        // montando a banda 
        InstrumentoMusical[] banda = {guitarra, bateria, piano, sax};

        // afinando os instrumentos
        System.out.println("Afinando os instrumentos...\n");
        for (InstrumentoMusical inst : banda) {
            inst.afinar();
            System.out.println();
        }

        // mostrar informações
        System.out.println("Informações da banda:\n");
        for (InstrumentoMusical inst : banda) {
            inst.mostrarInformacoes();
            System.out.println();
        }

        // instrumentos tocando juntos
        System.out.println("A banda começa a tocar!\n");
        for (InstrumentoMusical inst : banda) {
            inst.tocar();
            System.out.println();
        }
    }
}
