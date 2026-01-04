import java.util.Scanner;




public class Main {
    public static void main(String[] args){
        ProdutoDAO dao = new ProdutoDAO();
        int opcao;
        Scanner ler = new Scanner(System.in);
        do{
            System.out.println("===== Gerenciador de Estoque =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar produtos");
            System.out.println("4 - Remover produto");
            System.out.println("5 - Remover UMA unidade do produto");
            System.out.println("0 - Sair");
            System.out.println("Opcão:");
            opcao = ler.nextInt();
            ler.nextLine();
            switch (opcao){

                case 1:
                    System.out.println("Nome: ");
                    String nome = ler.nextLine();
                    System.out.println("Quantidade:");
                    int quantidade = ler.nextInt();
                    System.out.println("Preço: ");
                    double preco = ler.nextDouble();

                    dao.inserir(new Produto (nome, quantidade, preco));
                    break;

                case 2:
                    dao.listar();
                    break;

                case 3:
                    int Idexistente = ler.nextInt();
                    ler.nextLine();

                    System.out.println("Nome novo: ");
                    String novoNome = ler.nextLine();


                    System.out.print("Nova quantidade: ");
                    int novaQuantidade = ler.nextInt();

                    System.out.print("Novo preço: ");
                    double novoPreco = ler.nextDouble();


                    dao.atualizar(new Produto(Idexistente, novoNome, novaQuantidade, novoPreco));
                    break;

                case 4:
                    System.out.println("ID do produto: ");
                    int idRemover = ler.nextInt();
                    dao.remover(idRemover);
                    break;
                case 5:
                    System.out.println("ID do produto: ");
                    int idRemoverUma = ler.nextInt();
                    dao.removerUmaUnidade(idRemoverUma);
                    break;

            }

            } while (opcao != 0);
            ler.close();
            System.out.println("Gerenciador encerrado!");
        }
    }
