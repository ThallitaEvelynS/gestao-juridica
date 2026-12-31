package br.com.escritorio.gestao_juridica.model.enums;

public enum StatusProcesso {
    TRIAGEM("Em Triagem"),
    AGUARDANDO_DOCUMENTO ("Aguardando documento"),
    EM_ANDAMENTO ("Em andamento"),
    CONCLUIDO("Concluído");

    private final String descricao;

    StatusProcesso(String descricao){
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
