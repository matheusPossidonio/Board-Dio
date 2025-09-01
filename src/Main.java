
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        List<Usuario> usuarios = Arrays.asList(
            new Usuario("Alice", 30, Arrays.asList("Java", "Kotlin", "Spring")),
            new Usuario("Bob", 25, Arrays.asList("JavaScript", "React", "Node.js")),
            new Usuario("Charlie", 35, Arrays.asList("Python", "Django", "Machine Learning"))
        );

        // Filtra usuários com idade > 28 e cria o PerfilDestaque
        Optional<PerfilDestaque> perfilDestaque = usuarios.stream()
            .filter(u -> u.getIdade() > 28)
            .map(u -> new PerfilDestaque(
                    u.getNome(),
                    u.getIdade(),
                    u.getHabilidades().stream().collect(Collectors.joining(", "))
            ))
            .findFirst();

        // Exibe o perfil de destaque
        perfilDestaque.ifPresentOrElse(
            System.out::println,
            () -> System.out.println("Nenhum perfil de destaque encontrado.")
        );
    }
}
