# Atividade-Api
Primeira atividade de Api
Nome: Amanda Francisco Ferreira

## Contexto do Projeto
A **Serratec Music** é uma startup que desenvolve uma plataforma de streaming musical.  
Este projeto implementa o **Back-end** da aplicação, com uma API REST construída em **Java + Spring Boot**, 
responsável por gerenciar usuários, perfis, artistas, músicas e playlists.

## Relacionamentos Implementados
- **Usuario ↔ Perfil** → `@OneToOne`
- **Usuario ↔ Playlist** → `@OneToMany`
- **Musica ↔ Artista** → `@ManyToMany`
- **Playlist ↔ Musica** → `@ManyToMany`

# Clonar o projeto:
Importar no Eclipse ou IntelliJ como projeto Maven.
Executar a classe principal:
SerratecMusicApplication.java
Testar com Postman ou via Swagger UI.

