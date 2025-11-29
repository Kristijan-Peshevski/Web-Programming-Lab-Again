package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Finds books where the author's ID matches the one provided
    List<Book> findAllByAuthor_Id(Long authorId);

    // Custom search: finds books containing text in title AND having rating >= specific value
    List<Book> findByTitleContainingIgnoreCaseAndAverageRatingGreaterThanEqual(String text, Double rating);
}