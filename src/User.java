public class User {
	    private static int idCounter = 1;
	    private int id;
	    private String username;
	    private Playlist playlist;

	    public User(String username) { //parameterized constructor to initialize variables
	        this.id = idCounter++;
	        this.username = username;
	        this.playlist = new Playlist(); //creates a playlist object
	    }

	    public int getId() {
	        return id;
	    }

	    public String getUsername() {
	        return username;
	    }

	    public Playlist getPlaylist() {
	        return playlist;
	    }
}