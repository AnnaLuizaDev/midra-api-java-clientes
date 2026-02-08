package com.br.integracao.cliente.java.model;

import com.br.integracao.cliente.java.utils.ValidationUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SquadDAO implements ISquadDAO {
    public int cadastrarIntegrante(SquadMember member) {
        if     (!ValidationUtils.validarTexto(member.getNome()) ||
                !ValidationUtils.validarTexto(member.getSquad()) ||
                !ValidationUtils.validarTexto(member.getFuncao())) {
            throw new IllegalArgumentException("Nome, Squad e Função devem conter apenas letras.");
        }

        String sql = "INSERT INTO squad (nome, tempo_empresa, squad, funcao) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, member.getNome());
            pstmt.setInt(2, member.getTempoEmpresa());
            pstmt.setString(3, member.getSquad());
            pstmt.setString(4, member.getFuncao());

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                try(ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        return generatedKeys.getInt(1);
                    }
                }
            }
            return -1;

        } catch (SQLException e) {
            System.out.println("Erro ao cadastrar integrante: " + e.getMessage());
            e.printStackTrace();
            return -1;
        }
    }

    public int contarIntegrante() {
        String sql = "SELECT COUNT(*) FROM squad";
        try(Connection conn = DatabaseManager.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            if(rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    public List<SquadMember> listarIntegrantes() {
        List<SquadMember> integrantes = new ArrayList<>();
        String sql = "SELECT * FROM squad";
        try (Connection conn = DatabaseManager.conectar(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                SquadMember member = new SquadMember(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("tempo_empresa"),
                        rs.getString("squad"),
                        rs.getString("funcao")
                );
                integrantes.add(member);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return integrantes;
    }

    public List<SquadMember> buscarIntegrante(Integer id, String nome, Integer tempoEmpresa, String squad, String funcao) {
        List<SquadMember> integrantes = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM squad WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (id != null) {
            sql.append(" AND id = ?");
            params.add(id);
        }
        if (nome != null) {
            sql.append(" AND nome LIKE ?");
            params.add("%" + nome + "%");
        }
        if (tempoEmpresa != null) {
            sql.append(" AND tempo_empresa = ?");
            params.add(tempoEmpresa);
        }
        if (squad != null) {
            sql.append(" AND squad LIKE ?");
            params.add("%" + squad + "%");
        }
        if (funcao != null) {
            sql.append(" AND funcao LIKE ?");
            params.add("%" + funcao + "%");
        }

        try (Connection conn = DatabaseManager.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                SquadMember member = new SquadMember(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("tempo_empresa"),
                        rs.getString("squad"),
                        rs.getString("funcao")
                );
                integrantes.add(member);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return integrantes;
    }

    public void atualizarIntegrante(SquadMember member) {
        if (ValidationUtils.validarId(member.getId())) {
            throw new IllegalArgumentException("ID não encontrado...");
        }

        StringBuilder sql = new StringBuilder("UPDATE squad SET ");
        List<Object> params = new ArrayList<>();

        if (member.getNome() != null) {
            if (!ValidationUtils.validarTexto(member.getNome())) {
                throw new IllegalArgumentException("Nome deve conter apenas letras.");
            }
            sql.append("nome = ?, ");
            params.add(member.getNome());
        }

        if (member.getTempoEmpresa() > 0) {
            sql.append("tempo_empresa = ?, ");
            params.add(member.getTempoEmpresa());
        }

        if (member.getSquad() != null) {
            if (!ValidationUtils.validarTexto(member.getSquad())) {
                throw new IllegalArgumentException("Squad deve conter apenas letras.");
            }
            sql.append("squad = ?, ");
            params.add(member.getSquad());
        }

        if (member.getFuncao() != null) {
            if (!ValidationUtils.validarTexto(member.getFuncao())) {
                throw new IllegalArgumentException("Função deve conter apenas letras.");
            }
            sql.append("funcao = ?, ");
            params.add(member.getFuncao());
        }

        if(params.isEmpty()) {
            System.out.println("Nenhuma informação foi alterada.");
            return;
        }

        sql.setLength(sql.length() - 2);
        sql.append(" WHERE id = ?");
        params.add(member.getId());

        try (Connection conn = DatabaseManager.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected > 0 ? "Integrante atualizado com sucesso" : "Nenhum usuário encontrado com o ID fornecido.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void deletarIntegrante(int id) {
        if (ValidationUtils.validarId(id)) {
            throw new IllegalArgumentException("ID não encontrado...");
        }

        String sql = "DELETE FROM squad WHERE id = ?";
        try (Connection conn = DatabaseManager.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            System.out.println(rowsAffected > 0 ? "Integrante deletado com sucesso!" : "Nenhum integrante encontrado com o ID fornecido.");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean validarTexto(String s) {
        return ValidationUtils.validarTexto(s);
    }

    @Override
    public boolean validarId(int id) {
        return ValidationUtils.validarId(id);
    }
}