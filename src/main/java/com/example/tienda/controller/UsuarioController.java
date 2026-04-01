package com.example.tienda.controller;

import com.example.tienda.model.Usuario;
import com.example.tienda.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // GET /usuarios → obtener todos  ← добавь это!
    @GetMapping
    public List<Usuario> getAll() {
        return usuarioService.getAll();
    }

    //GET /usuarios/1 -> obtenter por id
    @GetMapping("/{id}")
    public Optional<Usuario> getById(@PathVariable int id){
        return usuarioService.getById(id);
    }

    //POST /usuarios -> crear nuevo
    @PostMapping
    public Usuario save(@RequestBody Usuario usuario){
        return usuarioService.save(usuario);
    }

    //DELETE /usuarios/1 -> eliminar
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id){
        usuarioService.delete(id);
    }

}
