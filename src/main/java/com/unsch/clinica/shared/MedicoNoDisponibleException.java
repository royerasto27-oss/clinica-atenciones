package com.unsch.clinica.shared;

public class MedicoNoDisponibleException extends RuntimeException {
    public MedicoNoDisponibleException(String mensaje) { super(mensaje); }
}
