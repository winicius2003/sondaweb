# Arquitetura

Monólito modular para manter as regras independentes da API e do navegador.

```mermaid
flowchart LR
    API[API REST] --> UC[AuditEngine]
    UC --> PORT[PageCollector]
    B[Playwright adapter] -. implements .-> PORT
    UC --> RULE[AuditRule]
    UC --> REPORT[AuditReport]
    REPORT --> AI[Agente de recomendações]
```

O diagrama representa o fluxo previsto; a coleta real, a API de auditoria e a IA ainda não foram implementadas.

## Módulos

| Módulo | Responsabilidade |
| --- | --- |
| core | Modelo, regras e orquestração de auditoria. |
| app | Inicialização, API e adaptadores externos. |

## Decisões

- O core não depende de Spring ou Playwright.
- Cada regra recebe evidências da página e retorna seus achados.
- A IA interpreta os achados, mas não altera os resultados das regras.
- A primeira versão será local e sem persistência.

## API prevista

| Método | Rota | Função |
| --- | --- | --- |
| POST | /api/v1/audits | Solicitar análise. |
| GET | /api/v1/audits/{id} | Consultar resultado. |

## Próxima entrega

Implementar a coleta de uma página pública em Chromium com limites de navegação e tempo.
