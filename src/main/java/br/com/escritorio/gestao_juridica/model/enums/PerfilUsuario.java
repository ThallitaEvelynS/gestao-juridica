package br.com.escritorio.gestao_juridica.model.enums;

public enum PerfilUsuario {
    COMUM("Advogado / Operador"),
    MASTER("Master / Administrador");

    private final String descricao;

    PerfilUsuario(String descricao) {
        this.descricao=descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
