package java_Sistemas_do_Dia_a_Dia_3.Entities;

public final class Hospede {

    private String nome;

    public Hospede(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public String toString() {
        return "Hospede{" +
                "nome='" + nome + '\'' +
                '}';
    }
}