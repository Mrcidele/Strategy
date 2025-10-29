package personagens;

import arma.CajadoArcano;
import arma.AdagaSombria;

public class Mago extends Personagem {

    public Mago(String nome) {
        super(nome, 70, 150, 5, 7, 18);
        
        adicionarArmaInventario(new CajadoArcano());
        adicionarArmaInventario(new AdagaSombria());
        equiparArma(inventarioArmas.get(0));
    }

    @Override
    protected void regenerarManaPassivo() {
        this.mana += 10;
        if (this.mana > this.manaMax) {
            this.mana = this.manaMax;
        }
        System.out.println(this.nome + " (Regeneração) recupera 10 de mana.");
    }
}