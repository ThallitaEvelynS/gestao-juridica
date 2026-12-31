package br.com.escritorio.gestao_juridica.repository;

import br.com.escritorio.gestao_juridica.model.Processo;
import br.com.escritorio.gestao_juridica.model.enums.StatusProcesso;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProcessoRepository extends JpaRepository<Processo, Long> {
    List<Processo> findAllByOrderByDataCapturaDesc();
    List<Processo> findByStatusOrderByDataCapturaDesc(StatusProcesso status);
    boolean existsByNumeroProtocolo(String numeroProtocolo);
}