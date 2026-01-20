public abstract class Recording implements Playable{
	
	private static int idCounter = 1;
    protected int id;
    protected String artist;
    protected String name;
    protected int durationInSeconds;
    protected int timesPlayed;

    public Recording(String artist, String name, int durationInSeconds) {
    	if (artist == null || name == null) {
    		this.artist = "UNKNOWN";
            this.name = "UNKNOWN";
            this.durationInSeconds = durationInSeconds;
        } else {
        	this.artist = artist;
            this.name = name;
            this.durationInSeconds = durationInSeconds;
        }
    	this.id = idCounter++;
        this.timesPlayed = 0;
    }

	public int getId() {
        return id;
    }

    public String getArtist() {
        return artist;
    }

    public String getName() {
        return name;
    }

    public int getDurationInSeconds() {
        return durationInSeconds;
    }

    public int getTimesPlayed() {
        return timesPlayed;
    }

    public void play() {
        try {
            if (durationInSeconds == 0) {
                throw new UnplayableException("Recording is unplayable (0 duration).");
            }
            System.out.println("Playing: " + artist + " - " + name);
            timesPlayed++;		
        } catch (UnplayableException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String toString() {
        return artist + " - " + name + " (" + durationInSeconds + "s)";
    }
}