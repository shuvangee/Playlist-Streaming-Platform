
import java.util.*;
import java.io.*;

public class Playlist implements Playable{
	private ArrayList<Recording> recordings;


    public Playlist() {
        this.recordings = new ArrayList<>();
    }

    public ArrayList<Recording> getRecordings() {
        return recordings;
    }

    public void addRecording(Recording recording) {
        if (!recordings.contains(recording)) {
            recordings.add(recording);
        }
    }
    
    public boolean containsRecording(String artist, String name) {
        for (Recording recording : recordings) {
            if (recording.getArtist().equals(artist) && recording.getName().equals(name)) {
                return true; // Found a matching recording
            }
        }
        return false; // No matching recording found
    }

    public void removeRecording(int index) {
        if (index >= 0 && index < recordings.size()) {
            recordings.remove(index);
        }
    }

    public void removeRecording(String name) {
    	for (int i = 0; i < recordings.size(); i++) {
    		Recording recording = recordings.get(i);
            if (recording.getName().equals(name)) {	// checks if current recording of playlist is the one to be removed
                recordings.remove(i);
            }
    	}
    }

    public void play() {
        for (Recording recording : recordings) {
            recording.play();
        }
    }

     
    public void shuffle() {
    	if (recordings.isEmpty()!= true) {
    		Random robj = new Random();
    		for (int i = recordings.size()-1;i>0;i--) {
    			int index = robj.nextInt(i+1);
    			
    			// Swaps element at current index with random index
    			Recording temp = recordings.get(i);
    			recordings.set(i, recordings.get(index));
    			recordings.set(index, temp);
    		}
    	}
    }


    public void saveToFile(String username) {
        String fileName = username + "_PLAYLIST_" + System.currentTimeMillis() + ".csv";
        try (FileWriter writer = new FileWriter(fileName)) {
            for (Recording recording : recordings) {	// traverses playlist
            	// writes each traversed element to file
                writer.write(recording.getId() + "," + recording.getArtist() + "," + recording.getName() + "\n");
            }
            System.out.println("Playlist saved to file: " + fileName);
        } catch (IOException e) {
            System.out.println("Error saving playlist to file: " + e.getMessage());
        }
    }

    public void displayStats() {
        for (Recording recording : recordings) {
        	if (recording != null) {
            System.out.println(recording + " - Plays: " + recording.getTimesPlayed());
        } else {
        	System.out.println("No recordings added yet!");
        }
    }
  }
}