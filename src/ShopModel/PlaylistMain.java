package ShopModel;

public class PlaylistMain {
	public static void main(String[] args) {
        Playlist p = new Playlist(5);

        p.addSong("Мөнх тэнгэр");
        p.addSong("Ээжийн бүүвэй", 215);

        System.out.println("Нийт: " + p.getCount() + " дуу, " + p.totalDuration());
    }

}
