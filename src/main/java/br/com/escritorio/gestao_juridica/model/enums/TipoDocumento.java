package br.com.escritorio.gestao_juridica.model.enums;

public enum TipoDocumento {
    RG_CPF("RG / CPF"),
    COMPROVANTE_RESIDENCIA("Comprovante de Residência"),
    PROCURACAO("Procuração"),
    PETICAO("Petição");

    private final String descricao;

    TipoDocumento (String descricao){
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
