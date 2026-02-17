import java.lang.Math;
public class OperaçõesMatemáticas {
    static void main() {
//        int result = 10;
//        result += 20;
//        System.out.println(result);
//
//        int sub = 200 - 10 - 20;
//        System.out.println(sub);
//
//        int diff = 200 - (-10);
//        System.out.println(diff);
//
//        int div = 100 / (10 / 2);
//        System.out.println(div);
//        int rest = 15;
//        int meuResto = rest % 4;
//        System.out.println(meuResto);
//        double divisao = 15;
//        double ponto = divisao / 2;
//        System.out.println(ponto);

        double resultDbl3 = 0D;
        System.out.println("resultDbl3 = " + resultDbl3);

        for(int i=0; i<100; i++){
            resultDbl3 += 0.01D;
        }
        System.out.println("resultDbl3 = " + resultDbl3);
        int meuNegativo = -567;
        System.out.println(Math.abs(meuNegativo));

        double redondo = 6.167;
        System.out.println(Math.ceil(redondo));
        System.out.println(Math.floor(redondo));

        int menor = 200;
        int maior = 1000;
        System.out.println(Math.min(menor , maior));
        double round = 1.499;
        double round2 = 1.401;
        System.out.println(Math.round(round));
        System.out.println(Math.round(round2));
        double random = Math.random();
        System.out.println(random);
    }
}
