import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;




class SongOperation{
             static ArrayList<Song> al = new ArrayList<Song>();

             static Scanner sc = new Scanner(System.in);

public static void playAudio(String filePath) {
        try {
            // Create an AudioInputStream
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(filePath));

            // Get a Clip object
            Clip clip = AudioSystem.getClip();

            // Open the Clip with the AudioInputStream
            clip.open(audioInputStream);

            // Start playing the audio
            clip.start();

            // Wait for the audio to finish playing
            while (clip.isRunning()) {
                Thread.sleep(100); // Sleep for a short duration to avoid busy waiting
            }
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void playSong() {
        showAll(); // Show all songs first
        System.out.println("Press 1: for specific song\nPress 2: for all songs\nPress 3: for random song\n");

        int ch = sc.nextInt();
        sc.nextLine(); // Consume newline

        switch (ch) {
            case 1:
                System.out.println("Enter song id to play:");
                int id = sc.nextInt(); // Get the song ID
                for (Song song : al) {
                    if (song.getId() == id) {
                        System.out.println(song.getSongName() + " is playing");
                        // Call the playAudio method with the path to the audio file
                        playAudio("C:\\Users\\INTEL\\Desktop\\Songs\\" + song.getSongName() + ".wav"); // Adjust the file path as needed
                        return; // Exit after playing
                    }
                }
                System.out.println("Song not found");
                break;

            case 2:
                for (Song song : al) {
                    System.out.println(song.getSongName() + " is playing");
                    // Call the playAudio method with the path to the audio file
                    playAudio("C:\\Users\\INTEL\\Desktop\\Songs\\" + song.getSongName() + ".wav"); // Adjust the file path as needed
                }
                break;

            case 3:
                if (al.isEmpty()) {
                    System.out.println("No songs available to play.");
                } else {
                    Random rand = new Random();
                    int randomIndex = rand.nextInt(al.size()); // Get a random index
                    Song randomSong = al.get(randomIndex);
                    System.out.println(randomSong.getSongName() + " is playing");
                    // Call the playAudio method with the path to the audio file
                    playAudio("C:\\Users\\INTEL\\Desktop\\Songs\\" + randomSong.getSongName() + ".wav"); // Adjust the file path as needed
                }
                break;

            default:
                System.out.println("Invalid option");
                break;
        }
    }
        
   public void addSong(){
           System.out.println("How many songs you want to add?");
           int n = sc.nextInt();
           sc.nextLine();
        
          for(int i=0; i<n; i++)
           {   Song s = new Song();
               System.out.println("Enter id");
               s.setId(sc.nextInt());
               
               System.out.println("Enter song name");
               s.setSongName(sc.nextLine());

               System.out.println("Enter singer name");
               s.setSingerName(sc.nextLine());

               System.out.println("Enter movie name");
               s.setMovieName(sc.nextLine());

               System.out.println("Enter composer");
               s.setComposer(sc.nextLine());

               System.out.println("Enter Lyricist");
               s.setLyricist(sc.nextLine());

               System.out.println("Enter Size");
               s.setSize(sc.nextInt());

               al.add(s);

               System.out.println("Song added successfully");

           }
            }

       public void showAll()
         {
            if(al.isEmpty())
               System.out.println("No songs available");
            else{
               for(int i = 0; i < al.size(); i++){
                 System.out.println(al.get(i).getSongName());}
                  }
            }

       public void removeSong()
          {
             System.out.println("Enter the id of the song you want to remove");
             int ch=sc.nextInt();
             for(int i=0; i<al.size(); i++)
                 {
                   if(al.get(i).getId()==ch)
                    al.remove(i);
                  }
               }

       public void updateSong()
           {
             System.out.println("Enter the id of the song to be updated");
             int ch= sc.nextInt();
  
            for(int i=0; i<al.size(); i++)
                 {
                   if(al.get(i).getId()==ch)
                   {
                     al.get(i).setSongName(sc.nextLine());
                     al.get(i).setSingerName(sc.nextLine());
                     al.get(i).setMovieName(sc.nextLine());
                     al.get(i).setComposer(sc.nextLine());
                     al.get(i).setLyricist(sc.nextLine());
                     al.get(i).setSize(sc.nextInt());

                   }
                 }

               }
            }