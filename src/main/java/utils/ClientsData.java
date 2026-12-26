package utils;

import api.schemes.client.ClientRequestSchema;

import static utils.FakeData.*;

public class ClientsData {

    public static ClientRequestSchema getRandomClintRequestBody() {

        return ClientRequestSchema.builder()
                .id(getRandomUuidString())
                .fullName(getRandomFullName())
                .phone(getRandomPhoneNumber())
                .email(getRandomEmail()).build();
    }
}
