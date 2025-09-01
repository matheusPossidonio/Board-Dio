
import java.util.List;

public class Usuario {
    private String nome;
    private int idade;
    private List<String> habilidades;

    public Usuario(String nome, int idade, List<String> habilidades) {
        this.nome = nome;
        this.idade = idade;
        this.habilidades = habilidades;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public List<String> getHabilidades() {
        return habilidades;
    }
}
