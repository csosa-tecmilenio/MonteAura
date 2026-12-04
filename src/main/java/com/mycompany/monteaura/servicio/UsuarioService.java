package com.mycompany.monteaura.servicio;

import com.mycompany.monteaura.dominio.InventarioException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Usuarios del sistema (RF-01). Las contraseñas nunca se guardan en texto
 * plano: se almacena una sal aleatoria y el resultado de PBKDF2-HMAC-SHA256.
 */
public class UsuarioService {

    private static final int ITERACIONES = 65_536;
    private static final int LONGITUD_MINIMA_CLAVE = 8;

    private final Map<String, String[]> usuarios = new HashMap<>();
    private final SecureRandom azar = new SecureRandom();

    public void crearUsuario(String usuario, String clave) {
        if (usuario == null || usuario.isBlank()) {
            throw new InventarioException("El usuario es obligatorio");
        }
        if (clave == null || clave.length() < LONGITUD_MINIMA_CLAVE) {
            throw new InventarioException("La contraseña debe tener al menos " + LONGITUD_MINIMA_CLAVE + " caracteres");
        }
        String nombre = usuario.trim().toLowerCase();
        if (usuarios.containsKey(nombre)) {
            throw new InventarioException("El usuario ya existe: " + nombre);
        }
        byte[] sal = new byte[16];
        azar.nextBytes(sal);
        usuarios.put(nombre, new String[] {
            Base64.getEncoder().encodeToString(sal),
            Base64.getEncoder().encodeToString(calcular(clave, sal))
        });
    }

    /** Devuelve true solo si el usuario existe y la contraseña coincide. */
    public boolean autenticar(String usuario, String clave) {
        if (usuario == null || clave == null) {
            return false;
        }
        String[] datos = usuarios.get(usuario.trim().toLowerCase());
        if (datos == null) {
            return false;
        }
        byte[] sal = Base64.getDecoder().decode(datos[0]);
        byte[] esperado = Base64.getDecoder().decode(datos[1]);
        return MessageDigest.isEqual(esperado, calcular(clave, sal));
    }

    public boolean existe(String usuario) {
        return usuario != null && usuarios.containsKey(usuario.trim().toLowerCase());
    }

    private static byte[] calcular(String clave, byte[] sal) {
        try {
            PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(), sal, ITERACIONES, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException("No se pudo proteger la contraseña", e);
        }
    }
}
