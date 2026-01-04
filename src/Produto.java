public class Produto {
    private int id;
    private String nome;
    private int quantidade;
    private double preco;




    //cadastrar o produto
    public Produto(String nome, int quantidade, double preco){
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;



    }
    //atualizar
    public Produto(int id, String nome, int quantidade, double preco){
        this.id = id;
        this.nome = nome;
        this.quantidade = quantidade;
        this.preco = preco;


    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }
    public int getQuantidade(){
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public void atualizar(Produto produto) {
    }

    public void listar() {
    }
}
