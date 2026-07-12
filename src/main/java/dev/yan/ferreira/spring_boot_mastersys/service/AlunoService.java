package dev.yan.ferreira.spring_boot_mastersys.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import dev.yan.ferreira.spring_boot_mastersys.domain.Aluno;
import dev.yan.ferreira.spring_boot_mastersys.dto.AlunoFiltroRequest;
import dev.yan.ferreira.spring_boot_mastersys.dto.AlunoRequest;
import dev.yan.ferreira.spring_boot_mastersys.dto.AlunoResponse;
import dev.yan.ferreira.spring_boot_mastersys.exception.RegraNegocioException;
import dev.yan.ferreira.spring_boot_mastersys.repository.AlunoRepository;
import dev.yan.ferreira.spring_boot_mastersys.specification.AlunoSpecification;

@Service
public class AlunoService {

    public final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public AlunoResponse cadastrar(AlunoRequest alunoRequest) {
        if (alunoRequest.email() != null && alunoRepository.existsByEmail(alunoRequest.email())) {
            throw new RegraNegocioException("Já existe um aluno com este email");
        }

        Aluno aluno = alunoRequest.toEntity();
        Aluno alunoSalvo = alunoRepository.save(aluno);
        return AlunoResponse.fromEntity(alunoSalvo);
    }

    public Page<AlunoResponse> listar(AlunoFiltroRequest filtro, Pageable pageable) {
        return alunoRepository.findAll(AlunoSpecification.comFiltros(filtro), pageable).map(AlunoResponse::fromEntity);
    }

    public AlunoResponse buscarPorId(Long id) {
        Aluno aluno = alunoRepository.findById(id)
            .orElseThrow(() -> new RegraNegocioException("Aluno não encontrado"));

        return AlunoResponse.fromEntity(aluno);
    }

    public AlunoResponse atualizar(Long id, AlunoRequest alunoRequest) {
        Aluno aluno = alunoRepository.findById(id)
            .orElseThrow(() -> new RegraNegocioException("Aluno não encontrado"));

        alunoRequest.preencher(aluno);
        Aluno alunoAtualizado = alunoRepository.save(aluno);
        return AlunoResponse.fromEntity(alunoAtualizado);
    }

    public void excluir(Long id) {
        Aluno aluno = alunoRepository.findById(id)
            .orElseThrow(() -> new RegraNegocioException("Aluno não encontrado"));

        alunoRepository.delete(aluno);
    }

}
