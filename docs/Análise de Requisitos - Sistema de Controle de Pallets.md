# Análise de Requisitos - Sistema de Controle de Pallets

Projeto JMS · 25/12/2026

## Objetivo do sistema

O sistema controla a quantidade, a localização, a condição e a movimentação de pallets no armazém, desde o recebimento até a expedição. Cada operação fica vinculada ao colaborador que a executou, o que permite ao administrador acompanhar a produtividade diária e rastrear o que aconteceu no estoque.

## Requisitos funcionais

Prioridade: **Alta** é indispensável para o piloto; **Média** é necessária para o uso completo.

### Acesso e usuários

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RF01 | Autenticar o usuário por matrícula e senha composta somente por números. | Alta |
| RF02 | Oferecer os perfis Administrador e Colaborador, com permissões diferentes. | Alta |
| RF03 | Permitir ao administrador cadastrar, editar e desativar usuários e redefinir senhas. | Alta |
| RF04 | Encerrar a sessão a pedido do usuário. | Alta |

### Pallets e locais

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RF05 | Registrar a quantidade de pallets por local. | Alta |
| RF06 | Controlar as áreas de recebimento, picking, pallets bons, pallets quebrados, ruas, aéreo e stage. | Alta |
| RF07 | Classificar os pallets por tipo (PBR ou foods) e condição (bom ou quebrado). | Alta |
| RF08 | Manter os pallets de foods em posições fixas na área de picking. | Média |
| RF09 | Controlar a etapa: a receber, a armazenar, armazenado, a separar, a conferir, conferido e expedido. | Alta |

### Operações

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RF10 | Registrar o recebimento e a armazenagem de pallets. | Alta |
| RF11 | Registrar a movimentação entre locais, com origem, destino e quantidade. | Alta |
| RF12 | Registrar a separação e o envio dos pallets para o stage. | Alta |
| RF13 | Registrar a conferência antes da expedição. | Alta |
| RF14 | Registrar a expedição somente de pallets já conferidos. | Alta |
| RF15 | Atualizar o saldo a cada operação e impedir saldo negativo. | Alta |
| RF16 | Corrigir lançamentos por meio de estorno, mantendo o registro original. | Média |

### Consultas e relatórios

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RF17 | Consultar o saldo por local, tipo, condição e etapa. | Alta |
| RF18 | Permitir ao administrador consultar o histórico de cada colaborador por período. | Alta |
| RF19 | Apresentar a produtividade diária por colaborador e tipo de operação. | Alta |
| RF20 | Exportar relatórios em planilha ou PDF. | Média |

## Requisitos não funcionais

### Segurança e privacidade

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RNF01 | Armazenar senhas somente como hash (BCrypt), com no mínimo 6 dígitos. | Alta |
| RNF02 | Bloquear temporariamente o acesso após 5 tentativas de senha incorretas. | Alta |
| RNF03 | Exigir autenticação e autorização em todas as operações e expirar sessões inativas. | Alta |
| RNF04 | Trafegar os dados somente por HTTPS. | Alta |
| RNF05 | Manter credenciais do banco fora do código-fonte. | Alta |
| RNF06 | Tratar os dados dos colaboradores conforme a LGPD, com finalidade informada, acesso restrito e prazo de retenção definido. | Alta |
| RNF07 | Manter trilha de auditoria com usuário, data e hora, sem edição ou exclusão pela aplicação. | Alta |

### Desempenho, disponibilidade e usabilidade

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RNF08 | Responder às operações comuns em até 2 segundos em condições normais de uso. | Média |
| RNF09 | Estar disponível durante todos os turnos de operação. | Alta |
| RNF10 | Fazer backup diário do banco e testar a restauração periodicamente. | Alta |
| RNF11 | Funcionar em celular, coletor e computador, com telas simples e botões grandes. | Média |

### Tecnologia e manutenção

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RNF12 | Usar Java 17, Spring Boot e PostgreSQL, seguindo as camadas do projeto atual. | Alta |
| RNF13 | Versionar as mudanças do banco com migrações, sem apagar dados ao reiniciar. | Alta |
| RNF14 | Ter testes automatizados para login, permissões e saldo. | Média |
| RNF15 | Documentar instalação, configuração e uso. | Média |

*Os números de RNF01, RNF02 e RNF08 são valores propostos e devem ser confirmados com a empresa.*
