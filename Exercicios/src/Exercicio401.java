/*Crie uma hierarquia de classes para tratar os tipos de ingresso que podem ser comercializados em um cinema. O ingresso deve ter um 
valor, nome do filme e informar se é dublado ou legendado. A partir desse ingresso devem ser criados os tipos Meia entrada e ingresso 
família. Cada ingresso deve ter um método que retorna o seu valor real ( baseado no valor informado na criação do ingresso) para os de 
meia entrada o seu valor deve ser de metade do valor, para os ingressos família deve-se retornar o valor multiplicado pelo número de 
pessoas e fornecer um desconto de 5% quando o número de pessoas for maior que 3. */

public class Exercicio401 {
    public static void main(String[] args) {
        Ingresso ingresso = new Ingresso(20, "Todo mundo gosta de JAVA?", Ingresso.Idioma.DUBLADO);
        MeiaEntrada meia = new MeiaEntrada(20, "Todo mundo gosta de JAVA?", Ingresso.Idioma.DUBLADO);
        Familia familia1 = new Familia(20, "Todo mundo gosta de JAVA?", Ingresso.Idioma.DUBLADO, 3);
        Familia familia2 = new Familia(20, "Todo mundo gosta de JAVA?", Ingresso.Idioma.DUBLADO, 5);
        System.out.println(ingresso.getNomeFilme() + " - " + ingresso.getIdioma() + " - R$ " + ingresso.valorFinal());
        System.out.println(meia.getNomeFilme() + " - " + meia.getIdioma() + " - R$ " + meia.valorFinal());
        System.out.println(familia1.getNomeFilme() + " - " + familia1.getIdioma() + " - R$ " + familia1.valorFinal());
        System.out.println(familia2.getNomeFilme() + " - " + familia2.getIdioma() + " - R$ " + familia2.valorFinal());
    }
}