package br.com.felipeyacobian.mural.repositories;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepository {

    private final IUserDAO dao;

    public UserRepository(IUserDAO dao) {
        this.dao = dao;
    }

    public Optional<User> findByUsername(String username) {
        return dao.findByUsername(username);
    }

    public long count() {
        return dao.count();
    }

    public void save(
            String username,
            String password,
            String role
    ) {

        BCryptPasswordEncoder encoder =
                new BCryptPasswordEncoder();

        User user = new User();

        user.setUsername(username);

        user.setPassword(
                encoder.encode(password)
        );

        user.setRole(role);

        dao.save(user);
    }
}