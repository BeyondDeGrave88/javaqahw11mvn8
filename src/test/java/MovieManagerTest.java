import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MovieManagerTest {

    @Test
    public void shouldAddAndFindAllMovies() {
        MovieManager manager = new MovieManager();

        manager.addMovie("Film_1");
        manager.addMovie("Film_2");
        manager.addMovie("Film_3");

        String[] expected = {"Film_1", "Film_2", "Film_3"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMovies_LessThanLimit() {
        MovieManager manager = new MovieManager();

        manager.addMovie("Film_1");
        manager.addMovie("Film_2");
        manager.addMovie("Film_3");

        String[] expected = {"Film_3", "Film_2", "Film_1"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMovies_EqualToLimit() {
        MovieManager manager = new MovieManager();

        manager.addMovie("Film_1");
        manager.addMovie("Film_2");
        manager.addMovie("Film_3");
        manager.addMovie("Film_4");
        manager.addMovie("Film_5");

        String[] expected = {"Film_5", "Film_4", "Film_3", "Film_2", "Film_1"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastMovies_MoreThanLimit() {
        MovieManager manager = new MovieManager();

        manager.addMovie("Film_1");
        manager.addMovie("Film_2");
        manager.addMovie("Film_3");
        manager.addMovie("Film_4");
        manager.addMovie("Film_5");
        manager.addMovie("Film_6");
        manager.addMovie("Film_7");

        String[] expected = {"Film_7", "Film_6", "Film_5", "Film_4", "Film_3"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindByCustomLimit() {
        MovieManager manager = new MovieManager(3);

        manager.addMovie("Film_1");
        manager.addMovie("Film_2");
        manager.addMovie("Film_3");
        manager.addMovie("Film_4");
        manager.addMovie("Film_5");

        String[] expected = {"Film_5", "Film_4", "Film_3"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldBeEmptyIfNoMoviesAdded_findAll() {
        MovieManager manager = new MovieManager();

        String[] expected = {};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldBeEmptyIfNoMoviesAdded_findLast() {
        MovieManager manager = new MovieManager();

        String[] expected = {};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }
}
