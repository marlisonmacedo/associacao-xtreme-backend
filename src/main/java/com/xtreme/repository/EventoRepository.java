package com.xtreme.repository;

import com.xtreme.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<Evento, Long> {
    
    List<Evento> findByAtivoTrue();
    
    List<Evento> findByTipoEvento(Evento.TipoEvento tipoEvento);
    
    List<Evento> findByDataHoraAfter(LocalDateTime data);
    
    List<Evento> findByAtivoTrueAndDataHoraAfterOrderByDataHoraAsc(LocalDateTime data);
}
