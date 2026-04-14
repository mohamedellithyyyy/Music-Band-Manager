package utility;

import models.MusicBand;
import java.util.List;

/**
 * The type Console utils.
 */
public class ConsoleUtils {

    /**
     * Print.
     *
     * @param message the message
     */
    public static void print(String message) {
        System.out.println(message);
    }

    /**
     * Print error.
     *
     * @param message the message
     */
    public static void printError(String message) {
        System.out.println("Error: " + message);
    }

    /**
     * Print success.
     *
     * @param message the message
     */
    public static void printSuccess(String message) {
        System.out.println("Success: " + message);
    }

    /**
     * Print band.
     *
     * @param band the band
     */
    public static void printBand(MusicBand band) {
        System.out.println(band.toString());
    }

    /**
     * Print bands table.
     *
     * @param bands the bands
     */
    public static void printBandsTable(List<MusicBand> bands) {
        if (bands.isEmpty()) {
            System.out.println("Collection is empty");
            return;
        }

        String line =
                "+----+------------+----------------------+----------+-------+----------+------------+------------+------------+------------+------------+------------+";

        System.out.println(line);

        System.out.printf(
                "| %-2s | %-10s | %-20s | %-8s | %-5s | %-8s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s |%n",
                "ID", "Name", "Genre", "Albums", "Parts", "FrontMan", "Date",
                "CoordX", "CoordY", "Birth", "PassID", "Loc(XY)"
        );

        System.out.println(line);

        for (MusicBand b : bands) {

            String front = b.getFrontMan() != null ? b.getFrontMan().getName() : "null";
            String loc = (b.getFrontMan().getLocation() == null)
                    ? "null"
                    : b.getFrontMan().getLocation().getX()
                    + "," + b.getFrontMan().getLocation().getY();

            System.out.printf(
                    "| %-2d | %-10s | %-20s | %-8d | %-5d | %-8s | %-10s | %-10.1f | %-10d | %-10s | %-10s | %-10s |%n",
                    b.getId(),
                    truncate(b.getName(), 10),
                    truncate(String.valueOf(b.getGenre()), 20),
                    b.getAlbumsCount(),
                    b.getNumberOfParticipants(),
                    truncate(front, 8),
                    b.getCreationDate().toLocalDate(),

                    b.getCoordinates().getX(),
                    b.getCoordinates().getY(),

                    b.getFrontMan().getBirthday(),
                    truncate(b.getFrontMan().getPassportID(), 10),
                    truncate(loc, 10)
            );
        }

        System.out.println(line);
        System.out.println("Total: " + bands.size() + " band(s)");
    }

    /**
     * Print band full.
     *
     * @param b the b
     */
    public static void printBandFull(MusicBand b) {
        System.out.println("┌─────────────────────────────────────────");
        System.out.println("│ ID            : " + b.getId());
        System.out.println("│ Name          : " + b.getName());
        System.out.println("│ Genre         : " + (b.getGenre() == null ? "null" : b.getGenre()));
        System.out.println("│ Participants  : " + b.getNumberOfParticipants());
        System.out.println("│ Albums        : " + b.getAlbumsCount());
        System.out.println("│ Creation Date : " + b.getCreationDate());
        System.out.println("│ Coordinates   : x=" + b.getCoordinates().getX() + ", y=" + b.getCoordinates().getY());
        System.out.println("│ FrontMan      : " + b.getFrontMan().getName());
        System.out.println("│   Birthday    : " + b.getFrontMan().getBirthday());
        System.out.println("│   PassportID  : " + b.getFrontMan().getPassportID());
        System.out.println("│   HairColor   : " + (b.getFrontMan().getHairColor() == null ? "null" : b.getFrontMan().getHairColor()));
        if (b.getFrontMan().getLocation() != null) {
            System.out.println("│   Location    : x=" + b.getFrontMan().getLocation().getX()
                    + ", y=" + b.getFrontMan().getLocation().getY()
                    + ", z=" + b.getFrontMan().getLocation().getZ());
        } else {
            System.out.println("│   Location    : null");
        }
        System.out.println("└─────────────────────────────────────────");
    }

    private static String truncate(String s, int max) {
        if (s == null) return "null";
        return s.length() <= max ? s : s.substring(0, max - 3) + "...";
    }
}