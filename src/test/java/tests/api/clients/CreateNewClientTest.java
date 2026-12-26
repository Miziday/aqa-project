package tests.api.clients;

import api.base.BaseApiTest;
import api.schemes.client.ClientRequestSchema;
import api.schemes.client.ClientResponseSchema;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ClientsData;

public class CreateNewClientTest extends BaseApiTest {

    @Test
    public void createNewClientTest() {

        ClientRequestSchema client = ClientsData.getRandomClintRequestBody();

        clientsApi().createClient(client);

        ClientResponseSchema response = clientsApi().getClientById(client.getId());

        Assert.assertEquals(response.getFullName(), client.getFullName());
        Assert.assertEquals(response.getEmail(), client.getEmail());
        Assert.assertEquals(response.getPhone(), client.getPhone());
    }
}
