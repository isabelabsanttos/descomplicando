# Descomplicando Caminhos Digitais para Comunidade

Este é um projeto de extensão universitária voltado para a **inclusão digital de idosos** e pessoas com pouca familiaridade tecnológica. O objetivo principal do aplicativo é guiar o usuário em tarefas diárias básicas do celular por meio de uma interface extremamente visual, simplificada e com alto contraste.

---

## 🎨 Diretrizes de Acessibilidade Visual e Usabilidade

Para atender de forma humanizada o público da terceira idade, o design do aplicativo segue padrões rigorosos de usabilidade:
- **Fontes Ampliadas:** Textos de leitura geral com tamanho mínimo de `20sp` e títulos de `26sp` para facilitar a leitura sem esforço visual.
- **Botões Grandes (Toque Facilitado):** Todos os botões possuem altura mínima de `60dp` (chegando a `85dp` no menu inicial), proporcionando uma área de clique segura, ideal para quem possui dificuldades motoras ou tremores.
- **Paleta de Alto Contraste:** Cores intensas e harmônicas (Azul Escuro Navy, Creme Suave, Amarelo Ouro e Vermelho Alerta) garantindo a legibilidade mesmo sob luz solar.
- **Estabilidade Visual:** O aplicativo é travado programaticamente no modo vertical (Retrato/Portrait) em todos os fluxos de tutoriais, evitando rotações acidentais de tela que possam desorientar o idoso.

---

## 📱 Estrutura de Módulos e Telas

O aplicativo é dividido em 3 módulos principais de aprendizagem acessados diretamente pela tela inicial:

### 🔹 Módulo 1: Primeiros Passos (Configurações Básicas)
1. **Teclado Virtual:** Um simulador de teclado interativo onde o idoso pode praticar digitação real na tela, entender a função da tecla de apagar (`⌫`) e alternar letras maiúsculas e minúsculas (`⇧ MAIÚS`).
2. **Ajustes do Celular:** Guia passo a passo visual demonstrando como conectar a rede Wi-Fi e como aumentar as letras nas configurações gerais do Android.
3. **Câmera e Chamadas:** Guia ilustrado ensinando a abrir e utilizar o aplicativo de câmera (incluindo selfies) e a realizar ligações telefônicas tradicionais.

### 🟢 Módulo 2: Comunicação (WhatsApp)
1. **Conversas e Mensagens:** Explicação passo a passo sobre como localizar contatos, escrever mensagens e o envio de notas de voz/áudio (segurar o microfone 🎤).
2. **Chamadas de Vídeo:** Guia interativo sobre como iniciar e atender/recusar chamadas de vídeo familiares no WhatsApp.

### 🔴 Módulo 3: Segurança Digital (Anti-Golpes)
1. **Cuidado com Golpes:** Tela vermelha de alta prioridade detalhando regras de ouro de segurança, como identificar links maliciosos em SMS/WhatsApp e como se proteger em caso de ligações fraudulentas de centrais bancárias falsas.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Kotlin
- **Interface Gráfica:** Jetpack Compose (Material Design 3)
- **Navegação:** Navigation3 (nova API de navegação simplificada do Jetpack Compose)
- **Gerenciador de Dependências:** Gradle (Kotlin DSL)
- **Versão mínima do SDK:** Android API 24 (compatível com celulares mais antigos)

---

## 🚀 Como Executar o Projeto

### 1. Requisitos
- **JDK:** Java 17 ou superior.
- **IDE:** Android Studio (recomendado).

### 2. Rodando via Android Studio
1. Clone este repositório ou baixe a pasta do projeto.
2. Abra o Android Studio, clique em **Open** e selecione o diretório deste repositório.
3. Conecte um aparelho celular Android com a *Depuração USB* ativada, ou inicie um emulador (AVD).
4. Clique no botão verde **Run (Play)** no topo do menu.

### 3. Compilando o APK de testes via Linha de Comando
Para gerar o arquivo de instalação (.apk) de teste manualmente, navegue até a pasta do projeto no terminal e execute:
```bash
./gradlew assembleDebug
```
O arquivo `.apk` final será gerado no caminho:
`app/build/outputs/apk/debug/app-debug.apk`

---

## 📂 Estrutura de Código Fonte

A estrutura de pacotes principal está localizada em:
`app/src/main/java/com/isabela/descomplicandocaminhos/`

- **`MainActivity.kt`**: Classe de entrada do aplicativo com configuração de trava de rotação.
- **`Navigation.kt` & `NavigationKeys.kt`**: Controle de rotas e fluxo entre as telas do app.
- **`theme/`**: Definições de cores de alto contraste, tipografia grande e aplicação do tema.
- **`ui/main/MainScreen.kt`**: O menu principal por módulos.
- **`ui/screens/`**: Telas de tutoriais específicos e simulador de teclado.
