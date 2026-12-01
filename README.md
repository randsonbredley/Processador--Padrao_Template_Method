# Questão 5 — Processador de Textos (Padrão Template Method)

Disciplina: Padrões de Projetos Orientados a Objetos — IFPE Campus Belo Jardim  
Atividade: Lista de Exercícios Avaliativa II (em dupla)

## Objetivo
Unificar e simplificar os dois processadores de texto fornecidos no enunciado (`TudoMaiuscula` e `TudoMinuscula`) aplicando o padrão de projeto **Template Method**, implementando os métodos deixados em branco e demonstrando o funcionamento da solução.

## Estrutura do Projeto
- `processador/ProcessadorTexto.java`: Classe abstrata que define o esqueleto do algoritmo (`final processarTexto`) e implementa as etapas compartilhadas (`extrairCaracteres` e `juntarCaracteres`), deixando `converterCaracteres` como passo variável abstrato.
- `processador/TudoMaiuscula.java`: Subclasse concreta que implementa a conversão dos caracteres para letras maiúsculas.
- `processador/TudoMinuscula.java`: Subclasse concreta que implementa a conversão dos caracteres para letras minúsculas.
- `processador/MainProcessador.java`: Classe de demonstração que executa os processadores e exibe os resultados no console.

## Prompts Utilizados com IA
1. *"Como aplicar o padrão Template Method em Java para unificar dois conversores de texto que extraem caracteres, convertem e juntam novamente?"*
2. *"Como implementar as subclasses concretas de um Template Method para converter caracteres em maiúsculo e minúsculo em Java?"*
3. *"Como testar os processadores de texto em um método main usando polimorfismo com o Template Method?"*

## Histórico de Commits e Ajustes Realizados
- **`feat: cria classe abstrata ProcessadorTexto definindo o Template Method`**
  - *Por que a sugestão da IA não serviu totalmente:* A IA inicialmente sugeriu manter métodos auxiliares `static` (como no código base da lista) ou deixar o método template sem o modificador `final`.
  - *Por que o ajuste melhora a solução:* Tornar `processarTexto(String entrada)` `final` impede que subclasses quebrem a ordem das etapas do algoritmo, e usar métodos de instância permite o polimorfismo entre superclasse e subclasses.
- **`feat: implementa subclasses TudoMaiuscula e TudoMinuscula estendendo ProcessadorTexto`**
  - *Por que a sugestão da IA não serviu totalmente:* Manter a extração e a junção de caracteres repetidas em cada subclasse geraria duplicação desnecessária.
  - *Por que o ajuste melhora a solução:* Concentra o comportamento comum em `ProcessadorTexto` e deixa em `TudoMaiuscula` e `TudoMinuscula` apenas a regra específica de conversão de cada caractere.
- **`feat: adiciona classe MainProcessador para demonstrar o uso do Template Method`**
  - *Por que a sugestão da IA não serviu totalmente:* Testar apenas uma conversão ou usar tipos concretos diretamente esconderia o benefício do polimorfismo sobre a abstração.
  - *Por que o ajuste melhora a solução:* Demonstra claramente a execução do mesmo fluxo para maiúsculas e minúsculas a partir de referências do tipo `ProcessadorTexto`.
