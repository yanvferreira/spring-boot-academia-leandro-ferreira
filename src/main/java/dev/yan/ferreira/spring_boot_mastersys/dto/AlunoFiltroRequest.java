package dev.yan.ferreira.spring_boot_mastersys.dto;

public record AlunoFiltroRequest(
    String nome,
    String email,
    String celular,
    String cidade,
    String estado
) {

}
