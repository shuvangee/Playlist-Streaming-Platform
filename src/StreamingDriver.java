import java.util.Scanner;
public class StreamingDriver {
    static Scanner scanner = new Scanner (System.in);

	public static void main(String args[]) {
		while (true) {
            System.out.println("\n--- Music Streaming System Menu! ---");
            System.out.println("1. Add User");
            System.out.println("2. Remove User");
            System.out.println("3. List All Users");
            System.out.println("4. Add Recording to Playlist");
            System.out.println("5. Remove Recording from Playlist");
            System.out.println("6. Play Playlist");
            System.out.println("7. Shuffle Playlist");
            System.out.println("8. Save Playlist to File");
            System.out.println("9. Display Playlist Stats");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    StreamingSystem.addUser();
                    break;
                case 2:
                	StreamingSystem.removeUser();
                    break;
                case 3:
                	StreamingSystem.listAllUsers();
                    break;
                case 4:
                	StreamingSystem.addRecordingToPlaylist();
                    break;
                case 5:
                	StreamingSystem.removeRecordingFromPlaylist();
                    break;
                case 6:
                	StreamingSystem.playPlaylist();
                    break;
                case 7:
                	StreamingSystem.shufflePlaylist();
                    break;
                case 8:
                	StreamingSystem.savePlaylistToFile();
                    break;
                case 9:
                	StreamingSystem.displayPlaylistStats();
                    break;
                case 0:
                    System.out.println("Exiting Streaming System. Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
	}
}