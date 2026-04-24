package br.com.rpg.modelo;

public class Mago extends Personagem {

    public Mago(String nome) {
        super(nome, 80, 120, 30, 8);
    }

    @Override
    public void atacar(Personagem alvo) {
        if (mana >= 10) {
            System.out.println(nome + " lança uma bola de fogo!");
            mana -= 10;
            int dano = (int)(ataque * 1.5);

            if (alvo.receberDano(dano)) {
                ganharExperiencia(50);
            }
        } else {
            System.out.println("Mana insuficiente!");
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        if (mana >= 40) {
            System.out.println(nome + " invoca METEORO ARCANO!");
            mana -= 40;
            int dano = (int)(ataque * 3.0);
            alvo.receberDano(dano);
        } else {
            System.out.println("Mana insuficiente!");
        }
    }

    public void regenerarMana(int qtd) {
        mana = Math.min(mana + qtd, manaMaxima);
    }

    @Override
    public String getTipo() {
        return "Mago";
    }
}