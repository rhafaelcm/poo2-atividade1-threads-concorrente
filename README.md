# Atividade 2 - Aplicação Java com Threads

## Relatório de Aula Prática - Programação Orientada a Objetos II

**Aluno:** RHAFAEL DA COSTA MARTINS – RA: 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

**Unidade:** U2 - Programação concorrente orientada a objetos  
**Aula:** A1 - Programação em Java usando threads

## 📋 Descrição

Este projeto implementa uma aplicação Java que demonstra o uso de Threads para programação concorrente com os seguintes componentes:
- **ContadorThread**: Exibe números de 1 a 10 com intervalo de 1 segundo
- **MensagemThread**: Exibe mensagens personalizadas (Mensagem 1 até Mensagem 10) com intervalo de 2 segundos
- **Execução Simultânea**: Ambas as threads executam em paralelo, demonstrando concorrência

## 🎯 Objetivos

Criar uma aplicação Java que demonstre o uso de Threads:
1. Implementar duas classes que implementem a interface Runnable
2. Uma thread que exibe números de 1 a 10 com intervalo de 1 segundo
3. Outra thread que exibe mensagens personalizadas a cada 2 segundos
4. Garantir que ambas as threads executem de forma simultânea

## 🏗️ Estrutura do Projeto

```
atividade2/
├── .gitignore
├── build.gradle
├── settings.gradle
├── README.md
└── src/
    └── main/
        └── java/
            ├── Main.java
            ├── ContadorThread.java
            └── MensagemThread.java
```

## 🔧 Tecnologias Utilizadas

- **Java** 11+
- **Threads** (java.lang.Thread)
- **Runnable** (java.lang.Runnable)
- **Gradle** 7.2+

## 📦 Pré-requisitos

- JDK 11 ou superior instalado
- Gradle instalado no sistema

## 🚀 Como Executar

### Opção 1: Usando Gradle

```bash
# Compilar o projeto
gradle build

# Executar o programa
gradle run

# Limpar arquivos compilados
gradle clean
```

### Opção 2: Compilação Manual

```bash
# Navegar até o diretório fonte
cd src/main/java

# Compilar
javac *.java

# Executar
java Main
```

## ✅ Checklist de Implementação

- [x] Criar duas classes que implementem a interface Runnable
- [x] Implementar o método run() em cada classe com a lógica apropriada
- [x] Instanciar objetos das classes e passar para a classe Thread
- [x] Iniciar as threads com o método start()
- [x] Utilizar Thread.sleep() para criar os intervalos desejados
- [x] Compilar e executar o programa para verificar a execução paralela das threads

## 📊 Resultados Esperados

- [x] Duas threads são executadas simultaneamente
- [x] Uma thread exibe números de 1 a 10 com intervalos de 1 segundo
- [x] Outra thread exibe mensagens personalizadas com intervalos de 2 segundos
- [x] A execução das threads continua até que ambas terminem suas tarefas
- [x] As saídas das threads são intercaladas no console, demonstrando concorrência

## 📝 Procedimentos Implementados

1. ✅ Configurado um projeto Java com Gradle
2. ✅ Criada a classe `ContadorThread` que implementa Runnable
3. ✅ Criada a classe `MensagemThread` que implementa Runnable
4. ✅ Implementado o método run() em cada classe com Thread.sleep() para intervalos
5. ✅ Criada a classe `Main` que instancia e inicia ambas as threads
6. ✅ Utilizado Thread.join() para aguardar término de ambas as threads
7. ✅ Programa compila e executa corretamente, demonstrando execução concorrente

## 🔍 Análise dos Resultados

O programa demonstra com sucesso a execução concorrente de threads:
- **Duração Total**: 20 segundos (tempo da thread mais longa)
- **ContadorThread**: Termina em 10 segundos (10 números × 1s)
- **MensagemThread**: Termina em 20 segundos (10 mensagens × 2s)
- **Intercalação**: As saídas são exibidas de forma intercalada, comprovando a execução simultânea

## 👤 Autoria

**Aluno:** RHAFAEL DA COSTA MARTINS  
**RA:** 5044924902  
**Curso:** Sistemas de Informação - Bacharelado  
**Disciplina:** Programação Orientada a Objetos II  
**Orientador:** Prof. Renan Cleverson Laureano Flor da Rosa

Desenvolvido como parte das atividades acadêmicas da disciplina de Programação Orientada a Objetos II.

## 📄 Licença

Este projeto foi desenvolvido exclusivamente para fins educacionais.