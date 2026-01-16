package com.horeb.gls.service;

import java.util.List;
import java.util.Optional;

import com.horeb.gls.dto.ClientDTO;
import com.horeb.gls.model.Client;


public interface ClientService {
	 Client saveClient(ClientDTO client);
	    List<Client> getAllClient();
	    Optional<Client> getClientById(String id);
	    Client updateClient(String id, ClientDTO client);
	    void deleteClient(String id);
}
