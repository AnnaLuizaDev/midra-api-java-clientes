package service;

import com.br.integracao.cliente.java.model.SquadDAO;
import com.br.integracao.cliente.java.model.SquadMember;
import com.br.integracao.cliente.java.service.SquadService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SquadServiceTest {

    @Mock
    private SquadDAO dao; // Simula o banco de dados

    @InjectMocks
    private SquadService service; // Injeta o mock do DAO no Service

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Deve retornar o ID gerado ao cadastrar um integrante com sucesso")
    void cadastrarIntegranteSucesso() {
        SquadMember member = new SquadMember(0, "João Silva", 2, "Alpha", "Dev");
        when(dao.cadastrarIntegrante(member)).thenReturn(1);

        int resultado = service.cadastrarIntegrante(member);

        assertEquals(1, resultado);
        verify(dao, times(1)).cadastrarIntegrante(member);
    }

    @Test
    @DisplayName("Deve retornar falso ao validar um texto que contém números")
    void validarTextoComErro() {
        // No seu Service, validarTexto retorna !ValidationUtils.validarTexto
        // Se o texto tem números, o Utils retorna false, logo o Service retorna true (indicando erro/inválido)
        String textoInvalido = "João123";
        boolean resultado = service.validarTexto(textoInvalido);

        assertTrue(resultado, "O service deveria indicar que o texto é inválido");
    }

    @Test
    @DisplayName("Deve chamar o método de deletar do DAO corretamente")
    void deletarIntegrante() {
        int idParaDeletar = 10;
        service.deletarIntegrante(idParaDeletar);

        verify(dao, times(1)).deletarIntegrante(idParaDeletar);
    }
}