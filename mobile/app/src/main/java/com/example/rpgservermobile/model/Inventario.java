package com.example.rpgservermobile.model;

import lombok.Data;

@Data
public class Inventario {
    private int id;
    private int personagemId;
    private String personagemNome;
    private String tipoItem;
    private int itemId;
    private String nome;
    private int quantidade;
}
