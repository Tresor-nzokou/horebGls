package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.UserDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.User;
import com.horeb.gls.repository.UserRepository;
import com.horeb.gls.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	  private final UserRepository userRepository;

	    public UserServiceImpl(UserRepository userRepository) {
	    	
	        this.userRepository = userRepository;
	    }
	    
		@Override
		public User saveUser(UserDTO dto) {
			User user=new User();
			user.setUserId(UUID.randomUUID().toString());
			user.setDateCreation(LocalDateTime.now());
			user.setDateModification(null);
			user.setUserName(dto.getUserName());
			user.setPassword(dto.getPassword());
			user.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());
			
	    return userRepository.save(user);
}
		
		 @Override
		    public List<User> getAllUsers() {
		        return userRepository.findAll();
		    }

		    @Override
		    public Optional<User> getUserById(String id) {
		        return userRepository.findById(id);
		    }
		    
		    @Override
		    public User updateUser(String id, UserDTO user) {
		        return userRepository.findById(id)
		                .map(existingUser -> {
		                	 existingUser.setUserName(user.getUserName());
		                     existingUser.setPassword(user.getPassword());
		                     existingUser.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());
		                     existingUser.setDateModification(LocalDateTime.now());
		                     return userRepository.save(existingUser);
		                 })
		                 .orElseThrow(() -> new RuntimeException("user non trouvé avec id: " + id));
		     }
		    
		    @Override
			public void deleteUser(String id) {
			
		        if (!userRepository.existsById(id)) {
		            throw new RuntimeException("Role non trouvé avec id: " + id);
		        }
		       userRepository.deleteById(id);
}
}
		                
		    
