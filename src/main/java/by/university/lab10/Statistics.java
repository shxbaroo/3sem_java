package by.university.lab10;

import java.math.BigDecimal;
import java.math.MathContext;

public record Statistics(long expected, long valid, long invalid, long missing, long extra,
                         BigDecimal sum) {
    public BigDecimal average() throws NumberDataException {
        if (valid == 0) {
            throw new NumberDataException("Нет корректных чисел для вычисления среднего");
        }
        return sum.divide(BigDecimal.valueOf(valid), MathContext.DECIMAL128);
    }
}
