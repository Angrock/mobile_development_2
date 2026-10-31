package ru.mirea.goncharov.movieproject;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import ru.mirea.goncharov.movieproject.domain.models.Movie;
import ru.mirea.goncharov.movieproject.domain.repository.MovieRepository;
import ru.mirea.goncharov.movieproject.domain.usecases.GetFavoriteFilmUseCase;
import ru.mirea.goncharov.movieproject.domain.usecases.SaveMovieToFavoriteUseCase;

public class DomainUseCaseTest {

    private MovieRepository testRepository;
    private Movie savedMovie;

    @Before
    public void setUp() {
        savedMovie = new Movie(10, "Inception");
        testRepository = new MovieRepository() {
            @Override
            public boolean saveMovie(Movie movie) {
                savedMovie = movie;
                return true;
            }

            @Override
            public Movie getMovie() {
                return savedMovie;
            }
        };
    }

    @Test
    public void testGetFavoriteFilmUseCase() {
        GetFavoriteFilmUseCase useCase = new GetFavoriteFilmUseCase(testRepository);
        Movie result = useCase.execute();
        assertNotNull(result);
        assertEquals("Inception", result.getName());
        assertEquals(10, result.getId());
    }

    @Test
    public void testSaveMovieToFavoriteUseCase_success() {
        SaveMovieToFavoriteUseCase useCase = new SaveMovieToFavoriteUseCase(testRepository);
        boolean success = useCase.execute(new Movie(20, "Interstellar"));
        assertTrue(success);
        assertEquals("Interstellar", testRepository.getMovie().getName());
    }

    @Test
    public void testSaveMovieToFavoriteUseCase_emptyName() {
        SaveMovieToFavoriteUseCase useCase = new SaveMovieToFavoriteUseCase(testRepository);
        boolean success = useCase.execute(new Movie(30, ""));
        assertFalse(success);
    }
}
