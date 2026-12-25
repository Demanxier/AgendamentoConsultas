# HealthSchedule — Agendamento de Consultas em Java Puro (Clean Architecture)

![Java](https://img.shields.io/badge/Java-21-007396?style=flat-square&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9+-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?style=flat-square&logo=junit5&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)

Sistema de agendamento de consultas médicas escrito em **Java 21 puro**, sem Spring nem nenhum framework de injeção de dependência.

O propósito aqui foi tirar a "mágica" das anotações (`@Autowired`, `@Service`, `@Repository`) para montar manualmente toda a fiação de dependências (*Composition Root*) no `Main.java` e sentir na prática como **Clean Architecture** e **SOLID** mantêm o domínio isolado de banco de dados, console e notificações.

## Arquitetura em camadas

```mermaid
flowchart TB
    INFRA["Infrastructure (ConsoleController, Repositórios em Memória, NotificadorEmail)"] --> APP["Application (Use Cases, DTOs, Gateways/Interfaces)"]
    APP --> DOM["Domain (Consulta, Medico, Paciente)"]
```

- **Domain:** regras críticas dentro das próprias entidades (por exemplo, `Consulta` não aceita agendamento em data passada).
- **Application:** casos de uso (`CadastrarMedicoUseCase`, `CadastrarPacienteUseCase`, `AgendarConsultaUseCase`, `ListarConsultasUseCase`) que conversam apenas com interfaces (`gateways`) e DTOs.
- **Infrastructure:** implementações concretas em memória, envio de notificação simulado por e-mail e interface interativa via terminal (`ConsoleController`).

## Funcionalidades

1. Cadastrar médico (gera ID único)
2. Cadastrar paciente (gera ID único)
3. Agendar consulta (valida se médico e paciente existem, impede horário duplicado para o mesmo médico e recusa datas no passado)
4. Listar consultas agendadas
5. Notificação desacoplada via interface `Notificador`

## Como rodar

### Pré-requisitos
- JDK 21+
- Maven 3.9+

### Executando a aplicação no terminal

```bash
git clone https://github.com/Demanxier/AgendamentoConsultas.git
cd AgendamentoConsultas

mvn compile
java -cp target/classes com.demanxier.agendamento.healthschedule.Main
```

### Rodando os testes unitários

```bash
mvn test
```

Os testes cobrem cadastro via casos de uso, agendamento + listagem, bloqueio de conflito de horário e rejeição de data no passado — tudo rodando sem depender de banco externo ou console.

## Estrutura do projeto

```text
src/
├── main/java/com/demanxier/agendamento/healthschedule/
│   ├── Main.java                       # Composition Root (injeção manual)
│   ├── domain/endities/                # Consulta, Medico, Paciente
│   ├── application/
│   │   ├── dto/                        # Requests e Responses
│   │   ├── gateways/                   # Contratos de persistência e notificação
│   │   └── usecases/                   # Regras de aplicação
│   └── infrastructure/
│       ├── controlles/                 # ConsoleController (CLI)
│       ├── notifications/              # NotificadorEmail
│       └── persistence/                # Repositórios em memória
└── test/java/.../usecases/
    └── AgendarConsultaUseCaseTest.java
```

## Licença

MIT — veja [LICENSE](LICENSE).
