# Exercício 01

Uma empresa de tecnologia sustentável está desenvolvendo um sistema simples para monitorar o consumo diário de energia elétrica de um equipamento industrial ao longo de um determinado período.

O sistema deverá registrar o consumo de energia (em kWh) durante vários dias e realizar alguns cálculos básicos para auxiliar na análise do consumo.

Para isso, será necessário desenvolver uma classe que armazene os valores de consumo em um array numérico e disponibilize métodos para processar essas informações.

## Requisitos do Sistema

- Crie uma classe chamada **MonitorEnergia** que possua como atributo um vetor para armazenar o consumo diário de energia.
- Construtor para inicializar o array com o tamanho informado pelo usuário da aplicação.
- Método para registrar o consumo de energia. Esse método deverá armazenar o valor de consumo no dia correspondente do vetor.
- Método para calcular e retornar a média de todos os dias registrados.
- Método para calcular e retornar a média entre dois dias informados pelo usuário.

## Exemplo de execução
- Consumo registrado no dia 1: 32.5 kWh
- Consumo registrado no dia 2: 30.1 kWh
- Consumo registrado no dia 3: 29.8 kWh
- Consumo registrado no dia 4: 33.0 kWh
- Consumo registrado no dia 5: 31.7 kWh
- Média total de consumo: 31.42 kWh
- Média entre dia 2 e dia 4: 30.96 kWh
