package efeitos;

import personagens.Personagem;

public interface EfeitoStatus {
    String getNome();
    int getDuracao();
    void setDuracao(int duracao);
    void aplicarEfeito(Personagem alvo);
    void processarTurno(Personagem alvo);
    boolean isFinalizado();
}