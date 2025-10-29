import personagens.*;
import batalha.Batalha;
import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Personagem heroi = new Paladino("Arthur, o Paladino");

        Personagem orc1 = new Guerreiro("Orc Grunt");
        Personagem orc2 = new Guerreiro("Orc Chefe");
        
        List<Personagem> inimigos = new ArrayList<>();
        inimigos.add(orc1);
        inimigos.add(orc2);

        Batalha batalha = new Batalha(heroi, inimigos);
        batalha.iniciarBatalha();
    }
}