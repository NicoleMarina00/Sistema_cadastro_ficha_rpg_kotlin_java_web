# ⚔️ RPG Manager - Sistema Full-Stack para Fichas de RPG

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![JDBC](https://img.shields.io/badge/JDBC-007396?style=for-the-badge&logo=java&logoColor=white)

Um sistema completo para gerenciamento de fichas e catálogos de RPG de mesa. O projeto é dividido em duas partes: um **Backend (API REST)** construído com Spring Boot e JDBC, e um **Aplicativo Mobile Android** (Java) que consome essa API para exibir os dados.

## 🏗️ Arquitetura do Projeto

O projeto foi desenhado utilizando boas práticas de engenharia de software:
*   **Padrão DAO (Data Access Object):** Utilizado no backend para isolar a lógica de acesso ao banco de dados.
*   **Orientação a Objetos:** Uso de classes abstratas e herança (ex: a classe abstrata `Item` é estendida por `Arma`, `Armadura` e `Escudo`).
*   **Comunicação REST:** O aplicativo Android consome os endpoints do Spring Boot utilizando a biblioteca **Retrofit2**.
*   **Serialização JSON:** Conversão de dados relacionais (como Raça e Classe de um Personagem) para JSON aninhado na API.

<img width="2905" height="2079" alt="RPG-Diagrama" src="https://github.com/user-attachments/assets/d321c16e-21fa-4304-b27b-28e9dba33ca3" />


## 🚀 Funcionalidades

### 💻 Backend (Spring Boot + JDBC)
*   CRUD completo (Criar, Ler, Atualizar, Deletar) para as entidades do jogo.
*   Entidades gerenciadas: Personagens, Raças, Classes, Divindades, Perícias, Feitiços, Armas, Armaduras, Escudos e Inventários.
*   Validação de relacionamentos (ex: um Personagem possui uma Raça e uma Classe específicas).

### 📱 Frontend (Android)
*   Tela de catálogo dinâmica que consome a API.
*   Listagem formatada de acordo com a categoria selecionada (ex: exibe Força e Inteligência para Personagens; Defesa para Armaduras).
*   Tratamento de erros de conexão com a API (via `Toast`).

## 🛠️ Tecnologias Utilizadas

**Backend:**
*   Java 11+
*   Spring Boot (Web)
*   JDBC (Java Database Connectivity)
*   Banco de Dados Relacional (PostgreSQL / MySQL / H2)

**Mobile:**
*   Android SDK (Java)
*   Retrofit2 (Consumo de API HTTP)
*   Gson (Conversão de JSON)
*   Material Design (Layouts)

## ⚙️ Como Executar

### 1. Rodando o Backend (Servidor)
1. Certifique-se de ter o Java e o Maven instalados.
2. Clone o repositório do backend e configure o seu banco de dados (as credenciais geralmente ficam em `src/main/resources/application.properties`).
3. Execute a aplicação Spring Boot. A API estará rodando, por padrão, em `http://localhost:8080`.

### 2. Rodando o App Android
1. Abra a pasta do projeto Android no **Android Studio**.
2. No arquivo `RpgApiService.java` (ou onde estiver a configuração do Retrofit), certifique-se de que a `BASE_URL` está apontando para o endereço correto do seu servidor local.
   * *Nota: Se estiver usando o Emulador Android, use `http://10.0.2.2:8080/` para acessar o localhost da sua máquina.*
3. Compile e execute o app no emulador ou em um dispositivo físico.

## 💻 Trecho de Código em Destaque (Consumo da API)

Exemplo de como o aplicativo Android consome a lista de personagens do backend e trata a resposta de forma assíncrona:

```java
api.listarPersonagens().enqueue(new Callback<List<Personagem>>() {
    @Override
    public void onResponse(Call<List<Personagem>> call, Response<List<Personagem>> response) {
        if (response.isSuccessful() && response.body() != null) {
            itens.clear();
            for (Personagem p : response.body()) {
                // Formata a saída na tela do celular
                itens.add(p.getNome() + " (For: " + p.getForca() + ", Int: " + p.getInteligencia() + ")");
            }
            adapter.notifyDataSetChanged(); // Atualiza a ListView
        }
    }
    @Override 
    public void onFailure(Call<List<Personagem>> call, Throwable t) { 
        erro(t); // Exibe um Toast de erro para o usuário
    }
});
```

---
Desenvolvido por [Nicole Marina Pifer Campari](https://github.com/NicoleMarina00)
