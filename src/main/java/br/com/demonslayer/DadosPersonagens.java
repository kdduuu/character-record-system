
package br.com.demonslayer;

public class DadosPersonagens {

    public static void carregar(CatalogoPersonagens catalogo) {

        Respiracao sol = new Respiracao("Sol", "Original");
        Respiracao agua = new Respiracao("Água", "Sol");
        Respiracao trovao = new Respiracao("Trovão", "Sol");
        Respiracao vento = new Respiracao("Vento", "Sol");
        Respiracao chama = new Respiracao("Chama", "Sol");
        Respiracao pedra = new Respiracao("Pedra", "Sol");
        Respiracao fera = new Respiracao("Fera", "Vento");
        Respiracao inseto = new Respiracao("Inseto", "Flor");
        Respiracao som = new Respiracao("Som", "Trovão");
        Respiracao amor = new Respiracao("Amor", "Chama");
        Respiracao nevoa = new Respiracao("Névoa", "Vento");
        Respiracao serpente = new Respiracao("Serpente", "Água");

        // Humanos

        catalogo.adicionar(new Humano("Kagaya Ubuyashiki"));

        // Caçadores

        registrarCacador(catalogo,
                new CacadorDeOnis("Tanjiro Kamado"), agua);

        registrarCacador(catalogo,
                new CacadorDeOnis("Zenitsu Agatsuma"), trovao);

        registrarCacador(catalogo,
                new CacadorDeOnis("Inosuke Hashibira"), fera);

        registrarCacador(catalogo,
                new CacadorDeOnis("Yoriichi Tsugikuni"), sol);

        // Hashiras

        registrarCacador(catalogo,
                new Hashira("Giyu Tomioka"), agua);

        registrarCacador(catalogo,
                new Hashira("Shinobu Kocho"), inseto);

        registrarCacador(catalogo,
                new Hashira("Kyojuro Rengoku"), chama);

        registrarCacador(catalogo,
                new Hashira("Tengen Uzui"), som);

        registrarCacador(catalogo,
                new Hashira("Mitsuri Kanroji"), amor);

        registrarCacador(catalogo,
                new Hashira("Muichiro Tokito"), nevoa);

        registrarCacador(catalogo,
                new Hashira("Obanai Iguro"), serpente);

        registrarCacador(catalogo,
                new Hashira("Sanemi Shinazugawa"), vento);

        registrarCacador(catalogo,
                new Hashira("Gyomei Himejima"), pedra);

        // Onis fora dos Doze Kizuki

        catalogo.adicionar(new Oni("Muzan Kibutsuji"));

        registrarOni(catalogo,
                new Oni("Nezuko Kamado"), "Sangue explosivo");

        registrarOni(catalogo,
                new Oni("Tamayo"), "Manipulação do sangue");

        // Luas Superiores

        registrarOni(catalogo,
                new LuaSuperior("Kokushibo", 1), "Lâminas em meia-lua");

        registrarOni(catalogo,
                new LuaSuperior("Doma", 2), "Manipulação do gelo");

        registrarOni(catalogo,
                new LuaSuperior("Akaza", 3), "Morte destrutiva");

        registrarOni(catalogo,
                new LuaSuperior("Hantengu", 4), "Clones emocionais");

        registrarOni(catalogo,
                new LuaSuperior("Gyokko", 5), "Manipulação de vasos");

        registrarOni(catalogo,
                new LuaSuperior("Gyutaro", 6), "Manipulação do sangue");

        registrarOni(catalogo,
                new LuaSuperior("Daki", 6), "Manipulação de faixas");

        // Luas Inferiores

        registrarOni(catalogo,
                new LuaInferior("Enmu", 1), "Manipulação de sonhos");

        catalogo.adicionar(new LuaInferior("Rokuro", 2));
        catalogo.adicionar(new LuaInferior("Wakuraba", 3));
        catalogo.adicionar(new LuaInferior("Mukago", 4));

        registrarOni(catalogo,
                new LuaInferior("Rui", 5), "Manipulação de fios");

        catalogo.adicionar(new LuaInferior("Kamanue", 6));
    }

    private static void registrarCacador(
            CatalogoPersonagens catalogo,
            CacadorDeOnis cacador,
            Respiracao respiracao) {

        cacador.setRespiracao(respiracao);
        catalogo.adicionar(cacador);
    }

    private static void registrarOni(
            CatalogoPersonagens catalogo,
            Oni oni,
            String kekkijutsu) {

        oni.setKekkijutsu(new Kekkijutsu(kekkijutsu));
        catalogo.adicionar(oni);
    }
}
