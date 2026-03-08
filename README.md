# 🛠️ Oficina API - Gestão de Ordens de Serviço

Esta é uma API RESTful completa para o gerenciamento de uma oficina mecânica. O sistema permite controlar clientes, veículos, mecânicos e serviços, além de gerar Ordens de Serviço com cálculo automatizado de valores.

## 🚀 Tecnologias Utilizadas
* **Java 17**
* **Spring Boot 3**
* **Spring Data JPA** (Persistência de dados)
* **H2 Database** (Banco de dados em memória para testes)
* **Bean Validation** (Validação de dados de entrada)
* **Maven** (Gerenciador de dependências)

## 🏗️ Arquitetura e Diferenciais Técnicos
O projeto foi construído seguindo as melhores práticas de mercado:
- **Camadas:** Controller, Service, Repository e Domain.
- **Padrão DTO:** Implementação de Data Transfer Objects para segurança e respostas JSON personalizadas (Input simples por ID e Output rico com objetos detalhados).
- **Tratamento de Exceções:** Handler global para erros personalizados (ex: ObjectNotFoundException).
- **Carga Automática:** Configuração de perfil de teste para população automática do banco de dados ao iniciar.

## ⚙️ Como executar
* Clone o repositório.

* Certifique-se de ter o Maven instalado.

* Execute o comando: mvn spring-boot:run

* Acesse o console do H2 em: localhost:8080/h2-console
