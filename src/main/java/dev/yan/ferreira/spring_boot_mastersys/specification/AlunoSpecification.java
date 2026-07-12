package dev.yan.ferreira.spring_boot_mastersys.specification;

import org.springframework.data.jpa.domain.Specification;

import dev.yan.ferreira.spring_boot_mastersys.domain.Aluno;
import dev.yan.ferreira.spring_boot_mastersys.dto.AlunoFiltroRequest;

public class AlunoSpecification {

    public static Specification<Aluno> comFiltros(AlunoFiltroRequest filtro) {
        return Specification.where(nomeContem(filtro.nome()))
            .and(emailContem(filtro.email()))
            .and(celularContem(filtro.celular()))
            .and(cidadeContem(filtro.cidade()))
            .and(estadoIgual(filtro.estado()));

    }

    private static Specification<Aluno> estadoIgual(String estado) {
        return (root, query, builder) -> {
            if (estado == null || estado.isBlank()) {
                return null;
            }

            return builder.equal(builder.upper(root.get("estado")), estado.toUpperCase());
        };
    }

    private static Specification<Aluno> cidadeContem(String cidade) {
        return (root, query, cb) -> {
            if (cidade == null || cidade.isBlank()) {
                return null;
            }

            return cb.like(cb.lower(root.get("cidade")), "%" + cidade.toLowerCase() + "%");
        };
    }

    private static Specification<Aluno> celularContem(String celular) {
        return (root, query, cb) -> {
            if (celular == null || celular.isBlank()) {
                return null;
            }

            return cb.like(cb.lower(root.get("celular")), "%" + celular.toLowerCase() + "%");
        };
    }

    private static Specification<Aluno> emailContem(String email) {
        return (root, query, cb) -> {
            if (email == null || email.isBlank()) {
                return null;
            }

            return cb.like(cb.lower(root.get("email")), "%" + email.toLowerCase() + "%");
        };
    }

    private static Specification<Aluno> nomeContem(String nome) {
        return (root, query, cb) -> {
            if (nome == null || nome.isBlank()) {
                return null;
            }

            return cb.like(cb.lower(root.get("nome")), "%" + nome.toLowerCase() + "%");
        };
    }
}
