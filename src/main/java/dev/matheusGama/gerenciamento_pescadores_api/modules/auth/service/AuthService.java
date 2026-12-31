package dev.matheusGama.gerenciamento_pescadores_api.modules.auth.service;

import dev.matheusGama.gerenciamento_pescadores_api.modules.auth.dto.request.LoginRequest;
import dev.matheusGama.gerenciamento_pescadores_api.modules.auth.dto.request.RegisterRequest;
import dev.matheusGama.gerenciamento_pescadores_api.modules.auth.dto.response.LoginResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.auth.dto.response.RegisterResponse;
import dev.matheusGama.gerenciamento_pescadores_api.modules.usuario.entity.Usuario;
import dev.matheusGama.gerenciamento_pescadores_api.modules.usuario.repository.UsuarioRepository;
import dev.matheusGama.gerenciamento_pescadores_api.security.CustomUserDetails;
import dev.matheusGama.gerenciamento_pescadores_api.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;

    public RegisterResponse register(RegisterRequest request) {
        String encryptedPassword = passwordEncoder.encode(request.password());

        Usuario usuario = new Usuario();

        usuario.setEmail(request.email());
        usuario.setPassword(encryptedPassword);
        usuario.setName(request.name());
        usuario.setRole(request.role());

        usuarioRepository.save(usuario);

        return new RegisterResponse(
                request.email(),
                request.role().name()
        );
    }

    public LoginResponse login(LoginRequest request) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(request.email(), request.password());
        var auth = authenticationManager.authenticate(usernamePassword);

        CustomUserDetails userDetails = (CustomUserDetails) auth.getPrincipal();
        Usuario usuario = userDetails.getUsuario();

        usuario.setUltimoAcesso(Instant.now());
        usuarioRepository.save(usuario);

        String token = jwtService.generateToken(userDetails.getUsuario());

        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        return new LoginResponse(token, roles);
    }
}
