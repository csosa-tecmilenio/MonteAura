package com.mycompany.monteaura.servicio;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mycompany.monteaura.dominio.InventarioException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class UsuarioServiceTest {

    private UsuarioService servicio;

    @BeforeEach
    void preparar() {
        servicio = new UsuarioService();
        servicio.crearUsuario("admin", "ClaveSegura1");
    }

    @Test
    void aceptaUsuarioYClaveCorrectos() {
        assertTrue(servicio.autenticar("admin", "ClaveSegura1"));
    }

    @Test
    void ignoraMayusculasEnElNombreDeUsuario() {
        assertTrue(servicio.autenticar(" ADMIN ", "ClaveSegura1"));
    }

    @Test
    void rechazaClaveIncorrecta() {
        assertFalse(servicio.autenticar("admin", "otraClave123"));
    }

    @Test
    void rechazaUsuarioInexistenteOValoresNulos() {
        assertFalse(servicio.autenticar("nadie", "ClaveSegura1"));
        assertFalse(servicio.autenticar(null, "ClaveSegura1"));
        assertFalse(servicio.autenticar("admin", null));
    }

    @Test
    void rechazaClavesCortasYUsuariosRepetidos() {
        assertThrows(InventarioException.class, () -> servicio.crearUsuario("ana", "corta"));
        assertThrows(InventarioException.class, () -> servicio.crearUsuario("admin", "OtraClave123"));
    }
}
