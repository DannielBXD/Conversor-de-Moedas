# Conversor de Moedas --- Java + ExchangeRate API

Este projeto é um conversor de moedas simples feito em **Java**,
utilizando a **ExchangeRate API** para obter taxas de câmbio em tempo
real.

------------------------------------------------------------------------

## ✨ Funcionalidades

-   Conversão entre várias moedas:
    -   BRL → USD
    -   USD → BRL
    -   EUR → USD
    -   USD → EUR
    -   ARS → USD
    -   USD → ARS
-   O usuário escolhe:
    -   a conversão desejada
    -   o valor a ser convertido
-   Validação de entrada
-   Uso do endpoint **pair** da ExchangeRate API
-   Desserialização de JSON com **Gson**
-   Menu de navegação no console

------------------------------------------------------------------------

## 📂 Estrutura do Projeto

    src/
     └── br/projeto/
          ├── ConversorMoedas.java        # Menu e lógica do usuário
          ├── ExchangeService/
          │       └── ExchangeService.java   # Requisições HTTP para API
          └── ConvertResponse/
                  └── ConvertResponse.java    # Modelo de resposta JSON

------------------------------------------------------------------------

## 🔧 Tecnologias Utilizadas

-   Java 17+
-   Maven
-   HttpClient (Java)
-   Gson
-   ExchangeRate API

------------------------------------------------------------------------

## 🔑 Configuração da API

Edite o arquivo:

    ExchangeService.java

E coloque sua própria API KEY:

``` java
private static String API_KEY = "SUA_API_KEY_AQUI";
```

------------------------------------------------------------------------

## ▶️ Executando o Projeto

1.  Compile com Maven ou no IntelliJ
2.  Rode a classe:

```{=html}
<!-- -->
```
    ConversorMoedas

3.  Escolha a moeda e o valor
4.  Veja o resultado da conversão

------------------------------------------------------------------------

## 📝 Exemplo de Uso

    1) BRL -> USD
    2) USD -> BRL
    ...

    Escolha: 1
    Digite o valor: 100

    Taxa: 0.1858
    Resultado: 18.5800 USD

------------------------------------------------------------------------

## 📌 Observações

-   Certifique-se de estar conectado à internet para realizar a
    conversão.
-   Caso a API retorne erro, a aplicação exibirá uma mensagem adequada.

