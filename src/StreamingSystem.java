import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class StreamingSystem {
    private static ArrayList<User> users = new ArrayList<>();
    static Scanner scanner = new Scanner (System.in);

    protected static void addUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        User user = new User(username);
        users.add(user);
        System.out.println("\nUser added: " + username);
    }

    protected static void removeUser() {
        System.out.println("1. Remove user based on ID");
        System.out.println("2. Remove user based on username");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1:
                removeUserById();
                break;
            case 2:
                removeUserByUsername();
                break;
            default:
                System.out.println("\nInvalid choice. Please enter 1 or 2.");
        }
    }

    protected static void removeUserById() {
        
        try {
        	System.out.print("Enter user ID to remove: ");
            int userId = scanner.nextInt();
            users.removeIf(user -> user.getId() == userId);
            System.out.println("\nUser removed with ID: " + userId);
        }catch(InputMismatchException e)
        {
        	System.out.println("\nImproper input. Enter an integer.\nReturning to Streaming System Menu...");
            scanner.nextLine(); 

        }
    }

    protected static void removeUserByUsername() {
    	try {
    		System.out.print("Enter username to remove: ");
            String username = scanner.nextLine();
            if(isNumeric(username) == true)
            {
            	throw new InputMismatchException();
            }
        	users.removeIf(user -> user.getUsername().equals(username));
        	System.out.println("\nUser removed with username: " + username);
        }catch(InputMismatchException e)
        {
        	System.out.println("\nImproper input. Enter a String.\nReturning to Streaming System Menu...");
            scanner.nextLine(); 

        }
    }

    protected static void listAllUsers() {
        System.out.println("\n--- User Details ---");
        for (User user : users) {
            System.out.println("ID: " + user.getId() + ", Username: " + user.getUsername());
        }
    }

    protected static void addRecordingToPlaylist() {
        User user = selectUser();
        if (user != null) {
        	try {
            System.out.print("Enter recording type (1 for Audio, 2 for Video): ");
            int recordingType = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            System.out.print("Enter artist: ");
            String artist = scanner.nextLine();
            System.out.print("Enter recording name: ");
            String name = scanner.nextLine();
            System.out.print("Enter duration in seconds: ");
            int duration = scanner.nextInt();
            scanner.nextLine(); 

            if (user.getPlaylist().containsRecording(artist, name)) {
                System.out.println("\nThis recording already exists. Please add a new recording.");
                return;
            }
            Recording recording;
            if (recordingType == 1) {
                recording = new AudioRecording(artist, name, duration);
            } else if (recordingType == 2) {
                recording = new VideoRecording(artist, name, duration);
            } else {
                System.out.println("\nInvalid recording type. Please enter 1 or 2.");
                return;
            }
            user.getPlaylist().addRecording(recording);

            System.out.println("\nRecording added to playlist: " + recording);

        	}catch(InputMismatchException e)
        	{
        		System.out.println("\nImproper input. Enter an integer.\nReturning to Streaming System Menu...");

        		scanner.nextLine();
        	}
        }
    }

    protected static void removeRecordingFromPlaylist() {
        User user = selectUser();
        if (user != null) {
            Playlist playlist = user.getPlaylist();
            if (!playlist.getRecordings().isEmpty()) {
                System.out.print("1. Remove recording based on index\n2. Remove recording based on name\nEnter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        removeRecordingByIndex(playlist);
                        break;
                    case 2:
                        removeRecordingByName(playlist);
                        break;
                    default:
                        System.out.println("\nInvalid choice. Please enter 1 or 2.");
                }
            } else {
                System.out.println("\nPlaylist is empty. No recordings to remove.");
            }
        }
    }

    protected static void removeRecordingByIndex(Playlist playlist) {
    	try 
    	{
    		System.out.print("Enter recording index to remove: ");
            int index = scanner.nextInt();
            playlist.removeRecording(index - 1);
            System.out.println("\nRecording removed from playlist at index: " + index);
    		
    	}catch(InputMismatchException e)
    	{
    		System.out.println("\nImproper input. Enter an integer.\nReturning to Streaming System Menu...");
    		scanner.nextLine();
    	}
        
    }

    protected static void removeRecordingByName(Playlist playlist) {
        try 
    	{
        	System.out.print("Enter recording name to remove: ");
            String name = scanner.nextLine();
            if(isNumeric(name) == true)
            {
            	throw new InputMismatchException();
            }
            playlist.removeRecording(name);
            System.out.println("\nRecording(s) removed from playlist with name: " + name);
    		
    	}catch(InputMismatchException e)
    	{
    		System.out.println("\nImproper input. Enter a String.\nReturning to Streaming System Menu...");
    		scanner.nextLine();
    	}
    }

    protected static void playPlaylist() {
        User user = selectUser();
        if (user != null) {
            user.getPlaylist().play();
        }
    }
    

    protected static void shufflePlaylist() {
        User user = selectUser();
        if (user != null) {
            user.getPlaylist().shuffle();
            System.out.println("\nPlaylist shuffled.");
        }
    }

    protected static void savePlaylistToFile() {
        User user = selectUser();
        if (user != null) {
            user.getPlaylist().saveToFile(user.getUsername());
        }
    }

    protected static void displayPlaylistStats() {
        User user = selectUser();
        if (user != null) {
            user.getPlaylist().displayStats();
        }
    }

    protected static User selectUser() {
       
        try {
        	 System.out.print("Enter user ID: ");
             int userId = scanner.nextInt();
             scanner.nextLine(); // Consume newline
             for (User user : users) {
            	 if (user.getId() == userId) {
            		 return user;
            }
        }

             System.out.println("\nUser not found with ID: " + userId);
             return null;
        
        }catch(InputMismatchException e)
        {
        	System.out.println("\nIncorrect input. Please enter an integer value. \nReturning to Streaming System Menu...");
            scanner.nextLine(); 
    		return null;

        
        }
    }
    
    public static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }
    
   
}