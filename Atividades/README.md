# Soluções LP2

Os enunciados das duas imagens foram tratados como requisitos dos exercícios. As implementações usam Java e seguem convenções observadas no repositório: classes separadas, nomes em português, métodos simples, encapsulamento, herança, sobrescrita com `@Override`, `ArrayList` e uma classe `Main` para demonstrar o uso. Exemplos relevantes: [Operacao.java](https://github.com/caiohenrique6/Atividades_LP2/blob/main/Atividade_2411/Operacao.java), [ContaCorrente.java](https://github.com/caiohenrique6/Atividades_LP2/blob/main/Atividade_2411/ContaCorrente.java), [Brinquedo.java](https://github.com/caiohenrique6/Atividades_LP2/blob/main/Atividade_1711/Questao1/Brinquedo.java), [Controle.java](https://github.com/caiohenrique6/Atividades_LP2/blob/main/Atividade_1711/Questao1/Controle.java) e [Curso.java](https://github.com/caiohenrique6/Atividades_LP2/blob/main/Atividade1011/Questao1agregacao/Curso.java).

As classes usam os pacotes `com.mycompany.questao07` e `com.mycompany.questao08`. Em um projeto Java, salve os arquivos de cada pasta em diretórios correspondentes ao pacote.

## Questão 07 — Contas bancárias

`Conta` mantém o saldo como campo privado e oferece operações controladas. `ContaCorrente` permite saldo negativo até o limite contratado; `ContaPoupanca` permite rendimento e saque limitado ao saldo; `ContaSalario` aceita até cinco saques bem-sucedidos por mês. `Banco` armazena diferentes subclasses na mesma lista `List<Conta>`.

```mermaid
classDiagram
    class Conta {
        <<abstract>>
        -int numero
        -String titular
        -double saldo
        +depositar(double valor) boolean
        +sacar(double valor) boolean
        +consultarSaldo() double
        +exibirDados() void
    }
    class ContaCorrente {
        -double limiteCredito
        +sacar(double valor) boolean
    }
    class ContaPoupanca {
        +sacar(double valor) boolean
        +aplicarRendimento(double taxa) boolean
    }
    class ContaSalario {
        -int saquesNoMes
        +sacar(double valor) boolean
    }
    class Banco {
        -List~Conta~ contas
        +adicionarConta(Conta conta) void
        +buscarConta(int numero) Conta
        +listarContas() void
    }
    Conta <|-- ContaCorrente
    Conta <|-- ContaPoupanca
    Conta <|-- ContaSalario
    Banco o-- "0..*" Conta
```

## Questão 08 — Canais de comunicação

`CanalComunicacao` define a operação comum `enviar`. Cada canal guarda a informação necessária para o destinatário e implementa essa operação. `ServicoNotificacoes` percorre a lista de canais sem conhecer detalhes de cada tipo. Para adicionar Telegram, basta criar uma classe que implementa a interface e cadastrá-la; o serviço não precisa ser alterado.

```mermaid
classDiagram
    class CanalComunicacao {
        <<interface>>
        +enviar(String mensagem) void
    }
    class Email {
        -String endereco
        +enviar(String mensagem) void
    }
    class SMS {
        -String telefone
        +enviar(String mensagem) void
    }
    class WhatsApp {
        -String telefone
        +enviar(String mensagem) void
    }
    class Telegram {
        -String usuario
        +enviar(String mensagem) void
    }
    class ServicoNotificacoes {
        -List~CanalComunicacao~ canais
        +adicionarCanal(CanalComunicacao canal) void
        +enviarNotificacao(CanalComunicacao canal, String mensagem) void
        +enviarParaTodos(String mensagem) void
    }
    CanalComunicacao <|.. Email
    CanalComunicacao <|.. SMS
    CanalComunicacao <|.. WhatsApp
    CanalComunicacao <|.. Telegram
    ServicoNotificacoes o-- "0..*" CanalComunicacao
```
