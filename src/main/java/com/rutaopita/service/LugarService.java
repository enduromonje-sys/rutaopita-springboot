package com.rutaopita.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rutaopita.model.Lugar;
import com.rutaopita.repository.LugarRepository;

@Service
public class LugarService {

    private final LugarRepository lugarRepository;

    public LugarService(LugarRepository lugarRepository) {
        this.lugarRepository = lugarRepository;
    }

    public List<Lugar> listar() {
        return lugarRepository.findAll();
    }

    public Lugar buscarPorId(Integer id) {
        return lugarRepository.findById(id).orElse(null);
    }

    public Lugar guardar(Lugar lugar) {
        return lugarRepository.save(lugar);
    }

    public void eliminar(Integer id) {
        lugarRepository.deleteById(id);
    }
}