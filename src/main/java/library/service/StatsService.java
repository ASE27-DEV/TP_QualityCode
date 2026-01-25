package library.service;

import library.model.Loan;
import org.springframework.stereotype.Service;

@Service
public class StatsService {

    public double calculateProjection(Loan loan) {
        double projectedRevenue = 0.0;
        long diffInMillies = Math.abs(loan.getReturnDate().getTime() - loan.getDueDate().getTime());
        long diff = diffInMillies / (1000 * 60 * 60 * 24);

        if (diff > 0) {
            if (loan.getItemType().equals("BOOK")) {
                if (loan.getIsVipMember()) {
                    projectedRevenue = diff * 0.25;
                    if (projectedRevenue > 100) {
                        projectedRevenue = 100;
                    }
                } else {
                    projectedRevenue = diff * 0.50;
                }
            } else if (loan.getItemType().equals("DVD")) {
                if (loan.getIsVipMember()) {
                    projectedRevenue = diff * 0.50;
                } else {
                    projectedRevenue = diff * 1.00;
                    if (diff > 10) {
                        projectedRevenue += 5.0;
                    }
                }
            } else if (loan.getItemType().equals("GAME")) {
                projectedRevenue = diff * 2.0;
            } else {
                projectedRevenue = 50.0;
            }
        }

        System.out.println("Projected revenue for this loan: " + projectedRevenue);
        return projectedRevenue;
    }
}
