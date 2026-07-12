# Spring Boot Mastersys Project

## Visão Geral do Projeto

Agradecimentos ao professor Leandro Ferreira no canal https://www.youtube.com/@matheuslf pelos ensinamentos passados neste projeto.

Este projeto é uma API RESTful desenvolvida com Spring Boot para o sistema de gerenciamento de uma academia, chamado Mastersys. A aplicação oferece funcionalidades de back-end para gerar relatórios importantes, como faturamento mensal, distribuição de alunos por cidade e faturas de matrícula em aberto.
 
## Tecnologias e Bibliotecas Utilizadas
 
*   **Java 17**: Versão da linguagem de programação utilizada.
*   **Spring Boot**: Framework principal para criação de aplicações robustas e autoconfiguráveis.
*   **Spring Data JPA**: Para facilitar a persistência e o acesso a dados relacionais.
*   **Maven**: Ferramenta para gerenciamento de dependências e build do projeto.
*   **PostgreSQL (ou outro banco SQL)**: Banco de dados relacional para armazenamento dos dados. As queries nativas foram escritas com sintaxe compatível com PostgreSQL.
 
## Pré-requisitos
 
Antes de começar, garanta que você tenha os seguintes softwares instalados em sua máquina:
*   [Java JDK 17](https://www.oracle.com/java/technologies/javase/jdk17-archive-downloads.html) ou superior.
*   [Maven](https://maven.apache.org/download.cgi) 3.8 ou superior.
*   Um cliente Git para clonar o repositório.
*   Uma instância de um banco de dados relacional (preferencialmente PostgreSQL) em execução.
 
## Como Baixar e Rodar o Projeto
 
Siga os passos abaixo para executar o projeto localmente.
 
1.  **Clone o repositório:**
 
    ```bash
    git clone <URL_DO_SEU_REPOSITORIO_GIT>
    cd spring-boot-mastersys
    ```
 
2.  **Configure o Banco de Dados:**
 
    Abra o arquivo `src/main/resources/application.properties` e configure as credenciais de acesso ao seu banco de dados. Abaixo está um exemplo para PostgreSQL:
 
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/mastersys_db
    spring.datasource.username=seu_usuario
    spring.datasource.password=sua_senha
    
    spring.jpa.hibernate.ddl-auto=update
    spring.jpa.show-sql=true
    spring.jpa.properties.hibernate.format_sql=true
    ```
 
3.  **Execute a aplicação:**
 
    Você pode rodar o projeto utilizando o Maven Wrapper incluído:
 
    ```bash
    # Para Linux/macOS
    ./mvnw spring-boot:run
 
    # Para Windows
    ./mvnw.cmd spring-boot:run
    ```
 
Após a inicialização, a API estará disponível em `http://localhost:8080`.