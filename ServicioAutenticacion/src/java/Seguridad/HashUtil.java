/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Seguridad;

import org.mindrot.jbcrypt.BCrypt;

public class HashUtil {

    public static String hash(String contraseña) {
        return BCrypt.hashpw(contraseña, BCrypt.gensalt());
    }

    public static boolean verificar(String contraseñaIngresada, String hashGuardado) {

        if (hashGuardado == null || hashGuardado.length() < 20 ||
            !(hashGuardado.startsWith("$2a$") || hashGuardado.startsWith("$2b$") || hashGuardado.startsWith("$2y$"))) {
            return false;
        }

        return BCrypt.checkpw(contraseñaIngresada, hashGuardado);
    }
}
