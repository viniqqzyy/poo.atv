import java.util.ArrayList;
import java.util.Scanner;

public class agendaContato {
    private ArrayList<Contato> contatos;
    private Scanner scanner;

    public agendaContato() {
        this.contatos = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void executar() {
        int opcao;
        do {
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1:
                    adicionarContato();
                    break;
                case 2:
                    buscarContato();
                    break;
                case 3:
                    removerContato();
                    break;
                case 4:
                    listarContatos();
                    break;
                case 5:
                    System.out.println("Encerrando a agenda...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 5);
    }

    private void exibirMenu() {
        System.out.println("\n=== AGENDA DE CONTATOS ===");
        System.out.println("1. Adicionar Contato");
        System.out.println("2. Buscar Contato");
        System.out.println("3. Remover Contato");
        System.out.println("4. Listar Todos os Contatos");
        System.out.println("5. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void adicionarContato() {
        System.out.println("\n== Adicionar Novo Contato ==");
        
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        
        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();

        Contato novoContato = new Contato(nome, telefone, email);
        contatos.add(novoContato);
        System.out.println("Contato adicionado com sucesso!");
    }

    private void buscarContato() {
        System.out.println("\n== Buscar Contato ==");
        System.out.print("Digite o nome do contato: ");
        String nome = scanner.nextLine();

        boolean encontrado = false;
        for (Contato c : contatos) {
            if (c.getNome().toLowerCase().contains(nome.toLowerCase())) {
                System.out.println(c);
                encontrado = true;
            }
        }
        
        if (!encontrado) {
            System.out.println("Contato não encontrado.");
        }
    }

    private void removerContato() {
        System.out.println("\n== Remover Contato ==");
        System.out.print("Digite o nome do contato a ser removido: ");
        String nome = scanner.nextLine();

        boolean removido = false;
        for (int i = 0; i < contatos.size(); i++) {
            if (contatos.get(i).getNome().equalsIgnoreCase(nome)) {
                contatos.remove(i);
                System.out.println("Contato removido com sucesso!");
                removido = true;
                break;
            }
        }

        if (!removido) {
            System.out.println("Contato não encontrado.");
        }
    }

    private void listarContatos() {
        System.out.println("\n== Lista de Contatos ==");
        if (contatos.isEmpty()) {
            System.out.println("Agenda vazia.");
            return;
        }

        for (int i = 0; i < contatos.size(); i++) {
            System.out.println((i + 1) + ". " + contatos.get(i));
        }
    }
}

class Contato {
    private String nome;
    private String telefone;
    private String email;

    public Contato(String nome, String telefone, String email) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + 
               ", Telefone: " + telefone + 
               ", Email: " + email;
    }
}
