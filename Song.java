import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;



public class Song {
    private int id;
    private String songName;
    private String singerName;
    private String movieName;
    private String composer;
    private String lyricist;
    private int size;

    // Setter for ID
    public void setId(int id) {
        this.id = id;
    }

    // Getter for ID
    public int getId() {
        return id;
    }

    // Setter for Song Name
    public void setSongName(String songName) {
        this.songName = songName;
    }

    // Getter for Song Name
    public String getSongName() {
        return songName;
    }

    // Setter for Singer Name
    public void setSingerName(String singerName) {
        this.singerName = singerName;
    }

    // Getter for Singer Name
    public String getSingerName() {
        return singerName;
    }

    // Setter for Movie Name
    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    // Getter for Movie Name
    public String getMovieName() {
        return movieName;
    }

    // Setter for Composer
    public void setComposer(String composer) {
        this.composer = composer;
    }

    // Getter for Composer
    public String getComposer() {
        return composer;
    }

    // Setter for Lyricist
    public void setLyricist(String lyricist) {
        this.lyricist = lyricist;
    }

    // Getter for Lyricist
    public String getLyricist() {
        return lyricist;
    }

    // Setter for Size
    public void setSize(int size) {
        this.size = size;
    }

    // Getter for Size
    public int getSize() {
        return size;
    }
}