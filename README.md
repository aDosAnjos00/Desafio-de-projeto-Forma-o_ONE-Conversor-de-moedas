# 💱 Conversor de Moedas em Java

Projeto de um **conversor de moedas** desenvolvido em **Java**, que utiliza uma **API externa de taxas de câmbio** para realizar conversões entre diferentes moedas de forma dinâmica e atualizada.

---

## 🚀 Funcionalidades

- Conversão entre moedas internacionais
- Consumo de API REST
- Tratamento de moedas inválidas
- Tratamento de erros da API
- Execução via terminal

---

## 🛠️ Tecnologias Utilizadas

- Java 21
- Maven
- Gson
- ExchangeRate API
- IntelliJ IDEA

---

## 📂 Estrutura do Projeto

```text
src/
 └── br.com.conversor
     ├── app        → Classe principal (Main)
     ├── service    → Regras de negócio e consumo da API
     ├── model      → Modelos de dados (JSON)
     ├── exception  → Exceções personalizadas
     └── util       → Configurações e constantes
```

Como Executar o Projeto
Pré-requisitos

Java 21 ou superior

Maven instalado

Passos
```
git clone https://github.com/seu-usuario/conversor-moedas-java.git

cd conversor-moedas-java

mvn clean install

mvn exec:java
```

💻 Exemplo de Uso
```
Digite a moeda de origem: BRL
Digite a moeda de destino: EUR
Digite o valor: 100

Resultado: 100 BRL = 15,97 EUR
```

🧪 Exemplo de Código

Trecho responsável pela conversão:
```
double rate = exchangeRateService.getRate("USD", "BRL");
double convertedValue = value * rate;
```
❌ Tratamento de Erros

O sistema trata os seguintes cenários:
```
Moeda inválida (código inexistente)

Falha de comunicação com a API

Respostas inesperadas da API
```
Exemplo de erro exibido:
```
Erro: Moeda informada inválida.
```
📌 Observações

As moedas devem ser informadas no padrão ISO 4217

Exemplos de moedas válidas:
```
USD (Dólar Americano)

BRL (Real Brasileiro)

EUR (Euro)

JPY (Iene Japonês)

CNY (Yuan Chinês)
```
👤 Autor

Desenvolvido por Alisson Dos Anjos De Jesus
Curso: Bacharelado em Engenharia de Software








