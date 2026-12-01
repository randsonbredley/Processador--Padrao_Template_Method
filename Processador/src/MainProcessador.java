
public class MainProcessador {
	public static void main(String[] args) {
        String textoOriginal = "Padroes de Projeto em Java - IFPE";

        ProcessadorTexto paraMaiusculo = new TudoMaiuscula();
        ProcessadorTexto paraMinusculo = new TudoMinuscula();

        System.out.println("Original:  " + textoOriginal);
        System.out.println("Maiúscula: " + paraMaiusculo.processarTexto(textoOriginal));
        System.out.println("Minúscula: " + paraMinusculo.processarTexto(textoOriginal));
    }
}
