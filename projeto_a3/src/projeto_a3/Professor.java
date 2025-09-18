package projeto_a3;

class Professor extends Pessoa {
    private String disciplina;

    public Professor(String nome, int idade, String disciplina) {
        super(nome, idade);
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }

    @Override
    public String getDescricao() {
        return super.getDescricao() + ", Professor de " + disciplina;
    }
}

