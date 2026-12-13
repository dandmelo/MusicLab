# 🎵 MusicLab

![MusicLab - Interface principal](assets/musiclab-preview.png)

**Explore o Universo Musical**

O MusicLab é uma aplicação desktop desenvolvida em Java que permite explorar tonalidades, escalas musicais e acordes de forma interativa, utilizando uma interface gráfica intuitiva e reprodução sonora.

O projeto foi desenvolvido com foco no aprendizado e na aplicação prática de conceitos de programação orientada a objetos, desenvolvimento de interfaces gráficas, manipulação de áudio e testes automatizados.

## ✨ Funcionalidades

- **Teclado musical virtual:** representação de teclas brancas e pretas em duas oitavas.
- **Seleção de tonalidade:** escolha entre diferentes notas musicais, incluindo sustenidos e bemóis.
- **Escalas musicais:** suporte a quatro tipos:
  - Maior;
  - Menor Natural;
  - Menor Harmônica;
  - Menor Melódica (forma ascendente).
- **Identificação das notas:** exibição dos nomes das notas que compõem cada escala.
- **Formação de acordes:** identificação do acorde da tônica da escala selecionada.
- **Reprodução sonora:** execução de notas e acordes utilizando MIDI.
- **Interface gráfica:** tema escuro, organização intuitiva e elementos interativos.

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java 21 | Linguagem de programação |
| JavaFX 21 | Interface gráfica |
| Maven | Gerenciamento de dependências e build |
| Java Sound MIDI | Reprodução sonora |
| JUnit 5 | Testes automatizados |
| Git e GitHub | Versionamento e hospedagem do código |

## 📂 Estrutura do Projeto

```text
MusicLab/
│
├── .mvn/
│
├── src/
│   ├── main/
│   │   ├── java/br/com/musiclab/
│   │   │   ├── App.java
│   │   │   ├── controller/
│   │   │   ├── model/
│   │   │   ├── service/
│   │   │   └── view/
│   │   │
│   │   └── resources/
│   │       └── images/
│   │
│   └── test/
│       └── java/br/com/musiclab/
│
├── .gitignore
├── pom.xml
└── README.md
```

## ⚙️ Requisitos

Para executar o projeto em ambiente de desenvolvimento:

- JDK 21 ou superior compatível;
- Apache Maven;
- Visual Studio Code ou outra IDE compatível com Java.

## ▶️ Como Executar

Clone o repositório:

```bash
git clone https://github.com/dandmelo/MusicLab.git
```

Entre na pasta do projeto:

```bash
cd MusicLab
```

Execute a aplicação:

```bash
mvn javafx:run
```

## 🧪 Testes Automatizados

O projeto utiliza JUnit 5 para validar os cálculos das escalas musicais, a identificação das notas e outras regras do modelo.

Para executar os testes:

```bash
mvn test
```

## 📦 Build

Para compilar e empacotar o projeto:

```bash
mvn package
```

O Maven gera o artefato na pasta `target/`.

## 🎼 Conceitos Musicais Aplicados

O MusicLab utiliza intervalos em semitons para calcular as escalas musicais.

| Tipo de escala | Sequência de intervalos |
|---|---|
| Maior | 2 – 2 – 1 – 2 – 2 – 2 – 1 |
| Menor Natural | 2 – 1 – 2 – 2 – 1 – 2 – 2 |
| Menor Harmônica | 2 – 1 – 2 – 2 – 1 – 3 – 1 |
| Menor Melódica | 2 – 1 – 2 – 2 – 2 – 2 – 1 |

Os valores representam a quantidade de semitons entre notas consecutivas.

## 🚀 Desenvolvimento

O MusicLab é um projeto em evolução, desenvolvido para consolidar conhecimentos em Java e explorar a integração entre programação e música.

## 👨‍💻 Autor

**Daniel Melo**

- GitHub: [@dandmelo](https://github.com/dandmelo)

---

Desenvolvido com Java ☕ e música 🎵.