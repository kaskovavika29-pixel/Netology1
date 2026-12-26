package netology;

import org.testng.annotations.Test;
import org.testng.Assert;

public class CashbackHackServiceTest {

    @Test
    public void shouldReturnZeroWhenAmountIsOneThousand() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1000);

        Assert.assertEquals(actual, 0);
    }
    @Test
    public void shouldReturnRemainingAmountWhenAmountIsLessThanOneThousand() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(500);

        Assert.assertEquals(actual, 500);
    }
    @Test
    public void shouldReturnRemainingAmountWhenAmountIsMoreThanOneThousand() {
        CashbackHackService service = new CashbackHackService();

        int actual = service.remain(1500);

        Assert.assertEquals(actual, 500);
    }
}