package codemind;

import java.util.ArrayList;
import java.util.List;

public class InstalmentPlanner {

    public List<Double> split(double total, int parts) {
        if (total <= 0) {
            throw new IllegalArgumentException("Total must be above zero");
        }
        if (parts < 2) {
            throw new IllegalArgumentException("At least 2 instalments");
        }
        List<Double> result = new ArrayList<>();
        double each = total / parts;
        for (int i = 0; i < parts; i++) {
            result.add(each);
        }
        return result;
    }
}