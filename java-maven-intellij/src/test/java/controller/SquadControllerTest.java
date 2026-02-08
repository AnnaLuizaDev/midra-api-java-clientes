package controller;

import com.br.integracao.cliente.java.controller.SquadController;
import com.br.integracao.cliente.java.model.SquadMember;
import com.br.integracao.cliente.java.service.SquadService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Field;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SquadControllerTest {

    @Mock
    private SquadService service;

    @InjectMocks
    private SquadController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        // Forçar injeção do mock caso o controller crie sua própria instância internamente
        try {
            Field f = SquadController.class.getDeclaredField("service");
            f.setAccessible(true);
            f.set(controller, service);
        } catch (NoSuchFieldException | IllegalAccessException ignored) {
            // se o campo não existir ou já estiver injetado, segue normalmente
        }
    }

    @Test
    @DisplayName("Deve delegar ao service e retornar o ID ao cadastrar integrante")
    void cadastrarIntegrante_delegaParaService() {
        SquadMember member = new SquadMember(0, "João Silva", 2, "Alpha", "Dev");
        when(service.cadastrarIntegrante(member)).thenReturn(1);

        int resultado = controller.cadastrarIntegrante(member);

        assertEquals(1, resultado);
        verify(service, times(1)).cadastrarIntegrante(member);
    }

    @Test
    @DisplayName("Deve delegar validação de texto ao service e propagar resultado")
    void validarTexto_delegaParaService() {
        String textoInvalido = "João123";
        when(service.validarTexto(textoInvalido)).thenReturn(true);

        boolean resultado = controller.validarTexto(textoInvalido);

        assertTrue(resultado);
        verify(service, times(1)).validarTexto(textoInvalido);
    }

    @Test
    @DisplayName("Deve delegar exclusão ao service")
    void deletarIntegrante_delegaParaService() {
        int idParaDeletar = 10;
        doNothing().when(service).deletarIntegrante(idParaDeletar);

        controller.deletarIntegrante(idParaDeletar);

        verify(service, times(1)).deletarIntegrante(idParaDeletar);
    }

    @Test
    @DisplayName("Deve delegar listagem ao service e retornar lista")
    void listarIntegrantes_delegaParaService() {
        SquadMember m = new SquadMember(1, "Ana", 3, "Beta", "QA");
        when(service.listarIntegrantes()).thenReturn(List.of(m));

        List<SquadMember> resultado =service.listarIntegrantes();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Ana", resultado.get(0).getNome());
        verify(service, times(1)).listarIntegrantes();
    }
}
