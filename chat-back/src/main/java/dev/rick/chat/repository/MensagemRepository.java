package dev.rick.chat.repository;

import dev.rick.chat.entity.Mensagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface MensagemRepository extends JpaRepository<Mensagem, Long> {
    List<Mensagem> findByChamadoIdOrderByEnviadaEmDescIdDesc(Long chamadoId, Pageable pageable);
}
