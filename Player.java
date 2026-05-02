package Player;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Player {

    public static void main(String[] args) {
        String filePath = "play.wav";
        File file = new File(filePath);
        try (Scanner scanner = new Scanner(System.in);
                AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(file)) {
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            String response = "";
            while (!response.equals("Q")) {
                System.out.println("P = play");
                System.out.println("S = stop");
                System.out.println("Q = Quit");
                System.out.println("R = Rest");
                System.out.print("Enter your choice : ");

                response = scanner.next().toUpperCase();
                switch (response) {
                    case "P":
                        clip.start();
                        break;
                    case "S":
                        clip.stop();
                    case "R":
                        clip.setMicrosecondPosition(0);
                        break;
                    case "Q":
                        clip.close();
                        break;
                    default:
                        System.out.println("Invalid choice :");
                        break;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not located ");

        } catch (UnsupportedAudioFileException e) {
            System.out.println("audio file not supported ");
        } catch (LineUnavailableException e) {
            System.out.println("Unable to access audio resource");
        } catch (IOException e) {
            System.out.println("Something is woring ");
        } finally {
            System.out.println("finshed :) ");

        }
    }
}