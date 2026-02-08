package com.br.integracao.cliente.java.controller;

import com.br.integracao.cliente.java.model.SquadDAO;
import com.br.integracao.cliente.java.service.ISquadService;
import com.br.integracao.cliente.java.model.SquadMember;
import com.br.integracao.cliente.java.service.SquadService;

import java.util.List;

public class SquadController {
    private final ISquadService service;

    public SquadController() {
        this.service = new SquadService(new SquadDAO());
    }

    public int cadastrarIntegrante(SquadMember member) {
        return service.cadastrarIntegrante(member);
    }

    public void atualizarIntegrante(SquadMember member) {
        service.atualizarIntegrante(member);
    }

    public void deletarIntegrante(int id) {
        service.deletarIntegrante(id);
    }

    public List<SquadMember> listar() {
        return service.listarIntegrantes();
    }

    public List<SquadMember> buscarIntegrante(Integer id, String nome, Integer tempoEmpresa, String squad, String funcao) {
        return service.buscarIntegrantes(id, nome, tempoEmpresa, squad, funcao);
    }

    public boolean validarTexto(String s) {
        return service.validarTexto(s);
    }

    public boolean validarId(int id) {
        return service.validarId(id);
    }
}

