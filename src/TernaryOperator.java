public class TernaryOperator {
    public static void main(String[] args){
        int score=70;
        String neoldu = (score>=51) ? "PASS" : "FAIL";
        System.out.println(neoldu);
        int n = 3;
        String cutyatek = (n%2==0) ? "cut" : "tek";
        System.out.println(cutyatek );
        int saatnormal = 13;
        int saat12 = (saatnormal>12) ? saatnormal-12:saatnormal;
        System.out.println(saat12);
    }
}
