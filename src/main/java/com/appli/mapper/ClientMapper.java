package com.appli.mapper;

import com.appli.dto.request.ClientRequest;
import com.appli.dto.response.ClientResponse;
import com.appli.entity.Client;
import org.springframework.stereotype.Component;


@Component
public class ClientMapper {

    public Client toEntity(ClientRequest request) {

        Client client = new Client();

        client.setFirstName(request.firstName());
        client.setLastName(request.lastName());
        client.setEmail(request.email());
        client.setAddress(request.address());

        return client;
    }


    public ClientResponse toResponse(Client entity) {

        return new ClientResponse(
                entity.getId(),
                entity.getFirstName(),
                entity.getLastName(),
                entity.getEmail(),
                entity.getAddress()
        );
    }


}
