package com.unsch.clinica.auth;

import com.unsch.clinica.persona.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Service
public class AuthService {

    private final UsuarioRepository usuarios;
    private final PacienteRepository pacientes;
    private final EmpleadoRepository empleados;
    private final PasswordEncoder encoder;
    private final JwtEncoder jwtEncoder;
    private final long minutos;

    public AuthService(UsuarioRepository usuarios, PacienteRepository pacientes,
                       EmpleadoRepository empleados, PasswordEncoder encoder, JwtEncoder jwtEncoder,
                       @Value("${app.jwt.expiration-minutes}") long minutos) {
        this.usuarios = usuarios; this.pacientes = pacientes; this.empleados = empleados;
        this.encoder = encoder; this.jwtEncoder = jwtEncoder; this.minutos = minutos;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest r) {
        Usuario u = usuarios.findByUsuario(r.usuario())
                .filter(x -> encoder.matches(r.contrasena(), x.getContrasena()))
                .orElseThrow(() -> new BadCredentialsException("Usuario o contraseña incorrectos"));

        List<String> roles = new ArrayList<>();
        Long personaId = u.getPersona().getId();
        pacientes.findByPersonaId(personaId).ifPresent(p -> roles.add("PACIENTE"));
        empleados.findByPersonaId(personaId).ifPresent(e -> roles.add(e.getRol().name()));

        Instant ahora = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(u.getUsuario())
                .issuedAt(ahora)
                .expiresAt(ahora.plus(minutos, ChronoUnit.MINUTES))
                .claim("roles", roles)
                .build();
        String token = jwtEncoder.encode(
                JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), claims)).getTokenValue();
        return new LoginResponse(token, "Bearer", roles);
    }
}
