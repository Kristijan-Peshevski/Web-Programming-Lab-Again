package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
// The ID type is String because username is the @Id in the User model
public interface UserRepository extends JpaRepository<User, String> {

    // Helper method to find a user by both username and password (for login)
    Optional<User> findByUsernameAndPassword(String username, String password);
}