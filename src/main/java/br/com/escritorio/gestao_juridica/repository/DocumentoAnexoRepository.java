package br.com.escritorio.gestao_juridica.repository;

import br.com.escritorio.gestao_juridica.model.DocumentoAnexo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentoAnexoRepository extends JpaRepository<DocumentoAnexo, Long> {
    List<DocumentoAnexo> findByProcessoIdOrderByDataEnvioDesc(Long processoId);
}
