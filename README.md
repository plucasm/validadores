## 📋 Validador de Dados (CPF, CNPJ, E-mail e Telefone)

Um projeto Java que implementa o padrão Strategy para validar diferentes tipos de dados (CPF, CNPJ, e-mail e telefone) de forma flexível e extensível.

***

## 📌 Funcionalidades

✅ Validação de CPF (Cadastro de Pessoa Física)
✅ Validação de CNPJ (Cadastro Nacional da Pessoa Jurídica)
✅ Validação de E-mail (Formato padrão)
✅ Validação de Telefone (DDD + número)
✅ Detecção automática do tipo de dado (usando `ValidadorGeral`)

***

## 🛠️ Tecnologias e Padrões

- Java (JDK 11+)
- Padrão Strategy (para validações flexíveis)
- Expressões Regulares (Regex) (para e-mail e formatação)
  
***

## ⚙️ Como Usar

#### 1. Validando um dado específico

`ValidadorCPF validadorCPF = new ValidadorCPF();`
`boolean cpfValido = validadorCPF.validar("123.456.789-09");`
`System.out.println(cpfValido)` Retorna true ou false

#### 2. Validação automática (detecta o tipo do dado)

`ValidadorGeral validadorGeral = new ValidadorGeral();`
`String resultado1 = validadorGeral.validar("025.126.324-19");`Retorna "cpf"  
`String resultado2 = validadorGeral.validar("(11) 98765-4321");` Retorna "telefone"  
`String resultado3 = validadorGeral.validar("dado_invalido");` Retorna "Não identificado" 

***

## 📂 Estrutura do Projeto

![Estrutura do projeto] (./img/estrutura.png)
***

## 📝 Regras de Validação

|        Tipo        |                                Regras                                |
|--------------------|----------------------------------------------------------------------|
|        CPF         |11 dígitos, cálculo dos dígitos verificadores, não sequência repetida.|
| CNPJ               |14 dígitos, cálculo dos dígitos verificadores, não sequência repetida.|
|E-mail              |	Formato `usuario@dominio.extensao` (regex).                         |
|Telefone            |10 ou 11 dígitos (com DDD entre 11 e 99).                             |

***

## 🔄 Extensibilidade

Para adicionar um novo validador

1. Crie uma classe que implemente `ValidadorStrategy`
2. Adicione-a a lista em `ValidadorGeral`

***

## 📄 Licença


MIT License

