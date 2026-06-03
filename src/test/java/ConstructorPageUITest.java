import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;
import pages.OrderPage;

import static org.junit.Assert.assertTrue;


public class ConstructorPageUITest extends BaseUITest {
    @Test
    @DisplayName("UI: Переход на вкладку «Соусы»")
    @Description("Клик по «Соусы» → вкладка становится активной")
    public void switchToSaucesTabShouldWork() {
        OrderPage page = new OrderPage(driver);
        page.open();
        page.switchToSaucesTab();
        assertTrue("Вкладка 'Соусы' должна быть активной", page.tabSaucesActive());
    }

    @Test
    @DisplayName("UI: Переход на вкладку «Булки»")
    @Description("Клик по «Булки» → вкладка становится активной")
    public void switchToBunsTabShouldWork() {
        OrderPage page = new OrderPage(driver);
        page.open();
        page.switchToSaucesTab();
        page.switchToBunsTab();
        assertTrue("Вкладка 'Булки' должна быть активной", page.tabBunsActive());
    }


    @Test
    @DisplayName("UI: Переход на вкладку «Начинки»")
    @Description("Клик по «Начинки» → вкладка становится активной")
    public void switchToFillingsTabShouldWork() {
        OrderPage page = new OrderPage(driver);
        page.open();
        page.switchToFillingsTab();
        assertTrue("Вкладка 'Начинки' должна быть активной", page.tabFillingsActive());
    }
}
