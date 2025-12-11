package com.mypet.dto;

import com.mypet.modelo.Pet;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class PetDto {

    private Long id;

    // @NotBlank(message = "O nome é obrigatório")
    // @NotEmpty(message = "Campo não pode estar vazio")
    // @NotBlank(message = "O campo não pode ser nulo nem só com espaços")
    // @Size(min = 3, max = 50, message = "O nome deve ter entre 3 e 50 caracteres")
    // @Pattern(regexp = "^[A-Za-z]+$", message = "Somente letras são permitidas")
    private String nome;

    // @NotNull(message = "A idade do pet é obrigatorio")
    // @NotEmpty(message = "Campo não pode estar vazio")
    // @NotBlank(message = "O campo não pode ser nulo nem só com espaços")
    // @Positive(message = "A idade deve ser positivo")
    private String idade;

    // @NotBlank(message = "A Raça do pet é obrigatória")
    // @NotEmpty(message = "Campo não pode estar vazio")
    // @NotBlank(message = "O campo não pode ser nulo nem só com espaços")
    // @Size(min = 3, max = 30, message = "A raça deve ter entre 3 e 30 caracteres")
    private String raca;

    // @NotBlank(message = "O porte do pet é obrigatório")
    // @NotEmpty(message = "Campo não pode estar vazio")
    // @NotBlank(message = "O campo não pode ser nulo nem só com espaços")
    // @Size(min = 4, max = 10, message = "O porte deve ter entre 4 e 10 caracteres")
    private String porte;

    // @NotBlank(message = "O sexo do pet é obrigatório")
    // @NotEmpty(message = "Campo não pode estar vazio")
    // @NotBlank(message = "O campo não pode ser nulo nem só com espaços")
    // @Size(min = 5, max = 5, message = "O sexo deve ter entre 5 e 5 caracteres")
    private String sexo;

    // @NotBlank(message = "A cor do pet ")
    // @NotBlank(message = "O campo não pode ser nulo nem só com espaços")
    // @NotEmpty(message = "Campo não pode estar vazio")
    private String cor;

    private Long user;

    // @NotBlank(message = "O nome do responsavel do pet não pode estar vazio")
    private ResponsavelDto responsavelDto;

    @Deprecated
    public PetDto() {
    }

    public PetDto(String nome, String idade, String raca, String porte, String sexo, String cor,
            Long user, ResponsavelDto responsavelDto) {
        this.nome = nome;
        this.idade = idade;
        this.raca = raca;
        this.porte = porte;
        this.sexo = sexo;
        this.cor = cor;
        this.user = user;
        this.responsavelDto = responsavelDto;
    }
      
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getIdade() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public ResponsavelDto getResponsavelDto() {
        return responsavelDto;
    }

    public void setResponsavelDto(ResponsavelDto responsavelDto) {
        this.responsavelDto = responsavelDto;
    }

    @Override
    public String toString() {
        return "PetDto [id=" + id + ", nome=" + nome + ", idade=" + idade + ", raca=" + raca + ", porte=" + porte
                + ", sexo=" + sexo + ", cor=" + cor + ", user=" + user + ", responsavelDto=" + responsavelDto + "]";
    }

    public Pet novoPet(){
        return new Pet(nome, idade, raca, porte, sexo, cor);
    }
    
}
