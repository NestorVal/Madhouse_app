package com.madhouse.madhouse_app.controller;

import com.madhouse.madhouse_app.model.Usuario;
import com.madhouse.madhouse_app.repo.UsuarioRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


@RestController // Agrega esta anotación para indicar que es un controlador REST
@RequestMapping("/api/usuarios") // Agrega esta anotación para definir la ruta base del controlador
public class UsuarioController { // Agrega esta anotación para indicar que es un controlador REST
    
    @Autowired // Agrega esta anotación para inyectar el repositorio de usuarios
    private UsuarioRepository usuarioRepository; // define el repositorio de usuarios que se utilizará para acceder a la base de datos 

    @PostMapping("/registrar")// Agrega esta anotación para definir la ruta del método de registro de usuarios
    public Usuario registrarUsuario(@RequestBody Usuario usuario) { // Agrega esta anotación para indicar que el método recibirá un objeto JSON en el cuerpo de la solicitud
        return usuarioRepository.save(usuario); // Guarda el usuario en la base de datos y devuelve el objeto guardado
    }

    @PostMapping("/login") // Agrega esta anotación para definir la ruta del método de inicio de sesión de usuarios
    public Usuario loginUsuario(@RequestBody Usuario usuario){ // Agrega esta anotación para indicar que el método recibirá un objeto JSON en el cuerpo de la solicitud
        return usuarioRepository.findByCorreoAndContrasena(usuario.getCorreo(), usuario.getContrasena()); // Busca un usuario en la base de datos que coincida con el correo y la contraseña proporcionados y devuelve el objeto encontrado
    }

    @PutMapping("/actualizar/{id}") //
    public Usuario actualizarUsuario(@PathVariable String id, @RequestBody Usuario datosActualizados) { // Agrega esta anotación para definir la ruta del método de actualización de usuarios y para indicar que el método recibirá un objeto JSON en el cuerpo de la solicitud
        usuarioRepository.findById(Integer.valueOf(id)) // Agrega esta anotación para indicar que el método recibirá un parámetro de ruta llamado "id" y lo convierte a un entero
                .map(usuario -> { // Agrega esta anotación para indicar que el método buscará un usuario en la base de datos por su ID y, si lo encuentra, actualizará sus datos con los datos proporcionados en el cuerpo de la solicitud
                    usuario.setNombre(datosActualizados.getNombre()); // Actualiza el nombre del usuario con el valor proporcionado en el cuerpo de la solicitud
                    usuario.setApellido(datosActualizados.getApellido()); 
                    usuario.setCorreo(datosActualizados.getCorreo());
                    usuario.setContrasena(datosActualizados.getContrasena());
                    usuario.setTelefono(datosActualizados.getTelefono());
                    usuario.setDireccion(datosActualizados.getDireccion());
                    usuario.setFechaNacimiento(datosActualizados.getFechaNacimiento());
                    usuario.setRol(datosActualizados.getRol());
                    return usuarioRepository.save(usuario); // Guarda el usuario actualizado en la base de datos y devuelve el objeto actualizado
                })
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id)); // Agrega esta anotación para indicar que, si no se encuentra un usuario con el ID proporcionado, se lanzará una excepción con un mensaje de error
        
        return datosActualizados; // Devuelve el objeto actualizado
    }

    @DeleteMapping("/eliminar/{id}") // Agrega esta anotación para definir la ruta del método de eliminación de usuarios y para indicar que el método recibirá un parámetro de ruta llamado "id"
    public String eliminarUsuario(@PathVariable String id) { // Agrega esta anotación para indicar que el método recibirá un parámetro de ruta llamado "id"
        return usuarioRepository.findById(Integer.valueOf(id)) // Agrega esta anotación para indicar que el método buscará un usuario en la base de datos por su ID y, si lo encuentra, lo eliminará
                .map(usuario -> { // Agrega esta anotación para indicar que, si se encuentra un usuario con el ID proporcionado, se eliminará de la base de datos
                    usuarioRepository.delete(usuario); // Elimina el usuario encontrado de la base de datos
                    return "Usuario eliminado con id: " + id; // Devuelve un mensaje de éxito con el ID del usuario eliminado
                })
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id)); // Agrega esta anotación para indicar que, si no se encuentra un usuario con el ID proporcionado, se lanzará una excepción con un mensaje de error
    } 

    @GetMapping("/barberos") // Agrega esta anotación para definir la ruta del método que obtiene todos los barberos
    public List<Usuario> obtenerBarberos() { // Agrega esta anotación para indicar que el método devolverá una lista de objetos Usuario
        return usuarioRepository.findByRol("barbero"); // Busca todos los usuarios en la base de datos que tengan el rol "barbero" y devuelve la lista de objetos encontrados
    }
}