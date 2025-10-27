# Atividade 1 - Aplicação Java Swing

## Relatório de Aula Prática - Programação Orientada a Objetos II

**Aluno:** RHAFAEL DA COSTA MARTINS – RA: 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

**Unidade:** U1 - Programação orientada a eventos com interfaces gráficas e banco de dados relacional  
**Aula:** A1 - Desenvolvimento de interfaces gráficas na linguagem Java

## 📋 Descrição

Este projeto implementa uma aplicação gráfica utilizando Java Swing com os seguintes componentes:
- **JComboBox**: Exibe uma lista de opções predefinidas
- **JCheckBox**: Permite marcar ou desmarcar uma opção
- **JTextField**: Campo para entrada de texto
- **Botão "Salvar"**: Sem funcionalidade implementada
- **Botão "Sair"**: Sem funcionalidade implementada

## 🎯 Objetivos

Criar uma aplicação gráfica utilizando Java Swing que contenha:
1. Uma JComboBox: Exibirá uma lista de opções predefinidas
2. Um JCheckBox: Permite marcar ou desmarcar uma opção
3. Um JTextField: Para entrada de texto
4. Dois botões (Salvar e Sair) sem funcionalidade implementada

## 🏗️ Estrutura do Projeto

```
atividade1/
├── .gitignore
├── build.gradle
├── settings.gradle
├── README.md
└── src/
    └── main/
        └── java/
            └── InterfaceGrafica.java
```

## 🔧 Tecnologias Utilizadas

- **Java** 11+
- **Java Swing** (javax.swing)
- **Gradle** 4.4+

## 📦 Pré-requisitos

- JDK 11 ou superior instalado
- Gradle instalado (opcional, para build automatizado)

## 🚀 Como Executar

### Opção 1: Usando Gradle

```bash
gradle run
```

### Opção 2: Compilação Manual

```bash
# Navegar até o diretório fonte
cd src/main/java

# Compilar
javac InterfaceGrafica.java

# Executar
java InterfaceGrafica
```

## ✅ Checklist de Implementação

- [x] Criar uma classe principal que estenda JFrame
- [x] Configurar o layout como FlowLayout
- [x] Adicionar um JComboBox com ao menos três opções
- [x] Adicionar um JCheckBox
- [x] Adicionar um JTextField com tamanho adequado
- [x] Adicionar dois botões sem implementações de ActionListener

## 📊 Resultados Esperados

- [x] Uma janela de 400x200 pixels é exibida
- [x] Os componentes são organizados horizontalmente em uma única linha
- [x] O JComboBox exibe as opções predefinidas
- [x] O JCheckBox é exibido desmarcado por padrão
- [x] O JTextField permite entrada de texto
- [x] Os botões Salvar e Sair são exibidos, mas sem funcionalidade

## 📝 Procedimentos Implementados

1. ✅ Configurado um projeto Java com Gradle
2. ✅ Criada a classe principal `InterfaceGrafica` que estende JFrame
3. ✅ Utilizado o pacote javax.swing para implementar os componentes
4. ✅ Configurado o layout como FlowLayout para alinhar os componentes horizontalmente
5. ✅ Criados e adicionados todos os componentes à janela principal
6. ✅ Programa compila e executa corretamente

## 👤 Autoria

**Aluno:** RHAFAEL DA COSTA MARTINS  
**RA:** 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Disciplina:** Programação Orientada a Objetos II  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

Desenvolvido como parte das atividades acadêmicas da disciplina de Programação Orientada a Objetos II.

## 📄 Licença

Este projeto foi desenvolvido exclusivamente para fins educacionais.
