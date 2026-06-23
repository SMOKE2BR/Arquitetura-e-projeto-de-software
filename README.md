🍔 Sistema de Gerenciamento de Hamburgueria – Java
📌 Descrição do Projeto

Este projeto foi desenvolvido como atividade acadêmica da disciplina de Engenharia de Software, com o objetivo de aplicar, de forma integrada, diversos Padrões de Projeto (Design Patterns – GoF) em um único sistema.

O sistema simula o funcionamento de uma hamburgueria, permitindo operações relacionadas à criação de pedidos, montagem de hambúrgueres, processamento de pagamentos, gerenciamento de estados do pedido, comunicação entre setores e acompanhamento da entrega.

Além da implementação funcional, o foco principal do trabalho foi demonstrar boas práticas de arquitetura orientada a objetos, promovendo:

Baixo acoplamento;
Alta coesão;
Extensibilidade;
Reutilização de código;
Separação de responsabilidades.

Importante: Os diagramas UML fornecidos foram tratados como contrato arquitetural do sistema, sendo seguidos como base estrutural para implementação.

🎯 Objetivos
Desenvolver uma aplicação orientada a objetos em Java;
Aplicar múltiplos padrões de projeto de forma integrada;
Demonstrar separação de responsabilidades;
Construir uma arquitetura extensível e manutenível;
Consolidar conceitos vistos em sala de aula.
🛠 Tecnologias Utilizadas
Java
IntelliJ IDEA
Paradigma Orientado a Objetos
UML (Unified Modeling Language)
📐 Arquitetura do Sistema

O sistema foi estruturado utilizando quatro categorias principais de padrões:

1. Padrões Criacionais

Responsáveis pela criação dos objetos.

Implementados:

Singleton
Abstract Factory
Builder
Prototype
Exemplo de aplicação:
Construção personalizada de hambúrgueres;
Criação de ingredientes;
Centralização de configurações do sistema.
2. Padrões Estruturais

Responsáveis pela organização das relações entre objetos.

Implementados:

Bridge
Adapter
Decorator
Composite
Facade
Proxy
Flyweight
Exemplo de aplicação:
Integração com gateway externo de pagamento;
Adição dinâmica de ingredientes;
Controle centralizado do fluxo do pedido.
3. Padrões Comportamentais

Responsáveis pela comunicação entre objetos.

Implementados:

Observer
State
Chain of Responsibility
Command
Mediator
Memento
Interpreter
Exemplo de aplicação:
Atualização automática dos envolvidos;
Controle de estados do pedido;
Aplicação de descontos;
Histórico e restauração.Adiciona trabalhos e atividades do setimo trimestre# Arquitetura-e-projeto-de-software


📂 Estrutura do Projeto
src/
│
├── config/
│   └── ConfigManager
│
├── factory/
│
├── builder/
│
├── bridge/
│
├── prototype/
│
├── adapter/
│
├── decorator/
│
├── facade/
│
├── proxy/
│
├── observer/
│
├── state/
│
├── command/
│
├── mediator/
│
├── memento/
│
├── interpreter/
│
├── dto/
│
├── service/
│
└── main/

🔄 Fluxo Principal do Sistema
Cliente
 ↓
Facade
 ↓
Criação do Pedido
 ↓
Builder + Abstract Factory
 ↓
Aplicação de Ingredientes (Decorator)
 ↓
Pagamento (Adapter + Proxy)
 ↓
Mudança de Estado (State)
 ↓
Notificações (Observer)
 ↓
Entrega (Bridge)

🍔 Funcionalidades Implementadas
Gestão de Pedidos
Criar pedido;
Consultar pedido;
Cancelar pedido;
Rastrear entrega.
Montagem de Hambúrguer
Escolha de pão;
Escolha de carne;
Molhos;
Ingredientes extras.
Pagamentos
Integração com sistema externo;
Controle via Proxy.
Comunicação Interna
Cozinha;
Caixa;
Entrega.
Histórico
Salvar estado;
Restaurar pedido.

📚 Relação entre Padrões Aplicados
| Padrão           | Objetivo                            |
| ---------------- | ----------------------------------- |
| Singleton        | Configuração global                 |
| Abstract Factory | Criação de famílias de ingredientes |
| Builder          | Construção do hambúrguer            |
| Bridge           | Separação entre pedido e entrega    |
| Prototype        | Clonagem de hambúrguer              |
| Flyweight        | Compartilhamento de ingredientes    |
| Adapter          | Integração externa                  |
| Decorator        | Ingredientes extras                 |
| Composite        | Agrupamento de itens                |
| Facade           | Entrada única                       |
| Proxy            | Controle de pagamento               |
| Observer         | Notificações                        |
| State            | Estados do pedido                   |
| Chain            | Aplicação de descontos              |
| Command          | Operações do pedido                 |
| Mediator         | Comunicação interna                 |
| Memento          | Histórico                           |
| Interpreter      | Regras de desconto                  |

▶️ Como Executar
Pré-requisitos
Java JDK 17+
IntelliJ IDEA

Passos
git clone <repositorio>

cd hamburgueria

abrir no IntelliJ

executar Main.java

🧪 Exemplo de Execução
[Pedido Criado]

Hambúrguer:
- Pão Brioche
- Carne Bovina
- Queijo Extra
- Molho Especial

Pagamento aprovado.

Status:
Pendente
→ Preparando
→ Pronto
→ Entregue


***DIAGRAMA DE CLASSES***
<img width="1536" height="1024" alt="Diagrama definitivo" src="https://github.com/user-attachments/assets/814f6f4d-a8bd-4ea8-8819-123e2c3c627d" />


***DIAGRAMA DE ESTADOS***
<img width="1536" height="1024" alt="Copilot_20260622_193206" src="https://github.com/user-attachments/assets/9f97c471-d608-43d7-b8ac-0358a08bfd00" />

