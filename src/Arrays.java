public class Arrays {
    static void main() {
//        int[] numbers = new int[10];
//        numbers[0] = 5;
//        numbers[1] = 10;
//        numbers[2] = 20;
//        numbers[3] = 30;
//        numbers[4] = 40;
//        numbers[5] = 50;
//        numbers[6] = 60;
//        numbers[7] = 70;
//        numbers[8] = 80;
//        numbers[9] = 90;
//        System.out.println(numbers[0]);
//        System.out.println(numbers[1]);
//        System.out.println(numbers[2]);
//        System.out.println(numbers[3]);
//        System.out.println(numbers[4]);
//        System.out.println(numbers[5]);
//        System.out.println(numbers[6]);
//        System.out.println(numbers[7]);
//        System.out.println(numbers[8]);
//        System.out.println(numbers[9]);
//
//        int[] minhaColecao = {10, 20, 30 , 40 , 50};
//        System.out.println(minhaColecao[0]);
//        System.out.println(minhaColecao[1]);
//        System.out.println(minhaColecao[2]);
//        System.out.println(minhaColecao[3]);
//        System.out.println(minhaColecao[4]);
//
//        String[] stringArray = new String[10];
//
//        for(int i=0; i < stringArray.length; i++) {
//            stringArray[i] = "String no " + i;
//        }
//
//        for(int i=0; i < stringArray.length; i++) {
//            System.out.println( stringArray[i] );
//        }

        int[][] intArray = new int[10][20];

        for(int i=0; i < intArray.length; i++){
            for(int j=0; j < intArray[i].length; j++){
                System.out.println("i: " + i + ", j: " + j);
            }
        }
    }
}
