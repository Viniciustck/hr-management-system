package model;

public class Coordenador extends Funcionario {

    public Coordenador(int idFuncionario, String nome) {
        super(idFuncionario, nome, "Coordenador");
    }


    @Override
    public int getLimiteHorasExtras() {
        return 5;
    }
}
