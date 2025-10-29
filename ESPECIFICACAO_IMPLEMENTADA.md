# Sistema de Combate RPG - Especificação Implementada

## ✅ Status da Implementação: COMPLETO

Este documento detalha como cada requisito da especificação foi implementado no sistema.

---

## 1. Padrão Strategy

### ✅ Interface IArma (Strategy)
**Arquivo:** `arma/IArma.java`

A interface define o contrato para todas as armas:
```java
public interface IArma {
    String getNome();
    int getDanoBase();
    int getCustoMana();
    boolean podeEquipar(Personagem personagem);
    AtaqueResultado atacar(Personagem atacante, Personagem alvo);
}
```

Cada arma implementa sua própria lógica de ataque, permitindo que o comportamento seja alterado dinamicamente.

---

## 2. Armas com Efeitos Especiais

### ✅ Espada Longa
**Arquivo:** `arma/EspadaLonga.java`
- **Dano Base:** 15 ✓
- **Efeito:** "Corte Profundo" - 30% de chance de causar sangramento ✓
- **Custo Mana:** 0 ✓
- **Requisito:** Força ≥ 10 ✓

### ✅ Arco Élfico
**Arquivo:** `arma/ArcoElfico.java`
- **Dano Base:** 12 ✓
- **Efeito:** "Chuva de Flechas" - Ataque em área (todos os inimigos) ✓
- **Custo Mana:** 15 ✓
- **Requisito:** Destreza ≥ 8 ✓

### ✅ Cajado Arcano
**Arquivo:** `arma/CajadoArcano.java`
- **Dano Base:** 8 ✓
- **Efeito:** "Bola de Fogo" - Causa queimadura (10 de dano por 2 turnos) ✓
- **Custo Mana:** 25 ✓
- **Requisito:** Inteligência ≥ 12 ✓

### ✅ Machado de Guerra
**Arquivo:** `arma/MachadoDeGuerra.java`
- **Dano Base:** 18 ✓
- **Efeito:** "Golpe Esmagador" - 25% de chance de atordoar ✓
- **Custo Mana:** 5 ✓
- **Requisito:** Força ≥ 15 ✓

### ✅ Adaga Sombria
**Arquivo:** `arma/AdagaSombria.java`
- **Dano Base:** 10 ✓
- **Efeito:** "Ataque Furtivo" - Dano triplo se inimigo desprevenido ✓
- **Custo Mana:** 10 ✓
- **Requisito:** Destreza ≥ 12 ✓

---

## 3. Classes de Personagens

### ✅ Guerreiro
**Arquivo:** `personagens/Guerreiro.java`
- **Força:** 15 ✓
- **Destreza:** 8 ✓
- **Inteligência:** 5 ✓
- **Vida:** 120 ✓
- **Mana:** 50 ✓
- **Passiva:** "Pele Dura" - Reduz 20% do dano recebido ✓
- **Armas:** Espada Longa, Machado de Guerra ✓

### ✅ Arqueiro
**Arquivo:** `personagens/Arqueiro.java`
- **Força:** 8 ✓
- **Destreza:** 15 ✓
- **Inteligência:** 7 ✓
- **Vida:** 90 ✓
- **Mana:** 80 ✓
- **Passiva:** "Esquiva" - 25% de chance de evitar ataques ✓
- **Armas:** Arco Élfico, Adaga Sombria ✓

### ✅ Mago
**Arquivo:** `personagens/Mago.java`
- **Força:** 5 ✓
- **Destreza:** 7 ✓
- **Inteligência:** 18 ✓
- **Vida:** 70 ✓
- **Mana:** 150 ✓
- **Passiva:** "Regeneração de Mana" - +10 mana por turno ✓
- **Armas:** Cajado Arcano, Adaga Sombria ✓

### ✅ Paladino (Personagem Híbrido)
**Arquivo:** `personagens/Paladino.java`
- **Força:** 12 (balanceado entre Guerreiro e Mago) ✓
- **Destreza:** 8 ✓
- **Inteligência:** 12 (permite usar Cajado Arcano) ✓
- **Vida:** 100 (meio termo entre Guerreiro e Mago) ✓
- **Mana:** 70 (meio termo entre Guerreiro e Mago) ✓
- **Passivas Duplas:**
  - "Aura de Cura" - Recupera 5% HP máximo por turno ✓
  - "Armadura da Fé" - Reduz 10% do dano recebido ✓
- **Armas:** Espada Longa, Cajado Arcano (híbrido físico/mágico) ✓

**Por que o Paladino é único:**
- Único personagem com DUAS habilidades passivas
- Pode usar armas físicas (Espada) E mágicas (Cajado)
- Stats balanceados permitem versatilidade tática
- Regeneração de vida o torna sustentável em combates longos

---

## 4. Sistema de Efeitos de Status

### ✅ Interface EfeitoStatus
**Arquivo:** `efeitos/EfeitoStatus.java`

### ✅ Sangramento
**Arquivo:** `efeitos/Sangramento.java`
- **Duração:** 3 turnos ✓
- **Dano por turno:** 5 ✓
- **Dano total:** 15 ✓
- Causado pela Espada Longa

### ✅ Queimadura
**Arquivo:** `efeitos/Queimadura.java`
- **Duração:** 2 turnos ✓
- **Dano por turno:** 10 ✓
- **Dano total:** 20 ✓
- Causado pelo Cajado Arcano

### ✅ Atordoamento
**Arquivo:** `efeitos/Atordoamento.java`
- **Duração:** 1 turno ✓
- **Efeito:** Perde o próximo turno ✓
- Causado pelo Machado de Guerra

---

## 5. Sistema de Batalha

### ✅ Classe Batalha
**Arquivo:** `batalha/Batalha.java`

**Funcionalidades implementadas:**
- ✓ Sistema de turnos
- ✓ Troca de armas durante a batalha
- ✓ Lógica de vitória/derrota
- ✓ Processamento de efeitos de status
- ✓ Suporte a ataques em área
- ✓ Interface interativa para o jogador

**Fluxo de batalha:**
1. Jogador escolhe ação (atacar ou trocar arma)
2. Efeitos de status são processados no início do turno
3. Passivas dos personagens são aplicadas
4. Inimigos atacam (IA simples)
5. Verifica condições de vitória/derrota

---

## 6. Extensões Implementadas

### ✅ Sistema de Crítico
**Arquivo:** `personagens/Personagem.java` (método `atacar`)
- **Chance:** 15% de acerto crítico ✓
- **Efeito:** Dano dobrado ✓
- Aplica-se a todos os personagens

### ✅ Personagem Híbrido (Paladino)
Conforme descrito acima - combina características de Guerreiro e Mago.

### ✅ Sistema de "Desprevenido"
- Inimigos começam desprevenidos
- Atordoamento deixa desprevenido novamente
- Permite Adaga Sombria causar dano triplo

---

## 7. Arquitetura do Código

### Pacotes:
- `personagens/` - Classes de personagem e classe base abstrata
- `arma/` - Interface Strategy e implementações de armas
- `efeitos/` - Sistema de efeitos de status
- `batalha/` - Sistema de combate e gerenciamento de turnos

### Padrões de Projeto:
1. **Strategy** - Armas intercambiáveis
2. **Template Method** - Métodos de passiva em Personagem
3. **Iterator** - Processamento de efeitos de status

---

## 8. Como Executar

```bash
# Compilar
cd "c:\Users\extre\OneDrive\Área de Trabalho\Strategy"
javac Main.java

# Executar
java Main
```

No `Main.java`, você pode trocar o herói comentando/descomentando as linhas:
```java
// Personagem heroi = new Mago("Gandalf, o Mago");
// Personagem heroi = new Guerreiro("Aragorn, o Guerreiro");
// Personagem heroi = new Arqueiro("Legolas, o Arqueiro");
Personagem heroi = new Paladino("Arthur, o Paladino"); // Ativo
```

---

## ✅ Checklist Final da Especificação

### Implementação Base
- [x] Interface IArma implementada
- [x] Pelo menos 3 tipos de armas (5 implementadas)
- [x] Classes Guerreiro, Arqueiro e Mago
- [x] Método atacar com dano básico

### Efeitos Especiais
- [x] Sistema de EfeitoStatus
- [x] Pelo menos 3 efeitos diferentes (Sangramento, Queimadura, Atordoamento)
- [x] Lógica de aplicação de efeitos nas armas

### Sistema de Batalha
- [x] Classe Batalha que gerencia turnos
- [x] Troca de armas durante a batalha
- [x] Lógica de vitória/derrota

### Extensões
- [x] Nova arma com efeito único (5 armas únicas)
- [x] Sistema de crítico (15% chance de dano dobrado)
- [x] Personagem híbrido - **Paladino** com dupla passiva e versatilidade

---

## 📊 Estatísticas do Projeto

- **Total de classes:** 19
- **Armas implementadas:** 5
- **Personagens implementados:** 4
- **Efeitos de status:** 3
- **Linhas de código:** ~700+
- **Padrões de projeto:** 3

---

**Status:** ✅ TODOS OS REQUISITOS IMPLEMENTADOS CONFORME ESPECIFICAÇÃO
