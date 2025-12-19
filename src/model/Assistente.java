package model;

public class Assistente extends Funcionario{

    public Assistente(int idFuncionario, String nome) {
        super(idFuncionario, nome, "Assistente");
    }

    @Override
    public int getLimiteHorasExtras(){
        return 3;
    }

}
