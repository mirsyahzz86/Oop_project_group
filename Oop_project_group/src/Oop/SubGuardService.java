package Oop;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class SubGuardService {

    public double calculateMonthly(List<Subscription> list) {
        double total = 0;
        for (int i = 0; i < list.size(); i++) {
            Subscription s = list.get(i);
            if (!s.deleted && s.status.equalsIgnoreCase("Active")) {
                if (s.cycle.equalsIgnoreCase("Yearly")) {
                    total = total + (s.price / 12.0);
                } else if (s.cycle.equalsIgnoreCase("Quarterly")) {
                    total = total + (s.price / 3.0);
                } else {
                    total = total + s.price;
                }
            }
        }
        return total;
    }

    public double calculateYearly(List<Subscription> list) {
        return calculateMonthly(list) * 12.0;
    }

    public long getDaysLeft(Subscription s) {
        return ChronoUnit.DAYS.between(LocalDate.now(), s.nextDate);
    }
}