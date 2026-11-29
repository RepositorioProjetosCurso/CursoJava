package src;

public class Principal {
    public static void main(String[] args) {

        Carro meuCarro = new Carro();
        meuCarro.fabricante = "Honda";
        meuCarro.modelo = "HRV";
        meuCarro.cor = "Vermelho";
        meuCarro.anoFabricacao = 2021;

        System.out.printf("Modelo: %s%n", meuCarro.modelo);
        System.out.printf("Ano: %d%n", meuCarro.anoFabricacao);

        Carro seuCarro = new Carro();
        seuCarro.fabricante = "BMW";
        seuCarro.modelo = "X6";
        seuCarro.cor = "Cinza";
        seuCarro.anoFabricacao = 2024;

        System.out.printf("Modelo: %s%n", seuCarro.modelo);
        System.out.printf("Ano: %d%n", seuCarro.anoFabricacao);
    }
}