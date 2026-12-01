
public abstract class ProcessadorTexto {
	/**
     * Template Method (marcado como final para impedir que subclasses alterem
     * a sequência fixa das etapas do algoritmo).
     */
    public final String processarTexto(String entrada) {
        if (entrada == null) {
            return null;
        }
        char[] caracteres = extrairCaracteres(entrada);
        char[] caracteresConvertidos = converterCaracteres(caracteres);
        return juntarCaracteres(caracteresConvertidos);
    }

    // Etapa comum 1: extrai os caracteres da string original
    protected char[] extrairCaracteres(String texto) {
        return texto.toCharArray();
    }

    // Etapa variável (primitiva abstrata): cada subclasse implementa sua regra de conversão
    protected abstract char[] converterCaracteres(char[] chars);

    // Etapa comum 2: reconstrói a String a partir do vetor de caracteres convertido
    protected String juntarCaracteres(char[] chars) {
        return new String(chars);
    }
}
