# Match Report ⚽

Aplicação Java de terminal para gerenciamento de súmulas de partidas de futebol. Permite registrar os principais acontecimentos de uma partida e gerar relatórios em diferentes formatos.

O projeto foi desenvolvido como exercício prático de programação orientada a objetos e Design Patterns, com foco no **Strategy Pattern**.

## Funcionalidades

- Registrar gols, informando equipe, jogador e minuto.
- Registrar cartões amarelos e vermelhos.
- Registrar substituições de jogadores.
- Exibir a súmula em formato de texto (TXT).
- Exportar a súmula em formato HTML.

## Tecnologias utilizadas

- **Java 21**
- **Maven**
- **IntelliJ IDEA**

## Design Patterns

### Strategy Pattern

O projeto utiliza o Strategy Pattern para permitir diferentes formas de geração de relatórios sem precisar modificar a lógica principal da aplicação.

A interface `ReportStrategy` define o contrato de geração de relatórios, enquanto suas implementações fornecem formatos diferentes:

- `TextReportStrategy`: gera a súmula em texto.
- `HtmlReportStrategy`: gera a súmula em HTML.

A classe `ReportService` recebe uma estratégia e a utiliza para gerar o relatório, permitindo adicionar novos formatos futuramente sem alterar o serviço.

## Estrutura do projeto

```text
match-report/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── matchreport/
│                   ├── events/
│                   │   ├── Card.java
│                   │   ├── Goal.java
│                   │   └── Substitution.java
│                   ├── model/
│                   │   ├── Match.java
│                   │   ├── MatchEvent.java
│                   │   └── Team.java
│                   ├── service/
│                   │   └── ReportService.java
│                   ├── strategy/
│                   │   ├── ReportStrategy.java
│                   │   ├── TextReportStrategy.java
│                   │   └── HtmlReportStrategy.java
│                   └── Main.java
└── pom.xml
```

## Como executar

### Pré-requisitos

- JDK 21 ou superior.
- Maven.

### Executando pelo IntelliJ IDEA

1. Clone o repositório:

   ```bash
   git clone https://github.com/henriquecmelo1/match-report
   ```

2. Abra o projeto no IntelliJ IDEA.
3. Aguarde o Maven carregar as dependências.
4. Execute a classe `src/main/java/com/matchreport/Main.java`.

### Executando pelo terminal

Na raiz do projeto, execute:

```bash
mvn compile
```

Depois:

```bash
mvn exec:java -Dexec.mainClass="com.matchreport.Main"
```

*Caso o comando `exec:java` não esteja disponível, será necessário adicionar o plugin Maven Exec ao `pom.xml`. Outra opção é executar a classe `Main` diretamente pelo IntelliJ IDEA.*

## Utilização

Ao iniciar a aplicação, um menu interativo será apresentado:

```text
=== MATCH REPORT ===
1 - Registrar gol
2 - Registrar cartão
3 - Registrar substituição
4 - Exibir súmula TXT
5 - Exportar súmula HTML
0 - Sair
```

Os acontecimentos registrados são armazenados em memória durante a execução da aplicação.

Ao escolher a opção de exportação HTML, o sistema gera o arquivo `sumula.html`, que pode ser aberto em qualquer navegador.

## Próximas melhorias

- Cadastro de equipes e jogadores.
- Validação dos dados informados.
- Ordenação dos acontecimentos por minuto.
- Persistência das partidas.
- Novos formatos de relatório.
- Testes automatizados.

---

Desenvolvido como projeto de estudo de Java e Design Patterns.