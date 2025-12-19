package model;

public class Gerente extends Funcionario {

    public Gerente(int idFuncionario, String nome) {
        super(idFuncionario, nome, "Gerente");
    }

    @Override
    public boolean podeRegistrarPonto(){
        return false;
    }
}
