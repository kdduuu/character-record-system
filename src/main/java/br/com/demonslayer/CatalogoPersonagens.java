
package br.com.demonslayer;

import java.util.ArrayList;
import java.util.Locale;

public class CatalogoPersonagens {

    private final ArrayList<Personagem> personagens = new ArrayList<>();

    public void adicionar(Personagem personagem) {
        personagens.add(personagem);
    }

    public void listar() {
        for (Personagem personagem : personagens) {
            exibir(personagem);
        }
    }

    public void listarPorCategoria(Class<? extends Personagem> categoria) {
        boolean encontrado = false;

        for (Personagem personagem : personagens) {
            if (categoria.isInstance(personagem)) {
                exibir(personagem);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum personagem encontrado.");
        }
    }

    public void buscarPorNome(String nome) {
        String termo = nome.strip().toLowerCase(Locale.ROOT);

        if (termo.isEmpty()) {
            System.out.println("Informe um nome válido.");
            return;
        }

        boolean encontrado = false;

        for (Personagem personagem : personagens) {
            if (personagem.getNome()
                    .toLowerCase(Locale.ROOT)
                    .contains(termo)) {

                exibir(personagem);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Nenhum personagem encontrado.");
        }
    }

    public int quantidade() {
        return personagens.size();
    }

    private void exibir(Personagem personagem) {
        System.out.println("------------------------------");
        personagem.exibirInformacoes();
    }
}
