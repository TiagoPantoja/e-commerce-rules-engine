# E-commerce Rules Engine

**Motor de Regras Dinâmicas** desenvolvido para um E-commerce. Ele permite que decisões de negócio sejam alteradas em tempo real sem a necessidade de novos deploys.

## Problema real resolvido
Em e-commerces, as regras de preço mudam conforme campanhas de marketing ou estoque. Codificar essas regras em blocos `if/else` torna o sistema rígido. Este projeto separa o **fluxo da aplicação** da **lógica de negócio**, utilizando um motor de regras especializado.

## Decisões Arquiteturais

O projeto segue a **Clean Architecture** para garantir total desacoplamento:
- **Domain:** Modelos puros e contratos.
- **Application:** Casos de uso que orquestram a execução do motor e persistência.
- **Infrastructure:** Adaptores para tecnologias externas (Drools, AWS SQS, PostgreSQL, Redis).

### Diferenciais Técnicos
* **Motor Drools:** Lógica de desconto escrita em arquivos `.drl`, permitindo atualizações dinâmicas.
* **Arquitetura Orientada a Eventos:** Integração com **AWS SQS** para reagir a atualizações de carrinho em tempo real.
* **Cache Híbrido:** Implementação de **Caffeine** para memória local e **Redis** para estado compartilhado.
* **Persistência & Auditoria:** Armazenamento de cada execução de regra para rastreabilidade.
--------

## Stack do Projeto
* **Linguagem:** Kotlin / Java 21
* **Framework:** Spring Boot 3.x
* **Motor de Regras:** Drools (KIE Project)
* **Mensageria:** AWS SQS
* **Banco de Dados:** PostgreSQL
* **Cache:** Caffeine & Redis
* **Container:** Docker & Docker Compose

## Como Rodar o Projeto
**1. Subir a Infra:**
Na raiz do projeto, execute:
```bash
docker-compose up -d
```

**2. Executar a Aplicação:**
```bash
./gradlew bootRun
```

## Testes Unitários e de Integração
Execute os testes com:
```bash
./gradlew test
```

## Testando os Endpoints
**1. Calcular Desconto (POST)**
Endpoint: `http://localhost:8080/api/v1/rules/calculate`
```json
{
  "userId": "user_01",
  "cartId": "cart_99",
  "cartTotal": 1200.00,
  "userTags": ["GOLD"],
  "items": [
    {
      "productId": "P1",
      "category": "ELECTRONICS",
      "price": 1200.00,
      "quantity": 1
    }
  ]
}
```

**2. Consultar Histórico (GET)**
Quais regras foram aplicadas a um carrinho específico. `GET: http://localhost:8080/api/v1/rules/history/{cartId}`

**3. Recarregar Regras (POST)**
Força a recarga das regras do motor. `POST: http://localhost:8080/api/v1/rules/reload`
