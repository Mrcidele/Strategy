package personagens;

import arma.EspadaLonga;
import arma.MachadoDeGuerra;

public class Guerreiro extends Personagem {

    public Guerreiro(String nome) {
        super(nome, 120, 50, 15, 8, 5);
        
        adicionarArmaInventario(new EspadaLonga());
        adicionarArmaInventario(new MachadoDeGuerra());
        equiparArma(inventarioArmas.get(0));
    }

    @Override
    protected int reduzirDanoRecebido(int dano) {
        int danoReduzido = (int) (dano * 0.80);
        System.out.println(this.nome + " (Pele Dura) reduz o dano para " + danoReduzido + ".");
        return danoReduzido;
    }
}