package com.horeb.gls.serviceImplement;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.horeb.gls.dto.RoleDTO;
import com.horeb.gls.enumeration.EnumProject;
import com.horeb.gls.model.Role;
import com.horeb.gls.repository.RoleRepository;
import com.horeb.gls.service.RoleService;
@Service
public class RoleServiceImpl implements RoleService{
	
	
    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
    	
        this.roleRepository = roleRepository;
    }
    
	@Override
	public Role saveRole(RoleDTO dto) {
		Role role=new Role();
		role.setRoleId(UUID.randomUUID().toString());
		role.setDateCreation(LocalDateTime.now());
		role.setDateModification(null);
		role.setDescription(dto.getDescription());
		role.setNom(dto.getNom());
		role.setStatusBd(EnumProject.Business_Status_StateDb_Create.toString());
		
		return roleRepository.save(role);
	}

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Optional<Role> getRoleById(String id) {
        return roleRepository.findById(id);
    }
    

    @Override
    public Role updateRole(String id, RoleDTO role) {
        return roleRepository.findById(id)
                .map(existingRole -> {
                    existingRole.setNom(role.getNom());
                    existingRole.setDescription(role.getDescription());
                    existingRole.setStatusBd(EnumProject.Business_Status_StateDb_Update.toString());
                    existingRole.setDateModification(LocalDateTime.now());
                    return roleRepository.save(existingRole);
                })
                .orElseThrow(() -> new RuntimeException("Role non trouvé avec id: " + id));
    }

	@Override
	public void deleteRole(String id) {
	
        if (!roleRepository.existsById(id)) {
            throw new RuntimeException("Role non trouvé avec id: " + id);
        }
        roleRepository.deleteById(id);
    
		
	}

}
