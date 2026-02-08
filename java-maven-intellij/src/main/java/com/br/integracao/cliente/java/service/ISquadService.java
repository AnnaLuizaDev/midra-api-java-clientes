package com.br.integracao.cliente.java.service;

import com.br.integracao.cliente.java.model.SquadMember;
import java.util.List;

public interface ISquadService {
    int cadastrarIntegrante(SquadMember member);
    List<SquadMember> listarIntegrantes();
    List<SquadMember> buscarIntegrantes(Integer id, String nome, Integer tempoEmpresa, String squad, String funcao);
    void atualizarIntegrante(SquadMember member);
    void deletarIntegrante(int id);

    boolean validarId(int id);
    boolean validarTexto(String s);
    int contarIntegrantes();
}
