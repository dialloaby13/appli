package com.appli.services;

import com.appli.dto.request.ClientRequest;
import com.appli.dto.response.ClientResponse;
import com.appli.entity.Client;
import com.appli.exception.BusinessException;
import com.appli.exception.ResourceNotFoundException;
import com.appli.mapper.ClientMapper;
import com.appli.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientService {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientResponse addClient(ClientRequest request) {
        if (clientRepository.existsByEmail(request.email())) {
            throw new BusinessException("Un client possède déjà cet email.");
        }

        Client client = clientMapper.toEntity(request);

        return clientMapper.toResponse(clientRepository.save(client));
    }


    @Transactional(readOnly = true)
    public List<ClientResponse> getClients() {

        return clientRepository.findAll()
                .stream()
                .map(clientMapper::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public ClientResponse getClientById(Long id) {

        Client client = findClient(id);

        return clientMapper.toResponse(client);
    }


    public ClientResponse updateClient(
            Long id,
            ClientRequest request
    ) {
        Client client = findClient(id);

        clientRepository.findByEmail(request.email())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BusinessException("Cet email est déjà utilisé.");
                });

        client.setFirstName(request.firstName());
        client.setLastName(request.lastName());
        client.setEmail(request.email());
        client.setAddress(request.address());

        return clientMapper.toResponse(clientRepository.save(client));
    }


    public void deleteClient(Long id) {

        Client client = findClient(id);

        if (!client.getOrders().isEmpty()) {
            throw new BusinessException("Impossible de supprimer un client ayant des commandes.");
        }

        clientRepository.delete(client);
    }


    private Client findClient(Long id) {

        return clientRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Client introuvable : " + id
                        )
                );
    }
}
