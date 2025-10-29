package personagens;

import arma.ArcoElfico;
import arma.AdagaSombria;

public class Arqueiro extends Personagem {

    public Arqueiro(String nome) {
        super(nome, 90, 80, 8, 15, 7);
        
        adicionarArmaInventario(new ArcoElfico());
        adicionarArmaInventario(new AdagaSombria());
        equiparArma(inventarioArmas.get(0));
    }

    @Override
    protected boolean tentarEsquivar() {
        return rng.nextInt(100) < 25;
    }
}