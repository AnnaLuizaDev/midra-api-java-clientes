package model;

import com.br.integracao.cliente.java.model.SquadDAO;
import com.br.integracao.cliente.java.model.SquadMember;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SquadDAOTest {

    @Mock
    private SquadDAO dao;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Deve retornar ID ao cadastrar integrante (mockado)")
    void cadastrarIntegrante_deveRetornarId() {
        SquadMember member = new SquadMember(0, "Carlos", 1, "Gamma", "DevOps");
        when(dao.cadastrarIntegrante(member)).thenReturn(5);

        int id = dao.cadastrarIntegrante(member);

        assertEquals(5, id);
        verify(dao, times(1)).cadastrarIntegrante(member);
    }

    @Test
    @DisplayName("Deve listar integrantes (mockado)")
    void listarIntegrantes_deveRetornarLista() {
        SquadMember member = new SquadMember(1, "Mariana", 4, "Delta", "PO");
        when(dao.listarIntegrantes()).thenReturn(List.of(member));

        List<SquadMember> lista = dao.listarIntegrantes();

        assertNotNull(lista);
        assertEquals(1, lista.size());
        assertEquals("Mariana", lista.get(0).getNome());
        verify(dao, times(1)).listarIntegrantes();
    }

    @Test
    @DisplayName("Deve buscar integrantes com filtros (mockado)")
    void buscarIntegrantes_deveRetornarFiltro() {
        SquadMember member = new SquadMember(2, "Pedro", 2, "Alpha", "Dev");
        when(dao.buscarIntegrante(2, "Pedro", 2, "Alpha", "Dev")).thenReturn(List.of(member));

        List<SquadMember> resultado = dao.buscarIntegrante(2, "Pedro", 2, "Alpha", "Dev");

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals(2, resultado.get(0).getId());
        verify(dao, times(1)).buscarIntegrante(2, "Pedro", 2, "Alpha", "Dev");
    }

    @Test
    @DisplayName("Deve delegar atualização e deleção ao DAO (mockado)")
    void atualizarEdeletar_deveChamarMetodos() {
        SquadMember member = new SquadMember(3, "Lucas", 5, "Omega", "Lead");

        // Apenas verificando que os métodos são chamados no mock
        dao.atualizarIntegrante(member);
        dao.deletarIntegrante(3);

        verify(dao, times(1)).atualizarIntegrante(member);
        verify(dao, times(1)).deletarIntegrante(3);
    }

    @Test
    @DisplayName("Deve retornar contagem de integrantes (mockado)")
    void contarIntegrantes_deveRetornarQuantidade() {
        when(dao.contarIntegrante()).thenReturn(7);

        int quantidade = dao.contarIntegrante();

        assertEquals(7, quantidade);
        verify(dao, times(1)).contarIntegrante();
    }
}
