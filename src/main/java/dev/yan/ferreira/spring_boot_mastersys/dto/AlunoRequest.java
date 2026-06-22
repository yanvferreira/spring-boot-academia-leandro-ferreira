package dev.yan.ferreira.spring_boot_mastersys.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Past;

import dev.yan.ferreira.spring_boot_mastersys.domain.Aluno;

public record AlunoRequest(
    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 150, message = "O nome deve ter o máximo de 150 caracteres.")
    String nome,

    @Past(message = "A data de nascimento deve estar no passado")
    LocalDate dataNacimento,

    @Size(max = 1, message = "O sexo deve ter 1 caracter")
    String sexo,

    @Size(max = 30, message = "O campo telefone deve ter no máximo 30 caracteres")
    String telefone,

    @Size(max = 30, message = "O campo telefone deve ter no máximo 30 caracteres")
    String celular,

    @Email(message = "E-mail inválido")
    @Size(max = 150, message = "E-mail deve ter no máximo 150 caracteres")
    String email,

    String observacao,

    @Size(max = 150, message = "Endereço deve ter no máximo 150 caracteres")
    String endereco,

    @Size(max = 100, message = "Número deve ter no máximo 100 caracteres")
    String numero,

    @Size(max = 100, message = "Bairro deve ter no máximo 100 caracteres")
    String bairro,

    @Size(max = 150, message = "Cidade deve ter no máximo 150 caracteres")
    String cidade,

    @Size(max = 2, message = "Estado deve ter 2 caracteres")
    String estado,

    @Size(max = 20, message = "CEP deve ter no máximo 20 caracteres")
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
