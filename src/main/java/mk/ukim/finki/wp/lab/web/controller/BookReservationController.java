package mk.ukim.finki.wp.lab.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.repository.BookReservationRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/bookReservation")
public class BookReservationController {

    private final BookReservationRepository reservationRepository;

    public BookReservationController(BookReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    @PostMapping
    public String placeReservation(@RequestParam String bookTitle,
                                   @RequestParam String readerName,
                                   @RequestParam String readerAddress,
                                   @RequestParam int numCopies,
                                   HttpServletRequest request,
                                   Model model) {

        String clientIp = request.getRemoteAddr();
        BookReservation reservation = new BookReservation(bookTitle, readerName, readerAddress, numCopies, clientIp);
        reservationRepository.save(reservation);

        model.addAttribute("reservation", reservation);
        return "reservationConfirmation";
    }
}