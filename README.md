# Exercício Básico de Exceções em Java

Este repositório contém um exercício simples em **Java** que demonstra o uso de **tratamento de exceções (try/catch/finally)**, sem utilizar Programação Orientada a Objetos (POO).

## 📌 Descrição do exercício

O programa:
- Solicita dois números inteiros ao usuário
- Realiza a divisão do primeiro pelo segundo
- Exibe o resultado da divisão

## ⚠️ Tratamento de exceções

O código trata os seguintes erros:

- **ArithmeticException**
    - Quando o usuário tenta dividir por zero
- **Exception**
    - Quando o usuário digita um valor que não é um número inteiro

O bloco `finally` é utilizado para:
- Fechar o `Scanner`
- Informar que o programa foi finalizado