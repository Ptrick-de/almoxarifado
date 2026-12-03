package com.almoxarifado.dto;

public class LoginResponse {
    private String token;
    private Long id;
    private String nome;
    private String usuario;
    private String papel;
    private Long empresaId;
    private String empresaNome;
    private String empresaCores;

    public LoginResponse(String token, Long id, String nome, String usuario, String papel, Long empresaId, String empresaNome, String empresaCores) {
        this.token = token;
        this.id = id;
        this.nome = nome;
        this.usuario = usuario;
        this.papel = papel;
        this.empresaId = empresaId;
        this.empresaNome = empresaNome;
        this.empresaCores = empresaCores;
    }

    public String getToken() { return token; }
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getUsuario() { return usuario; }
    public String getPapel() { return papel; }
    public Long getEmpresaId() { return empresaId; }
    public String getEmpresaNome() { return empresaNome; }
    public String getEmpresaCores() { return empresaCores; }
}
