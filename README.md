# 🚀 Spring Event Microservice

Este microserviço é o componente central de um ecossistema de eventos, responsável pelo gerenciamento, persistência e exposição do catálogo de eventos. Desenvolvido com as melhores práticas de mercado, focado em escalabilidade, observabilidade e performance.

## 🛠️ Tecnologias e Ferramentas
* **Java 21** (Versão mais estável e performática)
* **Spring Boot 3.4.3**
* **Spring Data JPA** (Persistência de dados)
* **MySQL 8.0** (Banco de dados relacional)
* **Bean Validation** (Regras de negócio e integridade de dados)
* **Lombok** (Produtividade e código limpo)
* **Spring Actuator** (Monitoramento e Health Check)
* **SLF4J/Logback** (Logs estruturados para observabilidade)
* **Swagger/OpenAPI** (Documentação interativa da API)

## 📈 Funcionalidades Principais
- **CRUD Completo:** Gestão total de eventos.
- **Paginação e Ordenação:** Consultas otimizadas para grandes volumes de dados (Pageable).
- **Tratamento de Erros Profissional:** Implementação da RFC 7807 (Problem Details for HTTP APIs).
- **Precisão Financeira:** Uso de `BigDecimal` para evitar erros de arredondamento em preços.
- **Observabilidade:** Logs estratégicos e monitoramento de saúde do banco e disco.
