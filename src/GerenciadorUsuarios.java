import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorUsuarios {

    private List<Usuario> usuarios = new ArrayList<>();

    public void adicionar(Usuario u){
        usuarios.add(u);
    }

    public void ListarTodos(){
        if(usuarios.isEmpty()){
            System.out.println("Nenhum usuário cadastrado");
        }else {
            usuarios.forEach(System.out::println);
        }
    }

    public boolean temUsuarios(){
        return !usuarios.isEmpty();
    }

    public void deletar(String email){
        boolean removeu = usuarios.removeIf(u -> u.email().equalsIgnoreCase(email));
        if(removeu){
            System.out.println("Usuário removido com sucesso!");
        }else {
            System.out.println("Usuário não encontrado");
        }
    }

    private final Path arquivo = Path.of("usarios.tsx");

    public void salvarDados(){
        try{
            List<String> linhas = usuarios.stream()
                    .map(Usuario::toCsv)
                    .toList();
            Files.write(arquivo, linhas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            System.out.println("Dados salvo com sucesso");
        }catch (IOException e){
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    public void carregarDados(){
        if(!Files.exists(arquivo)) return;

        try {
            List<String> linhas = Files.readAllLines(arquivo);
            usuarios.clear();

            for(String linha: linhas){
                String[] partes = linha.split(";");

                Usuario u = new Usuario(partes[0], Integer.parseInt(partes[1]),partes[2]);
                usuarios.add(u);
            }
            System.out.println("Dados carregados: " + usuarios.size() + "usuários.");
        }catch (IOException e){
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
    }
}
