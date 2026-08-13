# Annalyn's Infiltration in Java

🔗 [Repository on GitHub](https://github.com/lcortes89/Kata_Annalyns_Infiltration)

Kata implementing the quest decision logic for an RPG game: given the awake/asleep state of a knight, an archer and a prisoner, it determines which actions Annalyn can take to rescue her best friend, optionally with her pet dog by her side. Unit tests written with parameterized JUnit 5 tests, code style verified with Checkstyle and coverage measured with JaCoCo.

[![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/technologies/downloads/) [![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/) [![JUnit5](https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white)](https://junit.org/junit5/) [![Hamcrest](https://img.shields.io/badge/matchers-Hamcrest-6E4C13)](https://hamcrest.org/JavaHamcrest/) [![Checkstyle](https://img.shields.io/badge/style-Checkstyle-4D7A97)](https://checkstyle.sourceforge.io/) [![JaCoCo](https://img.shields.io/badge/coverage-JaCoCo-D2232A)](https://www.jacoco.org/jacoco/)

<a id="index"></a>

# 📑 Index

- [📖 Description](#description)
- [🚀 Demo](#demo)
- [✨ Features](#features)
- [🛠 Technologies](#technologies)
- [⚙ Installation](#installation)
- [▶ Usage](#usage)
- [🧪 Testing and coverage](#testing)
- [📂 Project structure](#structure)
- [👩‍💻 Author](#author)

<a id="description"></a>

## Description

`AnnalynsInfiltration` is a utility class with four static methods, each one deciding whether an action is possible based on the state of the characters found in the forest camp: `canFastAttack`, `canSpy`, `canSignalPrisoner` and `canFreePrisoner`. All the logic is pure boolean algebra — no classes to instantiate, no shared state, just inputs and outputs.

[↑ Index](#index) • [Demo →](#demo)

<a id="demo"></a>

## Demo

```java
boolean knightIsAwake = false;
boolean archerIsAwake = false;
boolean prisonerIsAwake = true;
boolean petDogIsPresent = true;

AnnalynsInfiltration.canFastAttack(knightIsAwake);

AnnalynsInfiltration.canFreePrisoner(knightIsAwake, archerIsAwake, prisonerIsAwake, petDogIsPresent);
```

[← Description](#description) • [↑ Index](#index) • [Features →](#features)

<a id="features"></a>

## Features

- `canFastAttack`: a fast attack is only possible while the knight is sleeping.
- `canSpy`: the camp can be spied on as long as at least one of the three characters is awake.
- `canSignalPrisoner`: the prisoner can be signalled with bird calls if they're awake and the archer is asleep.
- `canFreePrisoner`: rescuing the prisoner works in one of two ways — with the dog present, only the archer needs to be asleep (the knight fears the dog); without the dog, the knight and archer must both be asleep and the prisoner must be awake.
- 31 unit tests (JUnit 5 `@ParameterizedTest` + `@CsvSource`) covering every relevant combination of character states.
- Code style enforced with Checkstyle (`com.github.ngeor:checkstyle-rules`) — 0 violations.

[← Demo](#demo) • [↑ Index](#index) • [Technologies →](#technologies)

<a id="technologies"></a>

## Technologies

- <img src="https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white" alt="Java 21" align="middle"> — Programming language used for the project
- <img src="https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven" align="middle"> — Dependency management and build tool
- <img src="https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white" alt="JUnit 5" align="middle"> — Unit testing framework, with `@ParameterizedTest` for data-driven tests
- <img src="https://img.shields.io/badge/matchers-Hamcrest-6E4C13" alt="Hamcrest" align="middle"> — Matcher library for readable assertions
- <img src="https://img.shields.io/badge/style-Checkstyle-4D7A97" alt="Checkstyle" align="middle"> — Static code style verification
- <img src="https://img.shields.io/badge/coverage-JaCoCo-D2232A" alt="JaCoCo" align="middle"> — Test coverage measurement
- <img src="https://img.shields.io/badge/Visual%20Studio%20Code-007ACC?logo=visualstudiocode&logoColor=white" alt="VS Code" align="middle"> — Editor used to develop and manage the project
- <img src="https://img.shields.io/badge/Markdown-000000?logo=markdown&logoColor=white" alt="Markdown" align="middle"> — Markup language for the README
- <img src="https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white" alt="Git" align="middle"> <img src="https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white" alt="GitHub" align="middle"> — Version control and project hosting

[← Features](#features) • [↑ Index](#index) • [Installation →](#installation)

<a id="installation"></a>

## Installation

```bash
git clone https://github.com/lcortes89/Kata_Annalyns_Infiltration.git
cd Kata-Annalyns-Infiltration
```

[← Technologies](#technologies) • [↑ Index](#index) • [Usage →](#usage)

<a id="usage"></a>

## Usage

```java
boolean knightIsAwake = true;
boolean archerIsAwake = false;
boolean prisonerIsAwake = true;

AnnalynsInfiltration.canSpy(knightIsAwake, archerIsAwake, prisonerIsAwake);
// true, the knight and the prisoner are awake

AnnalynsInfiltration.canSignalPrisoner(archerIsAwake, prisonerIsAwake);
// true, the prisoner is awake and the archer is asleep
```

[← Installation](#installation) • [↑ Index](#index) • [Testing and coverage →](#testing)

<a id="testing"></a>

## Testing and coverage

```bash
mvn clean test
```

31 tests were written in `AnnalynsInfiltrationTest` (parameterized) and `AppTest`: 2 cases for `canFastAttack`, 8 for `canSpy`, 4 for `canSignalPrisoner` and 16 for `canFreePrisoner`, covering every combination of character states that changes the outcome. Checkstyle runs on every build and currently reports 0 violations.

> **Note:** JaCoCo is configured in `pom.xml` to generate a coverage report and enforce a minimum threshold, but the bundled JaCoCo 0.8.4 is not compatible with Java 21 bytecode, so the HTML report currently analyzes 0 classes. The build still passes because the threshold is set to 0% while this gets sorted out — bumping the JaCoCo version is a pending follow-up.

![Tests in VSCode](docs/img/test.png)

[← Usage](#usage) • [↑ Index](#index) • [Project structure →](#structure)

<a id="structure"></a>

## Project structure

```
KATA-ANNALYNS-INFILTRATION
├── docs/
│   └── img/
│       └── testing.png
├── src/
│   ├── main/java/org/factoriaf5/infiltration/
│   │   ├── AnnalynsInfiltration.java
│   │   └── App.java
│   └── test/java/org/factoriaf5/infiltration/
│       ├── AnnalynsInfiltrationTest.java
│       └── AppTest.java
├── pom.xml
└── README.md
```

[← Testing and coverage](#testing) • [↑ Index](#index) • [Author →](#author)

<a id="author"></a>

## Author

**[Luisa Cortés](https://github.com/lcortes89)**

[← Project structure](#structure) • [↑ Index](#index)