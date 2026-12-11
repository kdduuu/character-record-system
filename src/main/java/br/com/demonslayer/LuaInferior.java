
package br.com.demonslayer;

public class LuaInferior extends DozeKizuki {

    public LuaInferior(String nome, int posicao) {
        super(nome, posicao);
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Categoria: Lua Inferior");
    }
}
