package Exercitando1109;

public class ItemPedido {
    int sequencial;
    Produto produto;
    double quantidade;

     ItemPedido(int sequencial,Produto produto,double quantidade){
        this.sequencial = sequencial;
        this.produto = produto;
        this.quantidade = quantidade;
    }

     public double TotalValor(){
        return this.produto.preco * quantidade;
    }
}
