package efeitos;

import personagens.Personagem;

public class Sangramento extends EfeitoStatusBase {
    private final int danoPorTurno;

    public Sangramento() {
        this(3, 5);
    }

    public Sangramento(int duracao, int danoPorTurno) {
        super("Sangramento", duracao);
        this.danoPorTurno = danoPorTurno;
    }

    @Override
    public void processarTurno(Personagem alvo) {
        if (!isFinalizado()) {
            System.out.println(alvo.getNome() + " sofre " + danoPorTurno + " de dano de sangramento.");
            alvo.receberDano(danoPorTurno, false);
        }
        super.processarTurno(alvo);
    }
}