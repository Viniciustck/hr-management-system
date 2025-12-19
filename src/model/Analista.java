package model;

public class Analista extends Funcionario{

    public Analista(int idFuncionario, String nome) {
        super(idFuncionario, nome, "Analista");
    }

    @Override
    public int getLimiteHorasExtras(){
        return 3;
    }

}
