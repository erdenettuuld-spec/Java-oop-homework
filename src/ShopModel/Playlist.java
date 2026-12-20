package ShopModel;

public class Playlist {
	
	    private String[] titles;     //duunii ner
	    private int[] durations;    //duunii urgeljleh hugatsaa
	    private int count;          //duunii too

	    public Playlist(int capacity) {
	        titles = new String[capacity];
	        durations = new int[capacity];
	        count = 0;
	    }

	    public void addSong(String title) {
	        addSong(title, 180);
	    }

	    public void addSong(String title, int sec) {
	        if (count >= titles.length) {
	            System.out.println("Playlist дүүрсэн байна");
	            return;
	        }
	        if (sec <= 0) {
	            System.out.println("Буруу урт");
	            return;
	        }
	        titles[count] = title;
	        durations[count] = sec;
	        count++;
	        System.out.println("+ " + title + " (" + sec + " с)");
	    }

	    public boolean removeSong(String title) {
	        for (int i = 0; i < count; i++) {
	            if (titles[i].equals(title)) {
	                for (int j = i; j < count - 1; j++) {
	                    titles[j] = titles[j + 1];
	                    durations[j] = durations[j + 1];
	                }
	                titles[count - 1] = null;
	                durations[count - 1] = 0;
	                count--;
	                return true;
	            }
	        }
	        return false;
	    }

	    public int getCount() {
	        return count;
	    }

	    public String totalDuration() {
	        int totalSec = 0;
	        for (int i = 0; i < count; i++) {
	            totalSec += durations[i];
	        }
	        int minutes = totalSec / 60;
	        int seconds = totalSec % 60;
	        return String.format("%02d:%02d", minutes, seconds);
	    }
}

