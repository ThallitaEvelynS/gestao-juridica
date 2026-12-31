package br.com.escritorio.gestao_juridica.model;

import br.com.escritorio.gestao_juridica.model.enums.StatusProcesso;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "processos")
public class Processo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String numeroProtocolo;

    @NotBlank(message = "O nome do cliente é obrigatório.")
    @Column(nullable = false)
    private String nomeCliente;

    @NotBlank(message = "O CPF do cliente é obrigatório.")
    @Column(nullable = false)
    private String cpfCliente;

    @NotBlank(message = "O título ou assunto da ação é obrigatório.")
    @Column(nullable = false)
    private String tituloAcao;

    @Column(length = 1000)
    private String descricao;

    private String cep;
    private String logradouro;
    private String bairro;
    private String cidade;
    private String uf;

    @NotBlank(message = "A comarca ou vara é obrigatória.")
    @Column(nullable = false)
    private String comarca;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusProcesso status;

    @Column(nullable = false)
    private LocalDateTime dataCaptura;

    private String criadoPor;

    @OneToMany(mappedBy = "processo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DocumentoAnexo> documentos = new ArrayList<>();

    @PrePersist
    public void aoCriar() {
        if (this.dataCaptura == null) {
            this.dataCaptura = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = StatusProcesso.TRIAGEM;
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroProtocolo() {
        return numeroProtocolo;
    }

    public void setNumeroProtocolo(String numeroProtocolo) {
        this.numeroProtocolo = numeroProtocolo;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getCpfCliente() {
        return cpfCliente;
    }

    public void setCpfCliente(String cpfCliente) {
        this.cpfCliente = cpfCliente;
    }

    public String getTituloAcao() {
        return tituloAcao;
    }

    public void setTituloAcao(String tituloAcao) {
        this.tituloAcao = tituloAcao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getComarca() {
        return comarca;
    }

    public void setComarca(String comarca) {
        this.comarca = comarca;
    }

    public StatusProcesso getStatus() {
        return status;
    }

    public void setStatus(StatusProcesso status) {
        this.status = status;
    }

    public LocalDateTime getDataCaptura() {
        return dataCaptura;
    }

    public void setDataCaptura(LocalDateTime dataCaptura) {
        this.dataCaptura = dataCaptura;
    }

    public String getCriadoPor() {
        return criadoPor;
    }

    public void setCriadoPor(String criadoPor) {
        this.criadoPor = criadoPor;
    }

    public List<DocumentoAnexo> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<DocumentoAnexo> documentos) {
        this.documentos = documentos;
    }
}
