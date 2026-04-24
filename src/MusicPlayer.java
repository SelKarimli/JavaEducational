import javax.sound.sampled.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class MusicPlayer {
    public void main(String[] args) {
        String filepath = "Song.wav";
        File file = new File(filepath);
        try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(file)) {
            Scanner scanner = new Scanner(System.in);
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            String response="";
            while(!response.equals("Q")){
                System.out.print("P=Play\nS=Stop\nR=Reset\nQ=Quit\nEnter you choice:");
                response = scanner.next().toUpperCase();
                switch (response){
                    case "P" -> clip.start();
                    case "S" -> clip.stop();
                    case "R" -> clip.setMicrosecondPosition(0);
                    case "Q" -> clip.close();
                    default -> System.out.println("AGAIN!");
                }
            }
            scanner.close();
        }catch(FileNotFoundException e){
            System.out.println("could not locate the file");
        }catch (UnsupportedAudioFileException e){
            System.out.println("audio file is not supported");
        }catch(LineUnavailableException e){
            System.out.println("unable to access audio resource");
        }catch(IOException e){
            System.out.println("Something went wrong");
        }finally {
            System.out.println("Bye");
        }
    }
}
