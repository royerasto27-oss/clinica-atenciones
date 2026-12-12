package com.unsch.clinica.auth;

import java.util.List;

public record LoginResponse(String token, String tipo, List<String> roles) {}
