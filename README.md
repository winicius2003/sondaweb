# SondaWeb

Ferramenta de auditoria web para identificar problemas de desempenho, acessibilidade e usabilidade.

## Stack

Java 21, Spring Boot e Maven.

## Estrutura

- `core`: regras e contratos de auditoria.
- `app`: API e integrações externas.

## Executar

```sh
mvn clean verify
mvn -pl app -am package
java -jar app/target/sondaweb-app-0.1.0-SNAPSHOT.jar
```

A aplicação inicial disponibiliza `/actuator/health`.

## Status

- [x] Arquitetura inicial
- [x] Contratos e primeira regra
- [ ] Navegação com Playwright
- [ ] API de auditoria
- [ ] Relatório de diagnóstico
- [ ] Agente de recomendações

[Arquitetura](docs/architecture.md) | [Segurança](docs/security.md)
