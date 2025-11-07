# Crypto Backend

Projeto simples em Spring Boot para gerenciar informações de criptomoedas e exchanges.

## Funcionalidades

- Criar e listar criptomoedas
- Criar e listar exchanges
- Banco de dados em memória H2 para testes
- Pronto para deploy em AWS ou outro serviço

## Endpoints

- `GET /api/cryptos` - listar criptomoedas
- `POST /api/cryptos` - adicionar nova criptomoeda
- `GET /api/exchanges` - listar exchanges
- `POST /api/exchanges` - adicionar nova exchange
# Minha Aplicação de Criptomoedas

Este projeto é um backend Spring Boot que consome a API pública da CoinGecko para listar as 10 principais criptomoedas do mercado.

## Tecnologias

- Java 17
- Spring Boot 3
- Maven
- API CoinGecko

## Como rodar

1. Clonar o projeto
2. Abrir no VSCode ou IDE
3. Rodar: `mvn spring-boot:run`
4. Acessar: [http://localhost:8080/cryptoCoins](http://localhost:8080/cryptoCoins)
