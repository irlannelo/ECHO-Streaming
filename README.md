# ECHO Streaming — Sistema de Streaming de Áudio

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/Paradigma-POO-blue)
![Interface](https://img.shields.io/badge/Interface-Terminal-lightgrey)
![Projeto](https://img.shields.io/badge/Projeto-Acadêmico-green)

## Sobre o projeto

O **ECHO Streaming** é um sistema desenvolvido em Java que simula o funcionamento de uma plataforma de streaming de áudio, permitindo gerenciar usuários, músicas, podcasts, audiolivros, playlists e históricos de reprodução.

O projeto foi desenvolvido como atividade acadêmica da disciplina de Programação Orientada a Objetos (POO), com o objetivo de aplicar conceitos de orientação a objetos na resolução de um problema prático.

A interação acontece por meio de um menu no terminal. A reprodução de mídias é simulada, sem transmissão ou execução de arquivos de áudio reais.

## Funcionalidades

- Cadastro, consulta e remoção de usuários e mídias.
- Catálogo de músicas, podcasts e audiolivros.
- Busca de mídias por título, sem distinção entre maiúsculas e minúsculas.
- Criação, listagem e remoção de playlists.
- Adição e remoção de mídias nas playlists.
- Gerenciamento de planos Grátis e Premium.
- Simulação de reprodução e registro do histórico individual.
- Cálculo de royalties por reprodução e relatório por usuário e total.
- Validação de entradas e prevenção de cadastros duplicados.

## Regras de negócio

| Plano | Limite de mídias por playlist |
| --- | --- |
| Grátis | 10 |
| Premium | Sem limite definido no código |

A mudança do plano Premium para o Grátis é bloqueada quando alguma playlist contém mais de 10 mídias. Ao remover uma mídia do catálogo, ela também é removida das playlists, mas seu histórico de reprodução é preservado.

### Cálculo de royalties

| Tipo de mídia | Valor por reprodução |
| --- | --- |
| Música | R$ 0,005 |
| Podcast | R$ 0,02 × duração em minutos |
| Audiolivro | R$ 0,03 × duração em minutos |

Os valores são regras internas da simulação, não tarifas reais de serviços de streaming.

## Conceitos de POO aplicados

| Conceito | Aplicação no projeto |
| --- | --- |
| Encapsulamento | Atributos privados, getters, setters e validações. |
| Herança | `Musica`, `Podcast` e `Audiolivro` herdam de `Midia`. |
| Polimorfismo | Cada tipo de mídia implementa seu próprio cálculo de royalties. |
| Sobrescrita | Métodos `calcularRoyalty()` e `toString()` redefinidos nas subclasses. |
| Sobrecarga | Construtores da classe `Usuario`. |
| Agregação | Playlists recebem mídias existentes no catálogo. |
| Composição | Cada usuário possui seu próprio objeto `Historico`. |
| Coleções | Uso de `List` e `ArrayList` para armazenar objetos. |
| Tratamento de exceções | Uso de `IllegalArgumentException` e `try/catch`. |

## Estrutura do projeto

```text
src/
├── app/
│   ├── Main.java
│   └── Menu.java
├── model/
│   ├── Midia.java
│   ├── Musica.java
│   ├── Podcast.java
│   ├── Audiolivro.java
│   ├── Usuario.java
│   ├── Playlist.java
│   └── Historico.java
└── service/
    └── Streaming.java
```

- `app`: inicialização do sistema e interação com o usuário.
- `model`: entidades e regras de negócio.
- `service`: gerenciamento do catálogo, usuários e relatórios.

## Como executar

### Pré-requisitos

- JDK 21 (versão configurada no projeto) ou compatível.
- IntelliJ IDEA ou terminal com Java configurado.

### Pelo IntelliJ IDEA

1. Baixe ou clone o repositório.
2. Abra a pasta do projeto no IntelliJ IDEA.
3. Configure o JDK 21, se necessário.
4. Execute a classe `src/app/Main.java`.

### Pelo terminal

Na raiz do projeto, onde está a pasta `src`, execute:

```bash
javac -encoding UTF-8 -d out -sourcepath src src/app/Main.java
java -cp out app.Main
```

## Interface do sistema

```text
========= ECHO STREAMING =========
1 - Cadastrar usuario
2 - Cadastrar midia
3 - Catalogo
4 - Buscar por titulo
5 - Criar playlist
6 - Adicionar midia a playlist
7 - Minhas playlists
8 - Reproduzir midia
9 - Historico
10 - Alterar plano
11 - Royalties
12 - Remover midia do catalogo
13 - Remover midia da playlist
14 - Listar usuarios
15 - Remover playlist
16 - Remover usuario
0 - Sair
```

## Tecnologias utilizadas

- Java
- Java Collections Framework
- IntelliJ IDEA

## Possíveis melhorias

- [ ] Persistência de dados em arquivos ou banco de dados.
- [ ] Interface gráfica.
- [ ] Autenticação de usuários.
- [ ] Reprodução real de arquivos de áudio.
- [ ] Testes automatizados.

Atualmente, os dados são armazenados em memória e são perdidos ao encerrar a aplicação.

## Autor

**Francisco Irlan** — estudante de Análise e Desenvolvimento de Sistemas (ADS).

Projeto acadêmico de Programação Orientada a Objetos.
