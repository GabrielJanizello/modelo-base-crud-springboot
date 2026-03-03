# 🚀 API RESTful: Spring Boot CRUD Template + JWT Security

## 📖 Sobre o Projeto
Este projeto foi desenvolvido com o objetivo de avançar e consolidar meus estudos práticos em **Desenvolvimento Backend**. A ideia central foi criar uma arquitetura limpa, escalável e reutilizável que abstrai as operações CRUD padrão em classes genéricas (BaseController, BaseService, BaseRepository), eliminando a repetição de código (Boilerplate).

Além da arquitetura base, o projeto conta com uma camada robusta de segurança *stateless*.

**💡 Material de Consulta:** Todo o código fonte foi **extensamente e detalhadamente comentado**. Este projeto foi construído não apenas para ser funcional, mas para servir como um "guia de bolso" e material de estudo contínuo sobre como as engrenagens do Spring Security, injeção de dependências e a JPA funcionam por baixo dos panos.

## 🧩 Estrutura do Projeto
O projeto foi organizado separando a infraestrutura genérica das regras de negócio específicas, facilitando a escalabilidade e a manutenção do código.

    src/main/java/
     └── com.estudos.crud_base/
          │
          ├── core/                 # ⚙️ Arquitetura base e classes reutilizáveis
          │    ├── controller/      # BaseController genérico
          │    ├── model/           # Entidades base (ex: BaseEntity com ID e datas)
          │    ├── repository/      # Interface genérica de repositório
          │    ├── security/        # JWT, SecurityFilter, TokenService e Configurações
          │    └── service/         # BaseService e AuthService (comunicação com banco)
          │
          └── domain/               # 🏢 Regras de negócio separadas por contexto (Módulos)
               ├── produto/         # Entidade, Repositório e Serviço específicos de Produto
               └── usuario/         # Entidade Usuario e AuthenticationController
                    └── dto/        # Objetos imutáveis (Records) para payload e respostas

    src/main/resources/
     ├── META-INF/                  # Metadados de propriedades customizadas do Spring
     └── application.properties     # Configurações do DB e variáveis de ambiente protegidas

## ⚙️ Funcionalidades Implementadas
* **Arquitetura Genérica:** Herança de classes base para criação instantânea de novos endpoints CRUD (ex: Produto).
* **Segurança Stateless:** Implementação de Spring Security sem sessão.
* **Autenticação JWT:** Geração e validação de tokens JWT (JWS) customizados.
* **Criptografia de Senhas:** Uso do algoritmo BCrypt para proteção de dados sensíveis no banco.
* **Proteção de Rotas:** Filtro de interceptação (SecurityFilter) para validar tokens em rotas protegidas.
* **Padrão DTO:** Uso de Java Records para transferência de dados segura entre as camadas.

## 🛠️ Tecnologias Utilizadas
* **Java 17+**
* **Spring Boot 3** (Web, Data JPA, Security)
* **PostgreSQL** (Banco de dados relacional)
* **JJWT** (Geração e validação de JSON Web Tokens)
* **Lombok** (Produtividade e redução de boilerplate)
* **Maven** (Gerenciamento de dependências)
