# Kafka Consumer com Oracle XE e Spring Boot

Aplicação Java 17 / Spring Boot 3.3.4 que consome mensagens do Kafka e persiste os dados em um banco Oracle XE.

## Estrutura do Projeto

```
.
├── build.gradle
├── Dockerfile
├── docker-compose.yml
├── .env
├── src/
│   └── main/
│       ├── java/
│       └── resources/
│           ├── db/migration/
│           └── application.properties
```

---

## Requisitos

Antes de iniciar, tenha instalado:

- **Docker** e **Docker Compose**
- **Java 17+**
- **Gradle 8+**
- (Opcional) **SQL Developer** para inspecionar o banco Oracle

---

## Configuração de Ambiente

As variáveis principais estão definidas no arquivo `.env`:

```bash
# Banco Oracle
ORACLE_USERNAME=SYSTEM
ORACLE_PASSWORD=oracle
ORACLE_JDBC_URL=jdbc:oracle:thin:@//oracle:1521/ORCLPDB1
ORACLE_DATABASE=ORCLPDB1

# Kafka
KAFKA_BOOTSTRAP_SERVERS=kafka:9092
KAFKA_TOPIC=pacientes

# Aplicação
SERVER_PORT=8080
```

> **Observação:**  
> O Oracle XE cria por padrão o banco `ORCLPDB1` com o usuário `SYSTEM`.  
> Essas credenciais são usadas no `application.properties`.

---

## Build da Aplicação

Gere o JAR da aplicação localmente:

```bash
./gradlew clean build
```

O artefato gerado será:
```
build/libs/consumer-app.jar
```

---

## Build e Execução com Docker Compose

Para subir todos os serviços (Oracle, Kafka, Zookeeper e a aplicação):

```bash
docker compose up -d --build
```

### Serviços criados:
| Serviço    | Porta | Descrição                |
|-------------|-------|--------------------------|
| Zookeeper   | 2181  | Coordenação do Kafka     |
| Kafka       | 9092  | Broker principal         |
| Oracle XE   | 1521  | Banco de dados Oracle    |
| consumer-app| 8080  | Aplicação Spring Boot    |

Verifique se os containers estão saudáveis:
```bash
docker ps
```

Logs da aplicação:
```bash
docker logs -f consumer-app
```

---

## Acesso e Testes

### API REST
Após o `docker-compose up`, acesse:
```
http://localhost:8080/swagger-ui.html
```

### Banco Oracle (SQL Developer)
Conecte com:
- **Host:** `localhost`
- **Porta:** `1521`
- **Serviço:** `ORCLPDB1`
- **Usuário:** `SYSTEM`
- **Senha:** `oracle`

---

## Estrutura de Dependências (build.gradle)

Principais tecnologias utilizadas:
- **Spring Boot 3.3.4**
- **Spring Data JPA**
- **Spring Kafka**
- **Flyway (desabilitado por padrão)**
- **Oracle JDBC 23.3**
- **SpringDoc OpenAPI (Swagger)**

---

## Build da Imagem Individual da Aplicação

Caso queira gerar **apenas a imagem da aplicação** (sem subir o Compose):

```bash
docker build -t consumer-app:latest .
```

E executar manualmente:

```bash
docker run -p 8080:8080 --env-file .env consumer-app:latest
```

---

## Limpeza

Para remover todos os containers e volumes:

```bash
docker compose down -v
```

---

## Observações

- O **Flyway** está desabilitado (`spring.flyway.enabled=false`) pois o Oracle XE 18 não é suportado oficialmente.  
  Para usar migrations, altere para uma versão **Oracle 21c** ou superior.
- Os dados do banco Oracle são persistidos no volume `oracle-data`.
- O Kafka está configurado para criar tópicos automaticamente (`KAFKA_AUTO_CREATE_TOPICS_ENABLE=true`).

---

## Autor

**Thiago Mariano Prieto**  
Aplicação de consumo Kafka com persistência Oracle e containerização Docker.
