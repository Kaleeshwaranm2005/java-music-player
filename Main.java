import java.io.*;
import java.util.*;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
public class Main{
    public static void main(String args[]) throws UnsupportedAudioFileException{
        String filepath = "People-of-Kotha-wav.wav";
        File file = new File(filepath);

        try(Scanner s = new Scanner(System.in);
         AudioInputStream audio = AudioSystem.getAudioInputStream(file)) {

           Clip clip = AudioSystem.getClip();
           clip.open(audio);

           String response = "";
           while(!response.equals("Q")){
            System.out.println("P = Play");
            System.out.println("S = Stop");
            System.out.println("R = reset");
            System.out.println("Q = Quit");
            System.out.println("Enter Your Choice : ");
            response = s.next().toUpperCase();
            switch(response){
                case "P" -> clip.start();
                case "S" -> clip.stop();
                case "R" -> clip.setMicrosecondPosition(0);
                case "Q" -> clip.close();
                default -> System.out.println("Invalid Choice");
            }
           }
         }
        catch(FileNotFoundException e){
            System.out.println("Could not Locate File");
        }
        catch(LineUnavailableException e){
            System.out.println("Unable to Access audio resource");
        }
        catch(UnsupportedAudioFileException e){
            System.out.println("Audio is not supported");
        }
        catch (IOException e) {
            System.out.println("Something went wrong");
        }
        finally{
            System.out.println("Bye!!!");
        }
        
    }
}