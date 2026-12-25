# JMS — Controle de pallets

Aplicação Java 17 com Spring Boot 4.0.8, Spring Data JPA e PostgreSQL.

## Executar com Docker

Requer Docker Desktop com o comando `docker compose` disponível. Na raiz do projeto, execute:

```powershell
docker compose up --build
```

Quando a aplicação iniciar, acesse <http://localhost:8080>. O PostgreSQL fica acessível apenas no próprio computador pela porta 5432. O Compose usa autenticação `trust` sem senha somente para facilitar testes locais; não use essa configuração em produção.

## Documentação da API (OpenAPI)

Com a aplicação em execução, acesse a interface interativa do Swagger UI em <http://localhost:8080/swagger-ui/index.html>. A especificação OpenAPI em JSON fica disponível em <http://localhost:8080/v3/api-docs>.

Para parar os containers sem apagar os dados, execute `docker compose down`. O banco fica em um volume nomeado e continua disponível quando os containers forem iniciados novamente. Não use `docker compose down -v` se quiser preservar esse banco.

## Pré-requisitos

- JDK 17 para executar fora do Docker
- PostgreSQL local ou Docker Desktop

## Configuração local

1. Para executar fora do Docker, crie no PostgreSQL um banco chamado `jms` (ou ajuste `DB_URL`).
2. Copie `.env.example` para `.env`. O exemplo funciona com o Compose local; para um PostgreSQL externo, ajuste `DB_URL`, `DB_USERNAME` e `DB_PASSWORD`.
3. Mantenha `.env` apenas na máquina local: ele está listado no `.gitignore` e não deve ser enviado ao repositório.

O Spring Boot importa opcionalmente esse arquivo no formato de propriedades. Alternativamente, defina `DB_URL`, `DB_USERNAME` e `DB_PASSWORD` como variáveis de ambiente do sistema antes de executar a aplicação. A aplicação não contém valores padrão para as credenciais.

## Executar no Windows sem Docker

No PowerShell, na pasta do projeto:

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

Para empacotar um JAR, execute a meta `package` do Maven Wrapper na pasta do projeto e inicie o arquivo gerado em `target/` usando `java -jar`.

## Banco e persistência

O Flyway executa as migrações em `src/main/resources/db/migration` ao iniciar. Em um banco vazio, `V1__create_current_schema.sql` cria as tabelas correspondentes às entidades atuais. Em um banco já preenchido sem histórico Flyway, a configuração adota a estrutura existente como versão `1`; o Hibernate valida o mapeamento com `ddl-auto=validate`. Essa adoção não executa a V1 nem apaga ou recria tabelas. Faça backup do banco antes da primeira inicialização e corrija qualquer divergência de esquema indicada pela validação.

As migrações futuras devem ser adicionadas com uma nova versão (por exemplo, `V2__descricao.sql`); não altere uma migração já aplicada. A aplicação não usa `create`, `create-drop` nem `update`, então reiniciar não descarta os dados.

## Testes

O Dockerfile executa `mvn package`, incluindo os testes, durante a criação da imagem. Fora do Docker, `clean test` executa os testes com um banco H2 temporário em modo compatível com PostgreSQL. O teste de contexto verifica a aplicação da migração Flyway e a validação do esquema pelas entidades. Isso não substitui a validação da conexão com PostgreSQL no ambiente local.
