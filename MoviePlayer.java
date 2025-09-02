import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;







 public class MoviePlayer {
    static SongOperation sob = new SongOperation(); // Declare at class level
    static Scanner sc = new Scanner(System.in); // Declare at class level

    public static void main(String[] args) {
        boolean loop = true;

           while(loop)
             {
                System.out.println("1:To add song\n 2:To remove song\n 3:To display song\n 4: To update song\n 5:To play\n 6: To play song1\n 7: To play song2\n 8: To play song3\n 9: To play song4\n 10: To play song 5\n 11:exit\n");
        
              int ch = sc.nextInt();
              switch(ch){
                     case 1: 
                            sob.addSong();
                            break;
                     case 2: 
                            sob.removeSong();
                            break;

                     case 3: 
                            sob.showAll();
                            break;
                     case 4: 
                            sob.updateSong();
                            break;
                      case 5: 
                            sob.playSong();
                            break;
                      case 6:
                            String audioFilePath = "C:\\Users\\ASUS\\OneDrive\\Desktop\\Songs\\teri-ye-adaa-romantic-song-206526.wav"; // Replace with actual file name
                            sob.playAudio(audioFilePath);
                            break;
                      case 7:
                            String audioFilePath1 = "C:\\Users\\ASUS\\OneDrive\\Desktop\\Songs\\cinematic-trailer-119757.wav"; // Replace with actual file name
                            sob.playAudio(audioFilePath1);
                            break;
                      case 8:
                            String audioFilePath2 = "C:\\Users\\ASUS\\OneDrive\\Desktop\\Songs\\hybrid-cinematic-sport-dubstep-124526.wav"; // Replace with actual file name
                            sob.playAudio(audioFilePath2);
                            break;
                      case 9:
                            String audioFilePath3 = "C:\\Users\\ASUS\\OneDrive\\Desktop\\Songs\\interstellar-adventure-space-theme-soundtrack-4494.wav"; // Replace with actual file name
                            sob.playAudio(audioFilePath3);
                            break;
                      case 10:
                            String audioFilePath4 = "C:\\Users\\ASUS\\OneDrive\\Desktop\\Songs\\rato-ke-lerato-by-kb-wa-bana-141526.wav"; // Replace with actual file name
                            sob.playAudio(audioFilePath4);
                            break;

                      case 11: 
                            loop = false;
                            System.out.println("Thank you");
                            break;
                      default:
                            System.out.println("Invalid option");
                         }
                     }
                    //String audioFilePath = "C:\\Users\\INTEL\\Desktop\\Songs\\your-audio-file.wav"; // Replace with actual file name
                    //playAudio(audioFilePath);
                   }
                  }
                
               

