package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.ClientDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Client;
import com.horeb.gls.repository.ClientRepository;
import com.horeb.gls.service.ClientService;
@Service
public class ClientServiceImpl implements ClientService{
	 private final ClientRepository clientRepository;

	    public ClientServiceImpl(ClientRepository clientRepository) {
	        this.clientRepository = clientRepository;
	    }
	    @Override
		public Client saveClient(ClientDTO dto) {
			Client client=new Client();
			client.setClientId(UUID.randomUUID().toString());
			client.setDateCreation(LocalDateTime.now());
			client.setDateModification(null);
			client.setNom(dto.getNom());
			client.setEmail(dto.getEmail());
			client.setNumeroIdentite(dto.getNumeroIdentite());
			client.setTelephone(dto.getTelephone());
			client.setDateInscription(dto.getDateInscription());
			client.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());
			
			return clientRepository.save(client);
		}
	    @Override
	    public List<Client> getAllClient() {
	        return clientRepository.findAll();
	    }
	    @Override
	    public Optional<Client> getClientById(String id) {
	        return clientRepository.findById(id);
	    }
	    @Override
	    public Client updateClient(String id, ClientDTO client) {
	        return clientRepository.findById(id)
	                .map(existingClient -> {
	                    existingClient.setNom(client.getNom());
	                    existingClient.setEmail(client.getEmail());
	                    existingClient.setNumeroIdentite(client.getNumeroIdentite());
	                    existingClient.setTelephone(client.getTelephone());
	                    existingClient.setDateInscription(client.getDateInscription());
	                    existingClient.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());
	                    existingClient.setDateModification(LocalDateTime.now());
	                    return clientRepository.save(existingClient);
	                })
	                .orElseThrow(() -> new RuntimeException("Client non trouvé avec id: " + id));
	    }
	    @Override
	    public void deleteClient(String id) {

	        Client client = clientRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Client not found with ID: " + id));

	        clientRepository.delete(client);
	    }

	    
}
