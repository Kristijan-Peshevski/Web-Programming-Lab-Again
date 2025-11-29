package mk.ukim.finki.wp.lab.bootstrap;

import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.User;
import mk.ukim.finki.wp.lab.repository.AuthorRepository;
import mk.ukim.finki.wp.lab.repository.UserRepository;
import org.springframework.stereotype.Component;
import jakarta.annotation.PostConstruct;

@Component
public class DataHolder {

    private final AuthorRepository authorRepository;
    private final UserRepository userRepository;

    public DataHolder(AuthorRepository authorRepository, UserRepository userRepository) {
        this.authorRepository = authorRepository;
        this.userRepository = userRepository;
    }

    @PostConstruct
    public void init() {
        if (authorRepository.count() == 0) {
            authorRepository.save(new Author("George", "Orwell", "UK", "Writer"));
            authorRepository.save(new Author("J.K.", "Rowling", "UK", "Wizard Writer"));
            authorRepository.save(new Author("Leo", "Tolstoy", "Russia", "Classic"));
        }

        if (userRepository.count() == 0) {
            userRepository.save(new User("admin", "admin", "Admin", "User"));
            userRepository.save(new User("user", "user", "Regular", "User"));
        }
    }
}