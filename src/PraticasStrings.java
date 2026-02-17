import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class PraticasStrings {
    static void main() {
       /* String criacao = "Criação String";
        String criacao1 = new String("Criação String");
        String criacao2 = "Criação String";

        //System.out.println(criacao);
        //System.out.println(criacao1);
        //System.out.println(criacao2);

        String identacao1 = "\tMinha String";
        String identacao2 = "\\Minha String";
        String identacao3 = "\rprograma string novo";
        String identacao4 = "Minha \nString";


        //System.out.println(identacao1);
        //System.out.println(identacao2);
        //System.out.println(identacao3);
        //System.out.println(identacao4);

        String blocoDeTexto = """
                Eu vos conjuro, filhas de Jerusalém, 
                pelas gazelas e veados do campo, que 
                não perturbeis nem acordeis a minha 
                amada, até que ela queira""";

        System.out.println(blocoDeTexto);

        String conc = "Vamos fugir";
        String con1 = " Pra outro lugar";
        String conc2 = " vamos fugir";
        boolean teste = false;


        while (!teste) {
            String teste1 = "O que ";
            String teste2 = "você quer?";
            int teste3 = 34;
            System.out.println(teste1 + teste3);}*/

        /*String bomDeus = "oSenhoreomeupastorenadamefaltara";
        String agradecimento = "Amém";

        int tamanho = bomDeus.length();
        String parte = agradecimento.substring(0 , 2);

        System.out.println(tamanho);
        System.out.println(parte);

       int local = agradecimento.indexOf('m');
       int local1 = bomDeus.indexOf("r");
        System.out.println(local);
        System.out.println(local1);*/

//        String igual = "Meu Java";
//        String igual1 = "Meu java";
//        String igual2 = "MEU JAVA";
//        String igual3 = " Meu Java ";
        /*System.out.println(igual == igual3);
        System.out.println(igual.equals(igual1));
        System.out.println(igual.equalsIgnoreCase(igual2));
        System.out.println(igual.startsWith("M"));
        System.out.println(igual.endsWith("n"));
        System.out.println(igual.compareTo(igual1));
        System.out.println(igual3.trim());*/

//        System.out.println(igual.replace("a" , "o"));
//        System.out.println(igual.replaceFirst("a" , "o"));
//        System.out.println(igual.replaceAll("a" , "u"));
//        String[] palavras = "Eu amo jogar ouvir música e codar".split(" ");
//        System.out.println(palavras[4]);
//String[] palavras = "Eu amo jogar ouvir música e codar".split(" ");
//        System.out.println(palavras[4]);
//            int numeroTeste = 678;
//            double pontoFlutuante = 67.5;
//
//            String.valueOf(numeroTeste);
//            String.valueOf(pontoFlutuante);
//        System.out.println(pontoFlutuante);
//        String numero = "678";
//         int meuNumero = Integer.parseInt(numero);
//        System.out.println(meuNumero);
//        numero.getBytes(StandardCharsets.UTF_8);
        String meuNome = "%s Soares Palacio";
        String maiusculo = meuNome.toUpperCase();
        String minusculo = meuNome.toLowerCase();

        System.out.println(meuNome);
        System.out.println(maiusculo);
        System.out.println(minusculo);
        System.out.println(meuNome.formatted("Daniel"));
        System.out.println("Theo".charAt(2));

    }
}
