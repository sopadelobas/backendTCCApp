/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.dev.backendOng.domain.service;

import br.dev.backendOng.domain.DTO.UsuarioDTO;
import br.dev.backendOng.domain.DTO.UsuarioResponseDTO;
import br.dev.backendOng.domain.model.Usuario;
import br.dev.backendOng.domain.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    // Lógica de validação e criação que estava no Controller
    public ResponseEntity<?> criarUsuario(UsuarioDTO dto) {
        if (usuarioRepository.existsByCpf(dto.getCpf())) {
            return ResponseEntity.badRequest().body("CPF já cadastrado.");
        }
        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            return ResponseEntity.badRequest().body("E-mail já cadastrado.");
        }

        Usuario u = new Usuario();
        u.setNome(dto.getNome());
        u.setCpf(dto.getCpf());
        u.setTelefone(dto.getTelefone());
        u.setDataNascimento(dto.getDataNascimento());
        u.setEmail(dto.getEmail());
        u.setSenha(passwordEncoder.encode(dto.getSenha()));

        Usuario salvo = usuarioRepository.save(u);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(UsuarioResponseDTO.fromEntity(salvo));
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }

    public boolean validarLogin(String email, String senha) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByEmail(email);
        
        if (usuarioOpt.isPresent()) {
            Usuario usuario = usuarioOpt.get();
            // Compara a senha informada com o hash guardado na base de dados
            return passwordEncoder.matches(senha, usuario.getSenha());
        }
        
        return false;
    }
}
