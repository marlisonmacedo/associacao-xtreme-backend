package com.xtreme.service;

import com.xtreme.model.Membro;
import com.xtreme.repository.MembroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MembroService {

    @Autowired
    private MembroRepository membroRepository;

    public List<Membro> listarTodos() {
        return membroRepository.findAll();
    }

    public List<Membro> listarAtivos() {
        return membroRepository.findByAtivoTrue();
    }

    public Optional<Membro> buscarPorId(Long id) {
        return membroRepository.findById(id);
    }

    public Optional<Membro> buscarPorEmail(String email) {
        return membroRepository.findByEmail(email);
    }

    public Membro salvar(Membro membro) {
        return membroRepository.save(membro);
    }

    public Membro atualizar(Long id, Membro membroAtualizado) {
        return membroRepository.findById(id)
                .map(membro -> {
                    membro.setNome(membroAtualizado.getNome());
                    membro.setEmail(membroAtualizado.getEmail());
                    membro.setTelefone(membroAtualizado.getTelefone());
                    membro.setDataNascimento(membroAtualizado.getDataNascimento());
                    membro.setModalidadePreferida(membroAtualizado.getModalidadePreferida());
                    membro.setAtivo(membroAtualizado.getAtivo());
                    return membroRepository.save(membro);
                })
                .orElseThrow(() -> new RuntimeException("Membro não encontrado"));
    }

    public void deletar(Long id) {
        membroRepository.deleteById(id);
    }

    public void desativar(Long id) {
        membroRepository.findById(id)
                .ifPresent(membro -> {
                    membro.setAtivo(false);
                    membroRepository.save(membro);
                });
    }
}
