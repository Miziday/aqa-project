package tests.api.clients;

import api.base.BaseApiTest;
import api.schemes.client.ClientResponseSchema;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ClientListIsEmptyAfterResetDataTest extends BaseApiTest {

    @Test
    public void clientListIsEmptyAfterResetDataTest() {

        // очистка всех данных
        supportApi().resetTestData();
        List<ClientResponseSchema> clientList = clientsApi().getAllClients();

        Assert.assertTrue(clientList.isEmpty());
    }
}
