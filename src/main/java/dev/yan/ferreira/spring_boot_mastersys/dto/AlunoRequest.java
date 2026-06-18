package dev.yan.ferreira.spring_boot_mastersys.dto;

import java.time.LocalDate;

import dev.yan.ferreira.spring_boot_mastersys.domain.Aluno;

public record AlunoRequest(
    String nome,
    LocalDate dataNacimento,
    String sexo,
    String telefone,
    String celular,
    String email,
    String observacao,
    String endereco,
    String numero,
    String bairro,
    String cidade,
    String estado,
    String cep
) {

    public Aluno toEntity() {
        Aluno aluno = new Aluno();
        preencher(aluno);
        return aluno;
    }

    public void preencher(Aluno aluno) {
        aluno.setNome(nome);
        aluno.setDataNacimento(dataNacimento);
        aluno.setSexo(sexo);
        aluno.setTelefone(telefone);
        aluno.setCelular(celular);
        aluno.setEmail(email);
        aluno.setObservacao(observacao);
        aluno.setEndereco(endereco);
        aluno.setNumero(numero);
        aluno.setBairro(bairro);
        aluno.setCidade(cidade);
        aluno.setEstado(estado);
        aluno.setCep(cep);
    }
}
