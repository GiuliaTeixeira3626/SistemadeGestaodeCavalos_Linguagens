# Sistema de Gestao de Cavalos

Projeto simplificado de gestao de cavalos, proprietarios, modalidades e premiacoes, com heranca para cavalos matrizes nascidos de campeoes e persistencia em banco de dados relacional.

---

## Descricao das Entidades

1. **Proprietario**: dados do dono do animal (`id`, `nome`, `cpf`, `telefone`).
2. **Modalidade**: categoria de disputa (`id`, `nome`, `categoria`).
3. **Cavalo (Superclasse)**: cadastro do animal (`id`, `nome`, `raca`, `idade`, `valorBase`, `proprietarioId`). Metodo `calcularValor()`.
4. **CavaloMatriz (Subclasse com Heranca)**: cavalos nascidos de campeoes destinados a reproducao/matriz. Atributos extras: `paiCampeao`, `maeCampea`, `taxaCobertura`. Sobrescreve `calcularValor()` somando o valor reprodutivo.
5. **Premiacao**: registro de conquistas do cavalo (`id`, `nomeEvento`, `colocacao`, `valorPremio`, `cavaloId`, `modalidadeId`).

---

## Diagrama de Classes UML

```mermaid
classDiagram
    direction TB

    class Proprietario {
        -Integer id
        -String nome
        -String cpf
        -String telefone
        +toString() String
    }

    class Modalidade {
        -Integer id
        -String nome
        -String categoria
        +toString() String
    }

    class Cavalo {
        #Integer id
        #String nome
        #String raca
        #Integer idade
        #Double valorBase
        #Integer proprietarioId
        +getTipo() String
        +calcularValor() Double
        +toString() String
    }

    class CavaloMatriz {
        -String paiCampeao
        -String maeCampea
        -Double taxaCobertura
        +getTipo() String
        +calcularValor() Double
        +toString() String
    }

    class Premiacao {
        -Integer id
        -String nomeEvento
        -Integer colocacao
        -Double valorPremio
        -Integer cavaloId
        -Integer modalidadeId
        +toString() String
    }

    %% Heranca
    Cavalo <|-- CavaloMatriz : herda de

    %% Relacionamentos
    Proprietario "1" --> "0..*" Cavalo : possui
    Cavalo "1" --> "0..*" Premiacao : conquista
    Modalidade "1" --> "0..*" Premiacao : categoriza
```

---

## Estrutura de Arquivos

```
ProjetoLinguagensDigitais/
|-- pom.xml                    # Configuracao do Maven
|-- README.md                  # Documentacao e checklist
|-- diagrama.mermaid           # Diagrama em formato Mermaid
|-- diagrama.puml              # Diagrama em formato PlantUML
|-- database/
|   |-- schema.sql             # Criacao das tabelas no banco
|   `-- data.sql               # Insercao de dados de teste
`-- src/
    |-- main/java/school/sptech/
    |   |-- BancoDados.java    # Conexao JDBC, criacao e operacoes no banco
    |   |-- Cavalo.java        # Superclasse Cavalo
    |   |-- CavaloMatriz.java  # Subclasse com heranca (novos atributos)
    |   |-- Main.java          # Interface CLI com menu de opcoes
    |   |-- Modalidade.java    # Entidade Modalidade
    |   |-- Premiacao.java     # Entidade Premiacao
    |   `-- Proprietario.java  # Entidade Proprietario
    `-- test/java/school/sptech/
        `-- CavaloTest.java    # Testes unitarios simples
```