package mn.edu.must.sqat;

// Лаб 11 — хүчтэй болгосон тестийн багц (B1 + B2)
// Assertion-ууд яг утгаар + зааг утгын тестүүд

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new ScholarshipCalculator();
    }

    // ---- letterGrade: яг утга + зааг ----

    @Test
    void letterGrade_A() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("A", calc.letterGrade(90));      // зааг
        assertEquals("A", calc.letterGrade(100));
    }

    @Test
    void letterGrade_B() {
        assertEquals("B", calc.letterGrade(85));
        assertEquals("B", calc.letterGrade(80));      // зааг
        assertEquals("B", calc.letterGrade(89.99));
    }

    @Test
    void letterGrade_C() {
        assertEquals("C", calc.letterGrade(75));
        assertEquals("C", calc.letterGrade(70));
        assertEquals("C", calc.letterGrade(79.99));
    }

    @Test
    void letterGrade_D() {
        assertEquals("D", calc.letterGrade(65));
        assertEquals("D", calc.letterGrade(60));
        assertEquals("D", calc.letterGrade(69.99));
    }

    @Test
    void letterGrade_F() {
        assertEquals("F", calc.letterGrade(30));
        assertEquals("F", calc.letterGrade(0));
        assertEquals("F", calc.letterGrade(59.99));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    // ---- gpa: яг утга + switch бүх салаа ----

    @Test
    void gpa_exactValues() {
        assertEquals(4.0, calc.gpa(new double[]{95}), 0.001);           // A
        assertEquals(3.0, calc.gpa(new double[]{85}), 0.001);           // B
        assertEquals(2.0, calc.gpa(new double[]{75}), 0.001);           // C
        assertEquals(1.0, calc.gpa(new double[]{65}), 0.001);           // D
        assertEquals(0.0, calc.gpa(new double[]{40}), 0.001);           // F
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), 0.001);       // A+B
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), 0.001);       // C+D
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    // ---- scholarship: яг утга + бүх зааг ----

    @Test
    void scholarship_highTier() {
        // gpa >= 3.8 && credits >= 15 -> 100
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(100, calc.scholarship(4.0, 20, false));
    }

    @Test
    void scholarship_midTier() {
        // gpa >= 3.4 && credits >= 12 -> 70
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(70, calc.scholarship(3.7, 14, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        // high gpa but credits insufficient for high tier, but enough for mid
        assertEquals(70, calc.scholarship(3.9, 12, false));
        // high gpa, credits < 12 -> falls to base if >= 3.0
        assertEquals(50, calc.scholarship(3.9, 11, false));
    }

    @Test
    void scholarship_baseTier() {
        // gpa >= 3.0 -> 50
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(50, calc.scholarship(3.0, 10, false));
        assertEquals(50, calc.scholarship(3.3, 5, false));
    }

    @Test
    void scholarship_zero() {
        assertEquals(0, calc.scholarship(2.99, 20, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(0.0, 0, false));
    }

    @Test
    void scholarship_violationAlwaysZero() {
        assertEquals(0, calc.scholarship(4.0, 20, true));
        assertEquals(0, calc.scholarship(3.9, 16, true));
        assertEquals(0, calc.scholarship(3.5, 13, true));
        assertEquals(0, calc.scholarship(3.1, 5, true));
    }

    @Test
    void scholarship_boundaries() {
        // just below high tier
        assertEquals(70, calc.scholarship(3.799, 15, false)); // gpa < 3.8
        // (removed wrong expectation)
        // Wait: 3.8 >= 3.4 && 14 >= 12 -> 70
        assertEquals(70, calc.scholarship(3.8, 14, false));
        // just below mid
        assertEquals(50, calc.scholarship(3.399, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));
        // just below base
        assertEquals(0, calc.scholarship(2.999, 20, false));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }
}
