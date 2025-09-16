package my.project.game.recommender;

import net.bytebuddy.asm.Advice;
import org.junit.BeforeClass;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class GameRecommenderTest {

    private static List<Game> games;
    private static GameRecommender gameRecommender;

    @BeforeAll
    public static void setUp() throws IOException{
        Reader gameStream = initGamesInfoStream();
        try(BufferedReader reader = new BufferedReader(gameStream)){
            games = reader.lines()
                    .map(Game::of)
                    .toList();
        }

         gameRecommender = new GameRecommender(initGamesInfoStream());
    }

    @Test
    public void IsExistingDatasetLoadedCorrectly(){
        String assertMessageGames = "Number of games in the game recommender doesn't match the number of game in the dataset";
        String assertMessageFirstGame = "The first game of the dateset doesn't match the first in the game recommender";

        List<Game> actualGames = gameRecommender.getAllGames();
        int expected = games.size();
        int actual = actualGames.size();

        assertEquals(actual, expected,assertMessageGames);
        assertEquals(games.get(0), actualGames.get(0));
    }

    @Test
    public void GetExplicitGameUnmodified(){
        String assetMessage ="returned collection is not unmodifiable ";
        List<Game> actualGames = gameRecommender.getAllGames();

        try{
            actualGames.clear();
        }catch (UnsupportedOperationException e){
            return ;
        }

        fail(assetMessage);
    }

    @Test
    public void isGetReleaseAfterReturnsCorrectlyListOfGamesForCertainYear(){
        String assertMessage = "The list of games released after the given date doesn't match";

        LocalDateTime date = LocalDate.parse("23-May-2010",
                DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.ENGLISH)).atStartOfDay();

        List<Game> actualGames = gameRecommender.getGamesReleasedAfter(LocalDate.from(date));
        List<Game> expectedGames = List.of(games.get(7));

        assertEquals(expectedGames, actualGames, assertMessage);
    }

    @Test
    public void isGetAllNamesOfGamesReleasedInReturnsCorrectString(){
        String assertMessage = "Incorrect result, this games aren't released this year";

        String expectedGames =" Grand Theft Auto IV,  Grand Theft Auto IV";
        String actualGames = gameRecommender.getAllNamesOfGamesReleasedIn(2008);

       assertEquals(expectedGames,actualGames,assertMessage);

    }

    public static Reader initGamesInfoStream(){
        String [] gamesInfo = {
       "The Legend of Zelda: Ocarina of Time,Nintendo 64,23-Nov-1998,As a young boy Link is tricked by Ganondorf the King of the Gerudo Thieves. The evil human uses Link to gain access to the Sacred Realm where he places his tainted hands on Triforce and transforms the beautiful Hyrulean landscape into a barren wasteland. Link is determined to fix the problems he helped to create so with the help of Rauru he travels through time gathering the powers of the Seven Sages.,99,9.1",
       " Tony Hawk's Pro Skater 2,PlayStation,20-Sep-2000,As most major publishers' development efforts shift to any number of next-generation platforms Tony Hawk 2 will likely stand as one of the last truly fantastic games to be released on the PlayStation.,98,7.4",
       " Grand Theft Auto IV,PlayStation 3,29-Apr-2008,[Metacritic's 2008 PS3 Game of the Year; Also known as GTA IV] What does the American Dream mean today? For Niko Belic fresh off the boat from Europe. It's the hope he can escape his past. For his cousin Roman it is the vision that together they can find fortune in Liberty City gateway to the land of opportunity. As they slip into debt and are dragged into a criminal underworld by a series of shysters thieves and sociopaths they discover that the reality is very different from the dream in a city that worships money and status and is heaven for those who have them an a living nightmare for those who don't. [Rockstar Games],98,7.7",
       " SoulCalibur,Dreamcast,08-Sep-1999,This is a tale of souls and swords transcending the world and all its history told for all eternity... The greatest weapons-based fighter returns this time on Sega Dreamcast. Soul Calibur unleashes incredible graphics fantastic fighters and combos so amazing they'll make your head spin!,98,8.4",
       " Grand Theft Auto IV,Xbox 360,29-Apr-2008,[Metacritic's 2008 Xbox 360 Game of the Year; Also known as GTA IV] What does the American Dream mean today? For Niko Belic fresh off the boat from Europe. It's the hope he can escape his past. For his cousin Roman it is the vision that together they can find fortune in Liberty City gateway to the land of opportunity. As they slip into debt and are dragged into a criminal underworld by a series of shysters thieves and sociopaths they discover that the reality is very different from the dream in a city that worships money and status and is heaven for those who have them an a living nightmare for those who don't. [Rockstar Games],98,7.9",
       " Super Mario Galaxy,Wii,12-Nov-2007,[Metacritic's 2007 Wii Game of the Year] The ultimate Nintendo hero is taking the ultimate step ... out into space. Join Mario as he ushers in a new era of video games defying gravity across all the planets in the galaxy. When some creature escapes into space with Princess Peach Mario gives chase exploring bizarre planets all across the galaxy. Mario Peach and enemies new and old are here. Players run jump and battle enemies as they explore all the planets in the galaxy. Since this game makes full use of all the features of the Wii Remote players have to do all kinds of things to succeed: pressing buttons swinging the Wii Remote and the Nunchuk and even pointing at and dragging things with the pointer. Since he's in space Mario can perform mind-bending jumps unlike anything he's done before. He'll also have a wealth of new moves that are all based around tilting pointing and shaking the Wii Remote. Shake tilt and point! Mario takes advantage of all the unique aspects of the Wii Remote and Nunchuk controller unleashing new moves as players shake the controller and even point at and drag items with the pointer. [Nintendo],97,9.1",
       "Super Mario Galaxy 2,Wii,23-May-2010,Super Mario Galaxy 2 the sequel to the galaxy-hopping original game includes the gravity-defying physics-based exploration from the first game but is loaded with entirely new galaxies and features to challenge players. On some stages Mario can pair up with his dinosaur buddy Yoshi and use his tongue to grab items and spit them back at enemies. Players can also have fun with new items such as a drill that lets our hero tunnel through solid rock. [Nintendo],97,9.1",
       "Red Dead Redemption 2,Xbox One,26-Oct-2018,Developed by the creators of Grand Theft Auto V and Red Dead Redemption Red Dead Redemption 2 is an epic tale of life in Americaâ€™s unforgiving heartland. The gameâ€™s vast and atmospheric world also provides the foundation for a brand new online multiplayer experience. America 1899. The end of the Wild West era has begun. After a robbery goes badly wrong in the western town of Blackwater Arthur Morgan and the Van der Linde gang are forced to flee. With federal agents and the best bounty hunters in the nation massing on their heels the gang has to rob steal and fight their way across the rugged heartland of America in order to survive. As deepening internal fissures threaten to tear the gang apart Arthur must make a choice between his own ideals and loyalty to the gang that raised him. [Rockstar],97,8"
        };

        return new StringReader(Arrays.stream(gamesInfo).collect(Collectors.joining(System.lineSeparator())));
    }

}