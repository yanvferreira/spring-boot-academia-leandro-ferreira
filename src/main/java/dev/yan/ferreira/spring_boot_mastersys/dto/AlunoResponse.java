package dev.yan.ferreira.spring_boot_mastersys.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import dev.yan.ferreira.spring_boot_mastersys.domain.Aluno;

public record AlunoResponse(
    Long id,
    String nome,
    LocalDate dataNacimento,
    String sexo,
    String celular,
    String email,
    String cidade,
    String estado,
    LocalDateTime criadoEm
) {

    public static AlunoResponse fromEntity(Aluno aluno) {
        return new AlunoResponse(
            aluno.getId(),
            aluno.getNome(),
            aluno.getDataNacimento(),
            aluno.getSexo(),
            aluno.getCelular(),
            aluno.getEmail(),
            aluno.getCidade(),
            aluno.getEstado(),
            aluno.getCriadoEm()
        );
    }
}
