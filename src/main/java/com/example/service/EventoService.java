package com.example.service;

import com.example.entity.Evento;
import com.example.enums.CategoriaEvento;
import com.example.enums.StatusEvento;
import com.example.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository repository;

    public Evento cadastrar(Evento evento) {

        evento.setStatus(StatusEvento.ABERTO);

        return repository.save(evento);
    }

    public List<Evento> listarTodos() {
        return repository.findAll();
    }

    public Evento buscarPorId(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evento não encontrado"));
    }

    public Evento atualizar(Long id, Evento eventoAtualizado) {

        Evento evento = buscarPorId(id);

        evento.setTitulo(eventoAtualizado.getTitulo());
        evento.setOrganizador(eventoAtualizado.getOrganizador());
        evento.setCategoria(eventoAtualizado.getCategoria());
        evento.setLocal(eventoAtualizado.getLocal());
        evento.setDataEvento(eventoAtualizado.getDataEvento());
        evento.setValorIngresso(eventoAtualizado.getValorIngresso());
        evento.setVagasDisponiveis(eventoAtualizado.getVagasDisponiveis());
        evento.setStatus(eventoAtualizado.getStatus());

        return repository.save(evento);
    }

    public void remover(Long id) {

        Evento evento = buscarPorId(id);

        repository.delete(evento);
    }

    public Evento encerrarEvento(Long id) {

        Evento evento = buscarPorId(id);

        evento.setStatus(StatusEvento.ENCERRADO);

        return repository.save(evento);
    }

    public List<Evento> listarAbertos() {
        return repository.findByStatus(StatusEvento.ABERTO);
    }

    public List<Evento> buscarPorCategoria(CategoriaEvento categoria) {
        return repository.findByCategoria(categoria);
    }

    public List<Evento> buscarPorOrganizador(String organizador) {
        return repository.findByOrganizadorContainingIgnoreCase(organizador);
    }

    public List<Evento> listarAbertosPorData() {
        return repository.findByStatusOrderByDataEventoAsc(StatusEvento.ABERTO);
    }
}