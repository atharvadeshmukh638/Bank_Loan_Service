package com.tka;
import com.tka.services.EmiCalculator;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class EmiCalculatorTest {
    @Test void reducingBalanceEmi() {
        BigDecimal emi = EmiCalculator.calculate(new BigDecimal("100000"), new BigDecimal("12"), 12);
        assertEquals(new BigDecimal("8884.88"), emi);
        assertEquals(new BigDecimal("106618.56"), EmiCalculator.total(emi,12));
    }
    @Test void zeroInterest() {
        assertEquals(new BigDecimal("1000.00"), EmiCalculator.calculate(new BigDecimal("12000"), BigDecimal.ZERO,12));
    }
    @Test void invalidInputs() {
        assertThrows(IllegalArgumentException.class, () -> EmiCalculator.calculate(BigDecimal.ZERO, BigDecimal.ONE,12));
        assertThrows(IllegalArgumentException.class, () -> EmiCalculator.calculate(BigDecimal.TEN, BigDecimal.ONE,0));
    }
}
