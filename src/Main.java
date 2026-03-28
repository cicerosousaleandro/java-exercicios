//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Carro carro1 = new Carro("Fiat", "Uno", "Prata",2023, 35000.0);
        Carro carro2 = new Carro("Honda", "Civic", "Preto", 2023, 120000.0);
        carro1.mostrarInfo();
        carro1.acelerar();
        carro1.acelerar();

    }
}