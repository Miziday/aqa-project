package infostructure;

import api.actions.ClientsApi;
import api.actions.SupportApi;
import ui.pages.InventoryPage;
import ui.pages.LoginPage;
import utils.AssertSteps;

public class BaseRouter {

    // Asserts

    protected AssertSteps assertSteps() {
        return new AssertSteps();
    }

    // Pages

    protected LoginPage loginPage() {
        return new LoginPage();
    }

    protected InventoryPage inventoryPage() {
        return new InventoryPage();
    }

    // API

    protected ClientsApi clientsApi() {
        return new ClientsApi();
    }

    protected SupportApi supportApi() {
        return new SupportApi();
    }
}
