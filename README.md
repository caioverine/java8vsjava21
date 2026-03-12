# Java 8 vs Java 21 - Projeto Educacional

Demonstração completa das evoluções do Java de 2014 até 2023.

## Principais Features

- ✅ Pattern Matching avançado
- ✅ Records para dados imutáveis
- ✅ Sealed Classes para type safety
- ✅ Virtual Threads para concorrência em larga escala
- ✅ String Templates (preview)
- ✅ Spring Boot 3.2 com Java 21

## Como Executar

```bash
mvn clean compile
mvn test
mvn spring-boot:run
```

## Endpoints

- GET `/api/v1/health` - Verifica se a API está rodando
- GET `/api/v1/pattern-matching` - Demonstra Pattern Matching
- GET `/api/v1/virtual-threads` - Testa Virtual Threads

## Tecnologias

- Java 21 LTS
- Spring Boot 3.2.6
- Maven 3.8+
- H2 Database
