package AulaJAVA;

public class aula2 {

    public static void main(String[] args) {
        Carro fusca = new Carro("verde", "vw", "1960");
        String info = fusca.informacoes();
        System.err.println(info);
        System.err.println("Chamando direto da classe Aula2");
    }
}

class Carro {
    String cor;
    String marca;
    String anoFabricao;

    Carro() {
        // Nao faco nada
    }

    Carro(String corDoCarro, String marcaDoCarro, String anoFabricacaoDoCarro) {
        this.cor = corDoCarro;
        this.marca = marcaDoCarro;
        this.anoFabricao = anoFabricacaoDoCarro;
    }

    public void acelerar() {
        System.out.print("O carro acelerou");
    }

    public String informacoes() {
        return "cor: " + cor + " - marca: " + marca + " - ano de fabricação: " + anoFabricao;
    }

    public void imprime_informacoes() {
        System.err.println("cor: " + cor + " - marca: " + marca + " - ano de fabricação: " + anoFabricao);
    }
}