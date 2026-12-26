package api.actions;

import api.schemes.client.ClientRequestSchema;
import api.schemes.client.ClientResponseSchema;
import io.qameta.allure.Allure;

import java.util.List;

import static api.base.BaseApiMethods.*;

public class ClientsApi {

    private final String CLIENTS_REQ_WITH_ID = "/api/clients/{id}";
    private final String CLIENTS_REQ = "/api/clients";

    public ClientResponseSchema getClientById(String id) {
        return Allure.step("Получить клиента по id " + id, () -> sendGetWithPathParamsAndExtract(ClientResponseSchema.class, CLIENTS_REQ_WITH_ID, id));
    }

    public List<ClientResponseSchema> getAllClients() {
        return Allure.step("Получить список всех клиентов", () -> sendGetRequestAndExtractToList(ClientResponseSchema.class, CLIENTS_REQ));
    }

    public void createClient(ClientRequestSchema clientBody) {
        Allure.step("Создать клиента " + clientBody.getFullName(), () -> sendPostRequest(clientBody, CLIENTS_REQ).then().statusCode(201));
    }
}
