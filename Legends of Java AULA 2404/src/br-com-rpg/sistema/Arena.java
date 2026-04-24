package br.com.rpg.sistema;

import br.com.rpg.modelo.Personagem;
import java.util.ArrayList;

public class Arena {

    public static Personagem batalhar(Personagem p1, Personagem p2) {
        System.out.println("BATALHA: " + p1.getTipo() + " vs " + p2.getTipo());

        while (p1.estaVivo() && p2.estaVivo()) {
            p1.atacar(p2);
            if (!p2.estaVivo()) return p1;

            p2.atacar(p1);
            if (!p1.estaVivo()) return p2;

            p1.exibirStatus();
            p2.exibirStatus();
        }
        return null;
    }

    public static void torneio(ArrayList<Personagem> lista) {
        while (lista.size() > 1) {
            Personagem p1 = lista.get(0);
            Personagem p2 = lista.get(1);

            Personagem vencedor = batalhar(p1, p2);

            lista.remove(p1 == vencedor ? p2 : p1);
            vencedor.curar(9999);
        }

        System.out.println("CAMPEÃO: " + lista.get(0).getTipo());
    }
}