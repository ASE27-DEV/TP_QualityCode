package library.controller;

import library.model.Loan;
import library.repository.LoanRepository;
import library.service.PenaltyService;
import library.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LibraryController {

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private StatsService statsService;

    @Autowired
    private PenaltyService penaltyService;

    @PostMapping("/{id}/return-mail")
    public String returnLoan(@PathVariable Long id) {
        Loan loan = loanRepository.findById(id).get();
        loan.setReturnDate(new Date());
        loanRepository.save(loan);
        double fee = statsService.calculateProjection(loan);
        return "Livre retourné. Pénalité : " + fee + " euros.";
    }

    @PostMapping("/{id}/return")
    public String returnLoanWithoutMail(@PathVariable Long id) {
        Loan loan = loanRepository.findById(id).get();
        loan.setReturnDate(new Date());
        loanRepository.save(loan);
        double fee = penaltyService.calculatePenalty(loan);
        return "Livre retourné. Pénalité : " + fee + " euros.";
    }

    @GetMapping("/process-overdue")
    public String processOverdueLoans() {
        System.out.println("--- DEBUG: Lancement du batch de relances ---");
        List<Loan> loans = loanRepository.findAll();
        StringBuilder report = new StringBuilder();

        int i = 0;
        while (i < loans.size()) {
            Loan l = loans.get(i);
            if (l.getItemType().equals("BOOK") || l.getItemType().equals("GAME")) {
                report.append("Checking book/game: ").append(l.getId()).append("\n");
                i++;
            } else if (l.getItemType().equals("DVD")) {
                report.append("Checking DVD: ").append(l.getId()).append("\n");
                System.out.println("STUCK ON DVD ID: " + l.getId());
            } else {
                i++;
            }
        }
        return report.toString();
    }
}
