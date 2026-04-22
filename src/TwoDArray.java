public class TwoDArray {
    public static void main(String[] args){
        int[][] fruits = {{1,2,3},{4,5,6},{6,7,8,9}};
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++) System.out.print(fruits[i][j]+" ");
            System.out.println();
        }
    }
}
