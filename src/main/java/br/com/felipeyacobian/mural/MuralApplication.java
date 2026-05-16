package br.com.felipeyacobian.mural;

import br.com.felipeyacobian.mural.repositories.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MuralApplication {

    public static void main(String[] args) {

        var context =
                SpringApplication.run(
                        MuralApplication.class,
                        args
                );

        var repository =
                context.getBean(UserRepository.class);

        if (repository.count() == 0) {

            repository.save(
                    "admin",
                    "admin",
                    "ADMIN"
            );

            repository.save(
                    "user",
                    "user",
                    "USER"
            );
        }
    }
}