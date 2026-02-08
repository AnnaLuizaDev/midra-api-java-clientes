package com.br.integracao.cliente.java.model;

import java.util.List;

public interface ISquadDAO {
    int cadastrarIntegrante(SquadMember member);
    int contarIntegrante();
    List<SquadMember> listarIntegrantes();
    List<SquadMember> buscarIntegrante(Integer id, String nome, Integer tempoEmpresa, String squad, String funcao);
    void atualizarIntegrante(SquadMember member);
    void deletarIntegrante(int id);

    boolean validarTexto(String s);
    boolean validarId(int id);
}
