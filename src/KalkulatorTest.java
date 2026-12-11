import org.junit.Test;
import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    @Test
    void zamienZDziesietnegoNaInnySystem_JezeliSystemDwojkowy() {
        Assertions.assertEquals("1011", Kalkulator.zamienZDziesietnegoNaInnySystem(11,2));
    }

    @Test
    void zamienNaSystemDziesietnyZInnegoSystemu_JezeliSystemSzesnastkowy() {
        Assertions.assertEquals("A5", Kalkulator.zamienZDziesietnegoNaInnySystem(165,16));
    }
    @Test
    void zamienNaSystemDziesietnyZInnegoSystemu_JezeliSystemDziesietny() {
        Assertions.assertEquals("25", Kalkulator.zamienZDziesietnegoNaInnySystem(25,10));
    }
    @Test
    void zamienNASystemDziesietnyZInnegoSystemu_JezeliSystemDwojkowy() {
        Assertions.assertEquals("11", Kalkulator.zamienNaSystemDziesietnyZInnegoSystemu("1011",2));
    }
    @Test
    void zamienNASystemDziesietnyZInnegoSystemu_JezeliSystemSzesnastkowy() {
        Assertions.assertEquals("165", Kalkulator.zamienNaSystemDziesietnyZInnegoSystemu("A5",16));
    }
    @Test
    void zamienNASystemDziesietnyZInnegoSystemu_JezeliSystemDziesietny() {
        Assertions.assertEquals("25", Kalkulator.zamienNaSystemDziesietnyZInnegoSystemu("25",10));
    }
}