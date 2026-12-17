package Oop;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SubGuardService {

    public double calculateMonthly(Subscription[] arr, int count) {
        double total = 0;
        for (int i = 0; i < count; i++) {
            Subscription s = arr[i];
            if (s != null && !s.deleted && "Active".equalsIgnoreCase(s.status)) {
                if ("Yearly".equalsIgnoreCase(s.cycle)) {
                    total = total + (s.price / 12.0);
                } else if ("Quarterly".equalsIgnoreCase(s.cycle)) {
                    total = total + (s.price / 3.0);
                } else {
                    total = total + s.price;
                }
            }
        }
        return total;
    }

    public double calculateYearly(Subscription[] arr, int count) {
        return calculateMonthly(arr, count) * 12.0;
    }

    public long getDaysLeft(Subscription s) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date target = sdf.parse(s.nextDate);
            Date today = sdf.parse(sdf.format(new Date()));
            long diffMillis = target.getTime() - today.getTime();
            return diffMillis / (1000L * 60 * 60 * 24);
        } catch (Exception e) {
            return 0;
        }
    }
}