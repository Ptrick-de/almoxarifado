package com.almoxarifado.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "empresas")
public class Empresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nome da empresa é obrigatório")
    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private boolean ativa = true;

    /**
     * Cores do nome da empresa na tela e nos documentos: uma cor (#RRGGBB) pinta o nome todo;
     * duas cores separadas por vírgula pintam a primeira palavra e o resto. Ex.: "#1D5FBF" ou "#D0222B,#111111".
     */
    @Column(name = "cores_nome", length = 40)
    private String coresNome;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCoresNome() { return coresNome; }
    public void setCoresNome(String coresNome) { this.coresNome = coresNome; }

    public boolean isAtiva() { return ativa; }
    public void setAtiva(boolean ativa) { this.ativa = ativa; }
}
