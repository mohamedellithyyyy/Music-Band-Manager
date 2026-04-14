package managers;

import models.*;
import utility.ValidationUtils;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

/**
 * The type Input manager.
 */
public class InputManager {
    private Scanner scanner;

    /**
     * Instantiates a new Input manager.
     *
     * @param scanner the scanner
     */
    public InputManager(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Safe nextLine with Ctrl+D handling.
     */
    private String nextLine() {
        if (!scanner.hasNextLine()) {
            System.out.println("\nGoodbye!");
            System.exit(0);
        }
        return scanner.nextLine();
    }

    /**
     * Read music band music band.
     *
     * @return the music band
     */
    public MusicBand readMusicBand() {
        String name = readName();
        Coordinates coordinates = readCoordinates();
        long numberOfParticipants = readNumberOfParticipants();
        long albumsCount = readAlbumsCount();
        MusicGenre genre = readGenre();
        Person frontMan = readFrontMan();
        return new MusicBand(null, name, coordinates, null, numberOfParticipants, albumsCount, genre, frontMan);
    }

    private String readName() {
        while (true) {
            try {
                System.out.print("Enter band name: ");
                String name = nextLine().trim();
                ValidationUtils.validateNotEmpty(name, "name");
                return name;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private Coordinates readCoordinates() {
        double x = readDouble("Enter coordinates x: ");
        Long y = readLongMax("Enter coordinates y (max 433): ", 433L);
        return new Coordinates(x, y);
    }

    private long readNumberOfParticipants() {
        while (true) {
            try {
                System.out.print("Enter number of participants (> 0): ");
                long value = Long.parseLong(nextLine().trim());
                ValidationUtils.validatePositive(value, "numberOfParticipants");
                return value;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private long readAlbumsCount() {
        while (true) {
            try {
                System.out.print("Enter albums count (> 0): ");
                long value = Long.parseLong(nextLine().trim());
                ValidationUtils.validatePositive(value, "albumsCount");
                return value;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private MusicGenre readGenre() {
        while (true) {
            try {
                System.out.println("Available genres: " + java.util.Arrays.toString(MusicGenre.values()));
                System.out.print("Enter genre (or empty for null): ");
                String input = nextLine().trim();
                if (input.isEmpty()) return null;
                return MusicGenre.valueOf(input.toUpperCase());
            } catch (Exception e) {
                System.out.println("Error: invalid genre");
            }
        }
    }

    private Person readFrontMan() {
        System.out.println("--- Enter front man details ---");
        String name = readFrontManName();
        LocalDate birthday = readBirthday();
        String passportID = readPassportID();
        Color hairColor = readHairColor();
        Location location = readLocation();
        return new Person(name, birthday, passportID, hairColor, location);
    }

    private String readFrontManName() {
        while (true) {
            try {
                System.out.print("Enter front man name: ");
                String name = nextLine().trim();
                ValidationUtils.validateNotEmpty(name, "frontMan name");
                return name;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private LocalDate readBirthday() {
        while (true) {
            try {
                System.out.print("Enter birthday (YYYY-MM-DD): ");
                String input = nextLine().trim();
                LocalDate date = LocalDate.parse(input);
                if (date.isAfter(LocalDate.now())) {
                    System.out.println("Error: birthday cannot be in the future");
                    continue;
                }
                int age = Period.between(date, LocalDate.now()).getYears();
                if(age < 18){
                    System.out.println("Error: you must be at least 18 years old");
                    continue;
                }
                return date;
            } catch (Exception e) {
                System.out.println("Error: invalid date format, use YYYY-MM-DD");
            }
        }
    }

    private String readPassportID() {
        while (true) {
            try {
                System.out.print("Enter passport ID: ");
                String id = nextLine().trim();
                ValidationUtils.validateNotEmpty(id, "passportID");
                return id;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private Color readHairColor() {
        while (true) {
            try {
                System.out.println("Available hair colors: " + java.util.Arrays.toString(Color.values()));
                System.out.print("Enter hair color (or empty for null): ");
                String input = nextLine().trim();
                if (input.isEmpty()) return null;
                return Color.valueOf(input.toUpperCase());
            } catch (Exception e) {
                System.out.println("Error: invalid color");
            }
        }
    }

    private Location readLocation() {

        while (true){
            try {
                System.out.print("Add location? (y/n): ");
                String answer = nextLine().trim();
                if (answer.equalsIgnoreCase("n")) {
                    return null;
                }
                else if (!answer.equalsIgnoreCase("y")) {
                    System.out.println("Error: you must enter 'y' or 'n' only.");
                    continue;
                }

                Float x = readFloat("Enter location x: ");
                Long y = readLong("Enter location y: ");
                Integer z = readInteger("Enter location z: ");
                return new Location(x, y, z);
            }
            catch (Exception e) {
                System.out.println("Error: invalid input. Please try again.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(nextLine().trim());
            } catch (Exception e) {
                System.out.println("Error: enter a valid number");
            }
        }
    }

    private Long readLongMax(String prompt, Long max) {
        while (true) {
            try {
                System.out.print(prompt);
                Long value = Long.parseLong(nextLine().trim());
                if (value > max) {
                    System.out.println("Error: value must be <= " + max);
                    continue;
                }
                return value;
            } catch (Exception e) {
                System.out.println("Error: enter a valid number");
            }
        }
    }

    private Long readLong(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Long.parseLong(nextLine().trim());
            } catch (Exception e) {
                System.out.println("Error: enter a valid number");
            }
        }
    }

    private Float readFloat(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Float.parseFloat(nextLine().trim());
            } catch (Exception e) {
                System.out.println("Error: enter a valid number");
            }
        }
    }

    private Integer readInteger(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(nextLine().trim());
            } catch (Exception e) {
                System.out.println("Error: enter a valid number");
            }
        }
    }
}