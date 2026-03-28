public class Carro{

    String marca;
    String modelo;
    String cor;
    int ano;
    double preco;
    boolean ligado;

    public Carro(String marca, String modelo, String cor, int ano, double preco) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.preco = preco;
        this.ligado = false;


    }
    public void ligar () {
        ligado = true;
        System.out.println(marca + " " + modelo + "está LIGADO!");
    }
    public void deligar () {
        ligado = false;
        System.out.println(marca + " " + modelo + "está desligado");
    }
    public void acelerar () {
        if (ligado) {
            System.out.println(marca + " " + modelo + "está acelerando");

        } else {
            System.out.println("Ligue o carro primeiro");
        }

    }
    public void mostrarInfo(){
        System.out.println("\n=== " + marca + " " + modelo + " ===");
        System.out.println("Ano: " + ano);
        System.out.println("Cor: " + cor);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Status: " + (ligado ? "Ligado " : "Desligado "));
        System.out.println("===========================\n");
    }
}

