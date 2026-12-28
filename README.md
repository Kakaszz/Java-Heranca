# Java-Heranca

Projeto acadêmico em Java que demonstra o conceito de **herança** com as classes `Pessoa` e `Aluno`.

## Conceitos aplicados

- **Herança:** `Aluno` estende `Pessoa`
- **Reaproveitamento com `super`:** `Aluno` usa o construtor e o método de impressão de `Pessoa`
- **Encapsulamento:** os atributos são `private`
- **Construtores:** um padrão (sem parâmetros) e um completo em cada classe

## Estrutura

```
src/uscs/
├── Pessoa.java       # Superclasse com nome e idade
├── Aluno.java        # Subclasse que acrescenta a matrícula
└── TestaAluno.java   # Classe principal (main)
```

## Como executar

**Pelo NetBeans:** abra a pasta do projeto em *File > Open Project*, clique com o botão direito em `TestaAluno.java` e escolha *Run File*.

**Pelo terminal** (com o JDK instalado), na pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/uscs/*.java
java -cp out uscs.TestaAluno
```

## Saída

```
Nome: Ana Souza
Idade: 31
Matricula: 1234
Nome: Bia Nunes
Idade: 25
Matricula: 5678
Nome: Paulo Santoa
Idade: 45
Matricula: 9876
```

## Autor

[Kakaszz](https://github.com/Kakaszz)