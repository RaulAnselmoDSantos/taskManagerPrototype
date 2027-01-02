# taskManagerPrototype

Protótipo de gerenciador de tarefas desenvolvido em **Spring Boot** com foco em **arquitetura DDD (Domain-Driven Design)** e **inversão de dependência**.

## Objetivo

Estruturar uma API de gerenciamento de tarefas aplicando boas práticas de separação de responsabilidades, desacoplando as regras de negócio de frameworks, banco de dados e detalhes de infraestrutura.

## Arquitetura do Projeto

O código é organizado por **contexto de domínio (`task`)** e dividido nas seguintes camadas:

- **`domain`**: concentra as regras de negócio puras, entidades e contratos (interfaces de repositório), sem depender de camadas externas.
- **`application`**: orquestra os casos de uso da aplicação, consumindo as abstrações definidas no domínio por meio de inversão de dependência.
- **`infrastructure`**: implementa os detalhes técnicos, como adaptadores de persistência e controladores REST (`TaskController`).

## O que foi feito

- Estruturação inicial do projeto em camadas (`domain`, `application` e `infrastructure`) agrupadas sob o contexto `task`.
- Aplicação de inversão de dependência entre as camadas de aplicação/domínio e infraestrutura.
- Ajustes de configuração no `build.gradle`.
- Correções no `TaskController`.
- Validação do fluxo de persistência e consulta através do teste `should_save_and_retrieve_task_by_id`.

## Como executar e testar

### Pré-requisitos
- Java (JDK compatível com a versão configurada no `build.gradle`)
- Gradle (ou utilizar o wrapper `./gradlew` incluso no projeto)

### Executar a aplicação
```bash
./gradlew bootRun

Executar os testes
Bash
./gradlew test
No Windows (PowerShell/CMD), use .\gradlew.bat no lugar de ./gradlew.


Se quiser que eu adicione os endpoints específicos ou a versão exata do Java/Spring Boot que você usou, é só me passar que eu atualizo o texto.
```
