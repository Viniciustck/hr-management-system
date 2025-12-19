package model;

public class Estagiario extends Funcionario{


    public Estagiario(int idFuncionario, String nome) {
        super(idFuncionario, nome, "Estagiario");

    }

    @Override
    public boolean podeRegistrarPonto() {
        return false;
    }
}
