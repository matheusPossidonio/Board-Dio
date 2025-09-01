
public class PerfilDestaque {
    private String nome;
    private int idade;
    private String habilidades;

    public PerfilDestaque(String nome, int idade, String habilidades) {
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

    public String getHabilidades() {
        return habilidades;
    }

    @Override
    public String toString() {
        return "Perfil de Destaque:\n" +
                "Nome: " + nome + "\n" +
                "Idade: " + idade + "\n" +
                "Habilidades: " + habilidades;
    }
}
