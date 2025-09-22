# User Registration App (Java Servlets + PostgreSQL)

## Requisitos
- Java 17+
- Maven 3.9+
- PostgreSQL 13+

## 1) Banco de dados
Crie um banco e a tabela (ex.: `appdb`):

```sql
CREATE DATABASE appdb;
\c appdb
\i db/schema.sql
```

Ou crie manualmente com o conteúdo de `db/schema.sql`.

## 2) Variáveis de ambiente
Defina as credenciais do banco (mude conforme seu ambiente):

- **Windows (PowerShell)**:
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/appdb"
$env:DB_USER="postgres"
$env:DB_PASS="admin"
```

## 3) Rodar
No diretório do projeto:
```bash
mvn clean package
mvn jetty:run
```
Acesse: http://localhost:8080

## Fluxo
1. Abra `register.html` e crie a conta (campos: nome, sobrenome, email, usuário, senha, cargo, data de nascimento, país/região).
2. Vá para `index.html`, faça login com **usuário** e **senha**.
3. Você será redirecionado para `profile.html`, onde verá os dados cadastrados.
4. Clique em **Sair** para deslogar.

## Observações de segurança
- Senhas são armazenadas com **BCrypt**.
- Uso de **PreparedStatement** para prevenir SQL injection.