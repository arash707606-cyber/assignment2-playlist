public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("FACE", "rap", 2015);
        Artist a2 = new Artist("Michael Jackson", "pop", 1971);

        Song s1 = new Song("Arash", a1, 185);
        Song s2 = new Song("Антидепрессант", a1, 120);
        Song s3 = new Song("Billie Jean", a2, 294);
        Song s4 = new Song("Beat It", a2, 258);

        System.out.println("Artists:");
        System.out.println(a1);
        System.out.println(a2);

        Artist invalidArtist = new Artist("", null, 1800);
        Song invalidSong = new Song("", null, -10);
        System.out.println("\nInvalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist p1 = new Playlist("Favorites", 5);
        Playlist p2 = new Playlist("Chill", 4);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p2.playAll();
        p1.playAll();

        s1.like();
        s1.like();
        s2.like();

        System.out.println("\nPlaylists:");
        p1.printReport();
        p2.printReport();

        System.out.println("\nShared song:");
        System.out.println("Favorites plays: " + p1.get(0).getPlays());
        System.out.println("Chill plays: " + p2.get(0).getPlays());
        System.out.println("Same object: " + (p1.get(0) == p2.get(0)));

        p1.moveUp(1);
        System.out.println("\nAfter move up:");
        p1.printReport();

        System.out.println("\nRemoved: " + p1.remove(2));
        System.out.println("Most played: " + p1.mostPlayed());
        System.out.println("\nAfter remove:");
        p1.printReport();

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("\nCopy first song: " + copy[0]);
        System.out.println("Playlist first song: " + p1.get(0));
    }
}
