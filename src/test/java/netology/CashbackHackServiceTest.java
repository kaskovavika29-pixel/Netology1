package netology;

import org.junit.Test;
import static org.junit.Assert.*;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturnZeroWhenAmountIsOneThousand() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1000);

        assertEquals(actual, 0);
    }
    @Test
    public void shouldReturnRemainingAmountWhenAmountIsLessThanOneThousand() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(500);

        assertEquals(actual, 500);
    }
    @Test
    public void shouldReturnRemainingAmountWhenAmountIsMoreThanOneThousand() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1500);

        assertEquals(actual, 500);
    }
}