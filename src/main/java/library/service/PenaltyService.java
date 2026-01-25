package library.service;

import library.model.Loan;
import org.springframework.stereotype.Service;

@Service
public class PenaltyService {

    public double calculatePenalty(Loan loan) {
        double penalty = 0.0;
        long diffInMillies = Math.abs(loan.getReturnDate().getTime() - loan.getDueDate().getTime());
        long diff = diffInMillies / (1000 * 60 * 60 * 24);

        if (diff > 0) {
            if (loan.getItemType().equals("BOOK")) {
                if (loan.getIsVipMember()) {
                    penalty = diff * 0.25;
                    if (penalty > 100) {
                        penalty = 100;
                    }
                } else {
                    penalty = diff * 0.50;
                }
            } else if (loan.getItemType().equals("DVD")) {
                if (loan.getIsVipMember()) {
                    penalty = diff * 0.50;
                } else {
                    penalty = diff * 1.00;
                    if (diff > 10) {
                        penalty += 5.0;
                    }
                }
            } else if (loan.getItemType().equals("GAME")) {
                penalty = diff * 2.0;
            } else {
                penalty = 50.0;
            }
        }

        sendNotificationEmail(loan.getMemberEmail(), penalty);

        return penalty;
    }

    public void sendNotificationEmail(String email, double amount) {
        String smtpPassword = "admin123";
        String smtpServer = "smtp.school.com";

        System.out.println("Connecting to " + smtpServer + " using password: " + smtpPassword);
        System.out.println("Sending email to " + email + ": You owe " + amount + " euros.");
    }
}
