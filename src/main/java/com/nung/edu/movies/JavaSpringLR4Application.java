package com.nung.edu.movies;

import com.nung.edu.movies.resources.MovieResource;
import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;

public class JavaSpringLR4Application extends Application<JavaSpringLR4Configuration> {

    public static void main(final String[] args) throws Exception {
        new JavaSpringLR4Application().run(args);
    }

    @Override
    public String getName() {
        return "JavaSpringLR4";
    }

    @Override
    public void initialize(final Bootstrap<JavaSpringLR4Configuration> bootstrap) {
    }

    @Override
    public void run(final JavaSpringLR4Configuration configuration,
                    final Environment environment) {
        environment.jersey().register(new MovieResource());
    }
}