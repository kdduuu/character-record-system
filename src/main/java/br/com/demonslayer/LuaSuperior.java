
package br.com.demonslayer;

public class LuaSuperior extends DozeKizuki {

    public LuaSuperior(String nome, int posicao) {
        super(nome, posicao);
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Categoria: Lua Superior");
    }
}
