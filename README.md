# Desafio Técnico - Microserviços

## Descrição do Projeto
Este projeto consiste em desenvolver uma aplicação baseada em microserviços utilizando **Spring Boot** e **Spring Cloud**, aplicando conceitos de **Service Discovery**, **API Gateway** e comunicação entre serviços. O projeto utiliza boas práticas de APIs REST e persistência de dados com **H2 Database**.

O sistema simula um pequeno **sistema de gestão de pedidos** com catálogo de produtos, contemplando dois microserviços independentes:
1. **Microserviço 1 (Catálogo de Produtos)**: Permite cadastrar, listar e consultar produtos (nome, descrição, preço) com persistência em banco H2.
2. **Microserviço 2 (Simulador de Pedidos)**: Consulta produtos disponíveis e simula a criação de pedidos com base em uma lista de produtos. Não necessita de persistência.

## Arquitetura Proposta
- **API Gateway**: Ponto de entrada para todas as requisições, garantindo que todos os endpoints sejam acessados via gateway.
- **Service Discovery (Eureka)**: Gerencia os microserviços registrados, permitindo descoberta e comunicação entre eles.
- **Banco de Dados H2**: Armazena os dados do catálogo de produtos.
- **Microserviços**:
  - Microserviço 1: Porta 8100–8199
  - Microserviço 2: Porta 8200–8299
- **API Gateway**: Porta 8700–8799

## Funcionalidades
- CRUD de produtos no Microserviço 1.
- Simulação de pedidos no Microserviço 2.
- Todos os endpoints acessíveis apenas via API Gateway.
- Autenticação simplificada com Spring Security (token fixo no header `Authorization`).

## Requisitos Técnicos
- Utilizar Spring Boot em todos os serviços.
- Spring Cloud Eureka para Service Discovery.
- Spring Cloud Gateway como API Gateway.
- Boas práticas em APIs REST.
- Garantir que Microserviço 1 seja acessível via `/produtos` e Microserviço 2 via `/pedidos`.

## Tecnologias Utilizadas
- Java 17+
- Spring Boot
- Spring Cloud (Eureka, Gateway)
- H2 Database
- Spring Security (simplificado)

## Instruções de Execução
1. Iniciar o **Eureka Server** (Service Discovery).
2. Iniciar o **API Gateway**.
3. Iniciar os microserviços:
   - Microserviço 1: Porta 8100
   - Microserviço 2: Porta 8200
4. Acessar os endpoints via Gateway (porta 8700).

