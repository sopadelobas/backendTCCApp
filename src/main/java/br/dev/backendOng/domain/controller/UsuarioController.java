package br.dev.backendOng.domain.controller;

import br.dev.backendOng.domain.DTO.UsuarioDTO;
import br.dev.backendOng.domain.DTO.UsuarioResponseDTO;
import br.dev.backendOng.domain.model.Usuario;
import br.dev.backendOng.domain.repository.UsuarioRepository;
import br.dev.backendOng.domain.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarTodos() {
        List<UsuarioResponseDTO> usuarios = usuarioRepository.findAll()
                .stream()
                .map(UsuarioResponseDTO::fromEntity)
                .toList();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> buscarPorId(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .map(u -> ResponseEntity.ok(UsuarioResponseDTO.fromEntity(u)))
                .orElse(ResponseEntity.notFound().build());
    }

    @Autowired
    private UsuarioService usuarioService; // Certifica-te de que tens o serviço injetado aqui

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody UsuarioDTO dto) {
        return usuarioService.criarUsuario(dto);
    }
}
