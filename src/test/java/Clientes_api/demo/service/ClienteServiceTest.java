package Clientes_api.demo.service;

import Clientes_api.demo.model.Cliente;
import Clientes_api.demo.repository.ClienteRepository;
import Clientes_api.demo.service.ClienteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

[INFO]
        [INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
        [INFO]
        [INFO] ------------------------------------------------------------------------
        [INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
        [INFO] Total time:  34.852 s
[INFO] Finished at: 2026-03-20T16:39:02-05:00
        [INFO] ------------------------------------------------------------------------
PS C:\Users\maggi\OneDrive\Documentos\JOB\Clientes_api>
public class ClienteServiceTest {
    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteServiceImpl clienteService;

    private Cliente cliente1;
    private Cliente cliente2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        cliente1 = new Cliente();
        cliente1.setId(1L);
        cliente1.setNombre("Juan");
        cliente1.setEmail("juan@email.com");
        cliente1.setTelefono("300123");

        cliente2 = new Cliente();
        cliente2.setId(2L);
        cliente2.setNombre("Maria");
        cliente2.setEmail("maria@email.com");
        cliente2.setTelefono("310987");
    }

    @Test
    void listarTodos_retornaLista() {
        when(clienteRepository.findAll()).thenReturn(Arrays.asList(cliente1, cliente2));

        List<Cliente> resultado = clienteService.listarTodos();

        assertEquals(2, resultado.size());
        verify(clienteRepository, times(1)).findAll();
    }

    @Test
    void buscarPorId_retornaCliente() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente1));

        Cliente resultado = clienteService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals("Juan", resultado.getNombre());
    }

    @Test
    void buscarPorId_lanzaExcepcion_siNoExiste() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            clienteService.buscarPorId(99L);
        });
    }

    @Test
    void crear_guardaCliente() {
        when(clienteRepository.existsByEmail(cliente1.getEmail())).thenReturn(false);
        when(clienteRepository.save(cliente1)).thenReturn(cliente1);

        Cliente resultado = clienteService.crear(cliente1);

        assertNotNull(resultado);
        verify(clienteRepository, times(1)).save(cliente1);
    }

    @Test
    void crear_lanzaExcepcion_siEmailDuplicado() {
        when(clienteRepository.existsByEmail(cliente1.getEmail())).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            clienteService.crear(cliente1);
        });
    }

    @Test
    void eliminar_eliminaCliente() {
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente1));
        doNothing().when(clienteRepository).deleteById(1L);

        clienteService.eliminar(1L);

        verify(clienteRepository, times(1)).deleteById(1L);
    }


}
