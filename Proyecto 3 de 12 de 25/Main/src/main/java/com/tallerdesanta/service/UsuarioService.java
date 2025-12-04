/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tallerdesanta.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.tallerdesanta.io.FileManager;
import com.tallerdesanta.model.Usuario;
import java.util.ArrayList; 
import java.util.List;
public class UsuarioService {
    private List<Usuario> listaUsuarios;
    private final FileManager fileManager;
    private static final String FILE_NAME = "usuarios.json"; 
    
    public UsuarioService(FileManager fileManager) {
        this.fileManager = fileManager;
        TypeReference<List<Usuario>> typeRef = new TypeReference<List<Usuario>>() {};
        
        List<Usuario> cargados = fileManager.cargarDatos(FILE_NAME, typeRef);
        
        
        if (cargados == null || cargados.isEmpty()) {
            listaUsuarios = new ArrayList<>(); 
        } else {
            
            listaUsuarios = new ArrayList<>(cargados); 
        }
    }
    
    public void guardarCambios() {
        fileManager.guardarDatos(listaUsuarios, FILE_NAME);
    }
    
    
    public boolean registrarUsuario(String nombreUsuario, String contrasena) {
        if (listaUsuarios.stream().anyMatch(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario))) {
            return false; 
        }
        
        Usuario nuevoUsuario = new Usuario(nombreUsuario, contrasena);
        listaUsuarios.add(nuevoUsuario); 
        guardarCambios();
        return true;
    }
    
    
    public boolean iniciarSesion(String nombreUsuario, String contrasena) {
        return listaUsuarios.stream()
                .filter(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario))
                .anyMatch(u -> u.getContrasena().equals(contrasena)); 
    }
}
