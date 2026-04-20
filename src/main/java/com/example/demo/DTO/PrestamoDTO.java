package com.example.demo.DTO;

import java.time.LocalDate;

import lombok.Data;

@Data
class PrestamoDTO {
    public Long usuarioId;
    public Long equipoId;
    public LocalDate fechaDevolucion;
}