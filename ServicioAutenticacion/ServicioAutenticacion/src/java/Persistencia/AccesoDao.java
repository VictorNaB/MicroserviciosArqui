/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Persistencia;

import Modelo.Acceso;
import Modelo.Acceso;
import java.util.List;

/**
 *
 * @author Vector
 */
public interface AccesoDao {
    Acceso obtenerAccesoPorCorreo(String correo);
    boolean registrarAcceso(Acceso acesso);
    boolean actualizarContraseniaPorCorreo(String correo, String nuevaContrasenia);
    boolean actualizarContraseniaPorIdUsuario(int idUsuario, String nuevaContrasenia);
}
