import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
public class Hangman {
    public void main(String[] args){
        String  filePath="words.txt";
        ArrayList<String> words = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while((line = reader.readLine())!=null){words.add(line.trim());}
        }
        catch (FileNotFoundException e){
            System.out.println(" could not find the file");}
        catch(IOException e){
            System.out.println("ne ise problem oldu");
        }
        Random random = new Random();
        String word = words.get(random.nextInt(words.size()));
        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses=0;
        for(int i =0;i<word.length();i++)wordState.add('_');
        System.out.println("************************\nWelcome to java hangman!\n************************");
        //System.out.println(getHangmanArt(0));

        while(wrongGuesses<6){
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println("Word: ");
            for(char c : wordState)System.out.print(c+" ");
            System.out.println("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);
            if(word.indexOf(guess)>=0){
                for (int i=0;i<word.length();i++){
                    if(word.charAt(i)==guess){
                        wordState.set(i,guess);
                    }
                }
                if(!wordState.contains('_')){
                    System.out.println("YOU WIN");
                    break;
                }
            }else{wrongGuesses++;}
            if(wrongGuesses>=6){
                System.out.println(getHangmanArt(wrongGuesses)+"\nYOU LOST"+"\nThe word was "+word);
            }
        }
        scanner.close();
    }
    String getHangmanArt(int wrongGuesses){
        return switch (wrongGuesses){
            case 0 ->"""
                                   
                                   
                                   
                                   """;

            case 1 ->"""
                                    o
                                   
                                   
                                   """;
            case 2 ->"""
                                    o
                                    |
                                   
                                   """;

            case 3 ->"""
                                    o
                                   /|
                                   
                                   """;
            case 4 ->"""
                                    o
                                   /|\\
                                   
                                   """;
            case 5 ->"""
                                    o
                                   /|\\
                                   /
                                   """;
            case 6 ->"""
                                    o
                                   /|\\
                                   / \\
                                   """;
            default -> "";
        };
    }
}
