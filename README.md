# Exercício 3 — Pagamentos (Padrão Adapter)

**Disciplina:** Padrões de Projetos Orientados a Objetos (PPOO) — IFPE Campus Belo Jardim  
**Atividade:** Lista de Exercícios Avaliativa II (Questão 3 — Pagamentos)  
**Dupla:** Xavier e Danniel

## Sobre a solução

O sistema adapta a interface legada `MPay` (implementada por `MpayImpl`) para a interface esperada pelo novo fornecedor `PPay` através da classe `MPayToPPayAdapter`, evitando alterações nas classes existentes do sistema e nas interfaces de terceiros.

## Como compilar e executar

```powershell
javac -d out src/*.java
java -cp out Main
```

## Documentação do uso de IA

### Prompt utilizado
> "Dessa lista, fazer apenas o terceiro exercício, que é o de Pagamentos. Com isso, quero um passo a passo para terminar a questão, em que cada passo será um commit que farei. Leia as instruções para fazer isso."

Cada etapa foi versionada em um commit separado, partindo dos arquivos base de `pagamento.zip` até o teste final com `testPPay(PPay)`.

### Ajustes e decisões técnicas sobre a solução
1. **Conversão segura entre `Short` (`MPay`) e `Integer` (`PPay`):**  
   A interface `MPay` trabalha com `Short` para o CVV, enquanto `PPay` espera `Integer`. O adapter verifica se o valor é nulo antes de chamar `intValue()` ou `shortValue()`, evitando `NullPointerException`.
2. **Concatenação e separação da data de validade (`MM/YY`):**  
   `MPay` armazena mês (`getCardExpMonth`) e ano (`getCardExpYear`) separados, enquanto `PPay` usa um único campo (`getCardExpMonthDate`). O adapter combina os dois campos na leitura e utiliza `split("/", 2)` na escrita para manter a compatibilidade bidirecional.
3. **Preservação integral de `MPay`, `MpayImpl` e `PPay`:**  
   Os arquivos extraídos de `pagamento.zip` foram mantidos sem modificações, respeitando a restrição do enunciado de não alterar código legado nem a API do fornecedor.
