package com.br.integracao.cliente.java.service;

import com.br.integracao.cliente.java.model.ISquadDAO;
import com.br.integracao.cliente.java.model.SquadMember;
import com.br.integracao.cliente.java.utils.ValidationUtils;

import java.util.List;

public class SquadService implements ISquadService {
    private final ISquadDAO dao;

    public SquadService(ISquadDAO dao) {
        this.dao = dao;
    }

    public int cadastrarIntegrante(SquadMember member){
        return dao.cadastrarIntegrante(member);
    }

    public List<SquadMember> listarIntegrantes(){
        return dao.listarIntegrantes();
    }

    public List<SquadMember> buscarIntegrantes(Integer id, String nome, Integer tempoEmpresa, String squad, String funcao){
        return dao.buscarIntegrante(id, nome, tempoEmpresa, squad, funcao);
    }

    public void atualizarIntegrante(SquadMember member){
        dao.atualizarIntegrante(member);
    }

    public void deletarIntegrante(int id){
        dao.deletarIntegrante(id);
    }

    public boolean validarId(int id){
        return !ValidationUtils.validarId(id);
    }

    public boolean validarTexto(String s) {
        return !ValidationUtils.validarTexto(s);
    }

    public int contarIntegrantes() {
        return dao.contarIntegrante();
    }
}
