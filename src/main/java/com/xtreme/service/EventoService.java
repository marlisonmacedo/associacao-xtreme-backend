package com.xtreme.service;

import com.xtreme.model.Evento;
import com.xtreme.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    public List<Evento> listarTodos() {
        return eventoRepository.findAll();
    }

    public List<Evento> listarAtivos() {
        return eventoRepository.findByAtivoTrue();
    }

    public List<Evento> listarProximos() {
        return eventoRepository.findByAtivoTrueAndDataHoraAfterOrderByDataHoraAsc(LocalDateTime.now());
    }

    public Optional<Evento> buscarPorId(Long id) {
        return eventoRepository.findById(id);
    }

    public List<Evento> buscarPorTipo(Evento.TipoEvento tipoEvento) {
        return eventoRepository.findByTipoEvento(tipoEvento);
    }

    public Evento salvar(Evento evento) {
        return eventoRepository.save(evento);
    }

    public Evento atualizar(Long id, Evento eventoAtualizado) {
        return eventoRepository.findById(id)
                .map(evento -> {
                    evento.setNome(eventoAtualizado.getNome());
                    evento.setDescricao(eventoAtualizado.getDescricao());
                    evento.setDataHora(eventoAtualizado.getDataHora());
                    evento.setLocal(eventoAtualizado.getLocal());
                    evento.setTipoEvento(eventoAtualizado.getTipoEvento());
                    evento.setVagasDisponiveis(eventoAtualizado.getVagasDisponiveis());
                    evento.setAtivo(eventoAtualizado.getAtivo());
                    return eventoRepository.save(evento);
                })
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    public void deletar(Long id) {
        eventoRepository.deleteById(id);
    }

    public void desativar(Long id) {
        eventoRepository.findById(id)
                .ifPresent(evento -> {
                    evento.setAtivo(false);
                    eventoRepository.save(evento);
                });
    }
}
