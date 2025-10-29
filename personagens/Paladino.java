package personagens;

import arma.EspadaLonga;
import arma.CajadoArcano;

public class Paladino extends Personagem {

    public Paladino(String nome) {
        super(nome, 100, 70, 12, 8, 12);
        
        adicionarArmaInventario(new EspadaLonga());
        adicionarArmaInventario(new CajadoArcano());
        
        if (!inventarioArmas.isEmpty()) {
            equiparArma(inventarioArmas.get(0));
        }
    }

    @Override
    protected void regenerarVidaPassivo() {
        int cura = (int) (this.hpMax * 0.05);
        this.hp += cura;
        if (this.hp > this.hpMax) {
            this.hp = this.hpMax;
        }
        System.out.println(this.nome + " (Aura de Cura) recupera " + cura + " de HP.");
    }
    
    @Override
    protected int reduzirDanoRecebido(int dano) {
        int danoReduzido = (int) (dano * 0.90);
        System.out.println(this.nome + " (Armadura da Fé) reduz o dano para " + danoReduzido + ".");
        return danoReduzido;
    }
}