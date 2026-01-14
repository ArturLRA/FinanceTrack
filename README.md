# FinanceTrack - Gestão de Ativos Financeiros

> **⚠️ Nota de Estudo:** Este projeto foi desenvolvido como um exercício prático para consolidar fundamentos de Programação Orientada a Objetos (POO) em Java. Ele faz parte de um cronograma pessoal de estudos focado na minha melhora como programador e profissional.

## 🎯 Sobre o Projeto
O **FinanceTrack** é um sistema de linha de comando (CLI) com o objetivo de gerenciar carteiras de investimentos. O projeto é simples e tem o intuito de aprimorar minhas habilidades técnicas na linguagem Java.



## 🛠️ Tecnologias e Conceitos Aplicados
* **Java 17+**: Linguagem base do projeto.
* **BigDecimal**: Implementado em todos os valores monetários para evitar imprecisões de arredondamento de tipos primitivos (double/float).
* **Pilares da POO Treinados**:
    * **Abstração**: Criação da classe base `Ativo` como modelo para todos os investimentos.
    * **Herança**: Especialização das classes `Acao` e `CriptoMoeda`.
    * **Polimorfismo**: Tratamento unificado de diferentes ativos dentro de coleções (`List`).
    * **Interfaces**: Uso da interface `Tributavel` para padronizar contratos de cálculo de impostos.
* **Encapsulamento**: Uso rigoroso de modificadores de acesso e métodos assessores.

## 🏗️ Estrutura do Projeto
A organização dos pacotes segue padrões de separação de responsabilidades:
* `br.com.financetrack.modelo`: Contém as entidades de dados e contratos.
* `br.com.financetrack.servico`: Contém a lógica de processamento da carteira.
* `br.com.financetrack.Principal`: Classe de entrada com interface via Scanner.

## 🚀 Como Executar
1. Certifique-se de ter o JDK 17 ou superior instalado.
2. Clone o repositório:
   ```bash
   git clone [https://github.com/seu-usuario/nome-do-repositorio.git](https://github.com/seu-usuario/nome-do-repositorio.git)
3. Compile e execute o projeto através da sua IDE de preferência ou via terminal:
    ```bash
    javac br/com/financetrack/Principal.java
    java br.com.financetrack.Principal