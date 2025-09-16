package my.project.game.recommender;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
// TO DO
public record Game(String name, String platform, LocalDateTime releaseDate, String summary, int metaScored, double userReview) {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
    private static final String GAME_ATTRIBUTE_DELIMITER = ",";

    private static final int NAME = 0;
    private static final int PLATFORM = 1;
    private static final int RELEASE_DATE = 2;
    private static final int SUMMARY = 3;
    private static final int META_SCORED = 4;
    private static final int USER_REVIEW = 5;

    public static Game of(String line) {
        //final String[] tokens = line.split(GAME_ATTRIBUTE_DELIMITER);
        final String[] tokens = line.split(",", 6);


        String name = tokens[NAME];
        String platform = tokens[PLATFORM];
        LocalDateTime releaseDate = LocalDateTime.parse(
                tokens[2].trim() + " 00:00",
                DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm", Locale.ENGLISH)
        );
       // LocalDateTime releaseDate = LocalDateTime.parse(tokens[RELEASE_DATE], DATE_FORMATTER);
        String summary = tokens[SUMMARY]; int metaScored = Integer.parseInt(tokens[META_SCORED]);
        double userReview = Double.parseDouble(tokens[USER_REVIEW]);
        return new Game(name, platform, releaseDate, summary, metaScored, userReview);
    }
}