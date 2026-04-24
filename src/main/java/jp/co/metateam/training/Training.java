package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int i =10;
        int n =30;
        int result =n-i;
        System.out.println(result);

        // 問2
        int n =50;
        int m =3;
        int p =10;
        int result =50-3*10;
        System.out.println(result);

        // 問3
        String[]names={"book","pen","car","computer"};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for(int i=0; i<names.length; i++){
        int length = names[i].length();
        if (length>max){
            max = length;
        }
        if (length<min){
            min = length;
        }
    }
    int result = max-min;
    System.out.println(result);
    }
}