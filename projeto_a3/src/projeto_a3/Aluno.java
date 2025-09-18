package projeto_a3;

class Aluno extends Pessoa {
    private String matricula;
    private double nota;

    public Aluno(String nome, int idade, String matricula, double nota) {
        super(nome, idade);
        this.matricula = matricula;
        this.nota = nota;
    }

    public String getMatricula() {
        return matricula;
    }

    public double getNota() {
        return nota;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", Matrícula: " + matricula + ", Nota: " + nota;
    }
}

