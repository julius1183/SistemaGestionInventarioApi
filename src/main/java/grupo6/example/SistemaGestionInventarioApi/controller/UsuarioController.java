package grupo6.example.SistemaGestionInventarioApi.controller;

import org.springframework.web.bind.annotation.RestController;

import grupo6.example.SistemaGestionInventarioApi.models.UsuarioModel;
import grupo6.example.SistemaGestionInventarioApi.services.UsuarioService;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/usuario")



public class UsuarioController {
    @Autowired
    private UsuarioService usuarioService;

    //GET
    @GetMapping
    public ArrayList<UsuarioModel> getUsuario() {
        return usuarioService.getUsuario();
    }
    //POST
    @PostMapping
    public UsuarioModel createUsuario(@RequestBody UsuarioModel usuario) {
        return this.usuarioService.saveUsuario(usuario);
    }
    //GET BY ID
    @GetMapping( path = "/{id}")
    public UsuarioModel getUsuarioById(@PathVariable("id") Long id) {
        return this.usuarioService.getUsuarioById(id);
    }
    //UPDATE
    @PutMapping( path = "/{id}")
    public UsuarioModel updateUsuario(@RequestBody UsuarioModel usuario, @PathVariable("id") Long id) {
        return this.usuarioService.updateUsuario(usuario, id);
    }
    //DELETE
    @DeleteMapping( path = "/{id}") 
    public String deleteUsuario(@PathVariable("id") Long id) {
        return this.usuarioService.deleteUsuario(id);
    }
    



}
