public class TesteDeConversaoDeTipos {
    static void main() {
        // Para fazer o casting coloque parenteses com tipo para qual vai ser convertido (Tipo)
        int meuInt = 150000000;
        double meuDouble = 15.1;
        float meuFloat = 18.2f;
        long meuLong = 100000000000000000L;
        byte meuByte = 127;
        short meuShort = 4000;

        double castingItoD = meuInt;
        int castingDtoI = (int) meuDouble;
        float castingItoF = (float) meuInt;
        byte castingLtoB = (byte) meuLong;
        int castingFtoI = (int) meuFloat;
        short castingBtoS = (short) meuByte;
        long castingStoL =  (long) meuShort;

        System.out.println(castingItoD);
        System.out.println(castingDtoI);
        System.out.println(castingItoF);
        System.out.println(castingLtoB);
        System.out.println(castingFtoI);
        System.out.println(castingBtoS);
        System.out.println(castingStoL);

    }
}
