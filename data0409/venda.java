package data0409;

import java.math.BigDecimal;

public class venda {
    public static void main(String[] args){
        Cidade cidade = new Cidade('Birigui','SP');
        Cliente cliente = new Cliente('João','joao@gmail.com',cidade);
        Pedido pedido = new Pedido(1,new Date(), new BigDecimal("258,57"), cliente);

        System.out.println("Pedido n° " + pedido.numero);
        System.out.println("Data: " + pedido.data);
        System.out.println("Cliente: " + pedido.cliente.nome);
        System.out.println("Cidade: " + pedido.cliente.cidade.nome);
        System.out.println("Valor: R$ " + pedido.valor);
    }
}
