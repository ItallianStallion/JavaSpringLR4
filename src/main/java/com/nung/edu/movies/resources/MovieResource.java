package com.nung.edu.movies.resources;

import com.nung.edu.movies.api.Movie;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

@Path("/movies")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MovieResource {

    private final List<Movie> movies = new ArrayList<>();

    public MovieResource() {
        movies.add(new Movie(1, "Дюна", "Дені Вільнев"));
        movies.add(new Movie(2, "Інтерстеллар", "Крістофер Нолан"));
    }

    @GET
    public List<Movie> getAllMovies() {
        return movies;
    }
    @GET
    @Path("/{id}")
    public Response getMovieById(@PathParam("id") int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return Response.ok(movie).build();
            }
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    @POST
    public Response addMovie(Movie movie) {
        movies.add(movie);
        return Response.ok(movie).build();
    }
}