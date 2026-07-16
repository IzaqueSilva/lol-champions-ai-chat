# Santander Dev Week 2024 - API de Campeões do LoL 🏆

Este é um projeto desenvolvido durante a **Santander Dev Week 2024** promovida pela [DIO](https://www.dio.me/). Trata-se de uma API RESTful completa e um Frontend interativo que permite aos usuários conversarem com os Campeões do League of Legends usando Inteligência Artificial.

O grande diferencial deste repositório é a integração **100% gratuita e local** com o [Ollama](https://ollama.com/), rodando o modelo `llama3.2`, garantindo que não seja necessária nenhuma API Key externa ou custos com IA na nuvem.

## 🚀 Tecnologias Utilizadas

### Backend
- **Java 21**
- **Spring Boot 3.2**
- **Spring Data JDBC** + **H2 Database** (banco de dados em memória)
- **Spring Cloud OpenFeign** (para integrações de IA)
- **Swagger / OpenAPI** (para documentação da API)
- **Arquitetura:** Clean Architecture (separação em Domínio, Aplicação e Adaptadores)

### Frontend
- **HTML5, CSS3, JavaScript Vanilla**
- **Design:** Glassmorphism, temas inspirados na estética do League of Legends.

## 💡 Funcionalidades

- Listagem de 12 Campeões clássicos do LoL (Jinx, Vi, Ekko, etc).
- Chat de Inteligência Artificial usando a personalidade de cada Campeão baseada na sua *Lore* oficial.
- Tratamento de exceções e fallback de respostas.
- Suporte a múltiplos provedores de IA, configurado por padrão para usar o **Ollama** localmente.

## 🏗️ Estrutura do Projeto (Clean Architecture)

```text
santander-dev-week-2024/
 ├── docs/                   # Interface Gráfica (Frontend HTML/CSS/JS)
 └── src/
     └── main/
         ├── resources/      # Configurações (application.yml, data.sql)
         └── java/me/dio/sdw24/
             ├── domain/     # Regras de Negócio (Entidades e Portas/Interfaces)
             ├── application/# Casos de Uso (Ações principais do sistema)
             └── adapters/   # Integrações Externas (O que fala com o mundo externo)
                 ├── in/     # Controladores REST (APIs que recebem as requisições)
                 └── out/    # Repositórios e Integrações (Banco de Dados, Feign Client Ollama)
```

## 🛠️ Como Executar o Projeto

1. **Requisitos:**
   - Java 21 instalado
   - [Ollama](https://ollama.com/) instalado na máquina

2. **Baixe o modelo de IA no terminal:**
   ```bash
   ollama pull llama3.2
   ```

3. **Inicie o servidor Backend:**
   ```bash
   ./gradlew bootRun
   ```

4. **Acesse a Aplicação:**
   - **Frontend UI:** Abra o arquivo `docs/index.html` no seu navegador.
   - **Documentação da API:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
   - **Banco de Dados (H2):** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
