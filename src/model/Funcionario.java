package model;

public class Funcionario {

    private int idFuncionario;
    private String nome;
    private String tipoFuncionario;


    public boolean podeRegistrarPonto(){
        return true;
    }

    public int getLimiteHorasExtras(){
        return 0;
    }

    public Funcionario(int idFuncionario, String nome, String tipoFuncionario) {
        this.idFuncionario = idFuncionario;
        this.nome = nome;
        this.tipoFuncionario = tipoFuncionario;
    }

    public int getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoFuncionario() {
        return tipoFuncionario;
    }

    public void setTipoFuncionario(String tipoFuncionario) {
        this.tipoFuncionario = tipoFuncionario;
    }
}


