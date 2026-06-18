package dev.yan.ferreira.spring_boot_mastersys.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.yan.ferreira.spring_boot_mastersys.domain.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    boolean existsByEmail(String email);

}
