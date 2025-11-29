package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;

@Entity
public class BookReservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bookTitle;
    private String readerName;
    private String readerAddress;
    private int numberOfCopies;
    private String clientIp;

    public BookReservation() {}

    public BookReservation(String bookTitle, String readerName, String readerAddress, int numberOfCopies, String clientIp) {
        this.bookTitle = bookTitle;
        this.readerName = readerName;
        this.readerAddress = readerAddress;
        this.numberOfCopies = numberOfCopies;
        this.clientIp = clientIp;
    }

    // Getters...
    public String getBookTitle() { return bookTitle; }
    public String getReaderName() { return readerName; }
    public String getReaderAddress() { return readerAddress; }
    public int getNumberOfCopies() { return numberOfCopies; }
    public String getClientIp() { return clientIp; }
}