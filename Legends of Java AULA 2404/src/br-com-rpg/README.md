# 🎮 Legends of Java - Sistema de RPG

## 👩‍💻 Autor(a)

Beatriz Gonçalves

---

## 📋 Descrição

Este projeto consiste no desenvolvimento de um sistema de RPG (Role-Playing Game) em Java, aplicando conceitos fundamentais de Programação Orientada a Objetos (POO).

O sistema permite criar personagens com diferentes classes, realizar batalhas, utilizar habilidades especiais, ganhar experiência e participar de torneios.

---

## 🎯 Objetivo

Aplicar na prática os seguintes conceitos:

* Classes e Objetos
* Encapsulamento
* Herança
* Polimorfismo
* Classes Abstratas
* Métodos Abstratos
* Sobrescrita de métodos
* Construtores
* ArrayList

---

## 🏗️ Estrutura do Projeto

```
src/
└── br/com/rpg/
    ├── modelo/
    │   ├── Personagem.java
    │   ├── Guerreiro.java
    │   ├── Mago.java
    │   └── Arqueiro.java
    ├── sistema/
    │   └── Arena.java
    └── principal/
        └── JogoRPG.java
```

---

## ⚙️ Funcionalidades

* ✔ Sistema de combate entre personagens
* ✔ Habilidades especiais únicas por classe
* ✔ Sistema de experiência e level up
* ✔ Gerenciamento de vida, mana e recursos
* ✔ Torneio eliminatório
* ✔ Uso de polimorfismo com ArrayList

---

## 🧙 Classes do Sistema

### 🔹 Personagem (Classe Abstrata)

Classe base que define atributos e comportamentos comuns:

* Vida, mana, ataque, defesa
* Sistema de dano e cura
* Sistema de experiência e evolução

---

### ⚔️ Guerreiro

* Alta vida e defesa
* Ataque físico forte
* Habilidade: **Investida Furiosa**

---

### 🔮 Mago

* Alto dano mágico
* Grande quantidade de mana
* Habilidade: **Meteoro Arcano**
* Método exclusivo: regeneração de mana

---

### 🏹 Arqueiro

* Ataques à distância
* Uso de flechas
* Habilidade: **Chuva de Flechas**
* Método exclusivo: recarregar flechas

---

## 🏟️ Sistema de Batalha

A classe `Arena` permite:

* Batalhas individuais entre personagens
* Torneio eliminatório
* Definição de vencedor automático

---

## ▶️ Como Executar

### 📌 Pré-requisitos

* Java JDK instalado
* VS Code ou outra IDE

---

### 📌 Passos

1. Abra o terminal na pasta do projeto

2. Acesse a pasta `src`:

```
cd src
```

3. Compile os arquivos:

```
javac br/com/rpg/modelo/*.java br/com/rpg/sistema/*.java br/com/rpg/principal/*.java
```

4. Execute o programa:

```
java br.com.rpg.principal.JogoRPG
```

---

## 🧪 Demonstração

O sistema realiza:

* Criação de personagens
* Exibição de status
* Uso de habilidades especiais
* Sistema de experiência e level up
* Batalhas individuais
* Torneio final com campeão

---

## 💡 Observações

* O projeto foi desenvolvido com foco em aprendizado de POO
* As fórmulas de dano podem ser ajustadas para balanceamento
* Novas classes de personagens podem ser facilmente adicionadas

---

## 🚀 Conclusão

Este projeto demonstra a aplicação prática dos principais conceitos de Programação Orientada a Objetos em Java, criando um sistema funcional, organizado e extensível.

---

⚔️ *Que vença o melhor personagem!*
