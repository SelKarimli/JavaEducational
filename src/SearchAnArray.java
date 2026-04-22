public class SearchAnArray {
    public static void main(String[] args){
        int[] n = {1,2,6,3,8,4};
        int target=9;
        boolean isFound=false;
        for(int i = 0;i<n.length;i++)
            if(target==n[i]){
                System.out.println(i+"indexinde tapildi Yuppie");
                isFound=true;
                break;
            }
        if(!isFound) System.out.println("tapilmadi brat");
        String[] fruits = {"alma","banan","leblebi","heri","sefteli"};
        String tartar ="leblebi";
        isFound=false;
        for(int i = 0;i<fruits.length;i++)
            if(fruits[i].equals(tartar)){
                //string olanda memory adresler compare olunur onun
                // ucun gerek sen equalsdan istifade edesen bro
                System.out.println(i+" indexinde tapildi Yuppie");
                isFound=true;
                break;
            }
        if(!isFound) System.out.println("tapilmadi brat");
    }
}
