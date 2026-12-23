public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        // normal cases
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("Artist active", a.isActiveIn(2020));
        Song s1 = new Song("First", a, 185);
        Song s2 = new Song("Second", a, 60);
        check("Same artist", s1.getArtist() == s2.getArtist());
        check("Duration", s1.duration().equals("3:05"));
        s1.play();
        s1.play();
        check("Like", s1.like());
        check("Like rate", s1.likeRate() == 0.5);

        Playlist p = new Playlist("Test", 3);
        check("Add", p.add(s1) && p.add(s2));
        check("Total seconds", p.totalSeconds() == 245);
        check("Move up", p.moveUp(1) && p.get(0) == s2);
        p.playAll();
        check("Play all", s1.getPlays() == 3 && s2.getPlays() == 1);
        check("Most played", p.mostPlayed() == s1);
        check("Remove", p.remove(0) == s2 && p.getCount() == 1 && p.get(0) == s1);

        // boundary cases
        check("Minimum year", new Artist("A", "pop", 1900).isActiveIn(1900));
        check("Maximum year", new Artist("A", "pop", 2026).getDebutYear() == 2026);
        check("Maximum duration", new Song("Max", a, 3600).duration().equals("60:00"));
        check("Minimum duration", new Song("Min", a, 1).duration().equals("0:01"));
        Song fresh = new Song("Fresh", a, 10);
        check("No plays", fresh.likeRate() == 0.0 && !fresh.like());
        fresh.play();
        check("Like limit", fresh.like() && !fresh.like() && fresh.getLikes() == 1);
        Playlist small = new Playlist("Small", 1);
        small.add(s1);
        check("Full playlist", !small.add(s2));
        check("Empty most played", new Playlist("Empty", 1).mostPlayed() == null);

        // invalid cases
        Artist invalid = new Artist("", null, 1899);
        check("Invalid artist", invalid.getName().equals("Unknown artist")
                && invalid.getGenre().equals("other") && invalid.getDebutYear() == 0);
        check("Unknown year", !invalid.isActiveIn(2026));
        Song bad = new Song(null, null, 3601);
        check("Invalid song", bad.getTitle().equals("Untitled") && bad.getSeconds() == 0
                && bad.getArtist().getName().equals("Unknown artist") && bad.duration().equals("-:--"));
        check("Invalid capacity low", new Playlist("", -1).getCapacity() == 1);
        check("Invalid capacity high", new Playlist(null, 101).getCapacity() == 100);
        check("Invalid playlist name", new Playlist("", 2).getName().equals("New playlist"));
        check("Null song", !p.add(null));
        check("Duplicate song", !p.add(s1));
        check("Invalid index", p.get(-1) == null && p.remove(1) == null && !p.moveUp(0));

        // object relationships
        Song[] copy = p.getSongs();
        check("Copy contents", copy.length == p.getCount() && copy[0] == s1);
        copy[0] = null;
        check("Array copy", p.get(0) == s1);

        Playlist other = new Playlist("Other", 2);
        other.add(s1);
        other.playAll();
        check("Shared song", p.get(0) == other.get(0) && p.get(0).getPlays() == 4);

        Song tied = new Song("Tie", a, 20);
        Playlist ties = new Playlist("Ties", 2);
        ties.add(tied);
        ties.add(new Song("Tie", a, 20));
        check("First on tie", ties.mostPlayed() == tied);

        System.out.println("\nPassed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
