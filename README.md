
# Character Record System

Sistema de consulta de personagens inspirado no universo de Demon Slayer, desenvolvido em Java para aplicação prática dos conceitos de Programação Orientada a Objetos (POO).

## Status

**Projeto concluído.**

A aplicação disponibiliza um catálogo de 30 personagens, com consultas por nome e categoria através de um menu interativo no terminal.

## Funcionalidades

- Listagem completa dos personagens.
- Consulta de caçadores de Onis.
- Consulta de Hashiras.
- Consulta de Onis.
- Consulta de Luas Superiores e Inferiores.
- Pesquisa parcial por nome.
- Exibição de respirações e Kekkijutsu.
- Validação das posições dos Doze Kizuki.
- Tratamento de entradas inválidas.

## Modelagem

```text
Personagem
├── Humano
│   └── CacadorDeOnis
│       └── Hashira
└── Oni
    └── DozeKizuki
        ├── LuaSuperior
        └── LuaInferior
```

As classes Respiracao e Kekkijutsu representam as habilidades associadas aos personagens.

## Organização da aplicação

| Classe | Responsabilidade |
|---|---|
| Main | Menu e interação com o usuário |
| CatalogoPersonagens | Armazenamento, listagem e consultas |
| DadosPersonagens | Inicialização dos registros |
| Classes de domínio | Modelagem dos personagens e habilidades |

## Conceitos aplicados

- Classes e objetos
- Herança
- Encapsulamento
- Construtores
- Associação entre objetos
- Sobrescrita de métodos
- Polimorfismo
- Coleções com ArrayList
- Generics
- Estruturas de repetição e decisão
- Entrada de dados com Scanner
- Separação de responsabilidades

## Tecnologias

- Java 26
- Maven
- IntelliJ IDEA
- Git e GitHub

## Como executar

Requisitos: JDK 26 e Maven.

```bash
git clone https://github.com/kdduuu/character-record-system.git
cd character-record-system
mvn clean compile
java -cp target/classes br.com.demonslayer.Main
```

Também é possível executar a classe Main diretamente pelo IntelliJ IDEA.

## Menu da aplicação

```text
==================================
    DEMON SLAYER RECORD SYSTEM
==================================
Personagens cadastrados: 30

[1] Listar todos os personagens
[2] Consultar caçadores
[3] Consultar Hashiras
[4] Consultar Onis
[5] Consultar Luas Superiores
[6] Consultar Luas Inferiores
[7] Pesquisar por nome
[0] Sair
==================================
```

## Escopo

Projeto educacional com catálogo predefinido em memória.

Os registros representam uma seleção histórica de personagens, com habilidades descritas de forma simplificada. A aplicação não utiliza banco de dados, frameworks ou interface gráfica.

## Desenvolvedores

- [Kadu Almeida](https://github.com/kdduuu)
- [Fernando Almeida](https://github.com/FehAlmeida1406)

O projeto foi iniciado colaborativamente e finalizado por Kadu, preservando as contribuições e o histórico de desenvolvimento de ambos.

---

Projeto educacional, não oficial e sem vínculo com os criadores ou detentores dos direitos de Demon Slayer.
A