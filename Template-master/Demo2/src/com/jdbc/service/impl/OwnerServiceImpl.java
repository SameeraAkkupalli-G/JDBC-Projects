package com.jdbc.service.impl;

import com.jdbc.dto.OwnerDTO;
import com.jdbc.exception.DuplicateOwnerException;
import com.jdbc.exception.OwnerNotFoundException;
import com.jdbc.repository.impl.OwnerRepositoryImpl;
import com.jdbc.service.OwnerService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class OwnerServiceImpl implements OwnerService {

    private static final String owner_not_found="owner not found by ID: ";
    private static final String owner_Already_Exist="OWNER ALREADY EXIST BY ID";
    private final OwnerRepositoryImpl ownerRepository;

    public OwnerServiceImpl()
    {
        this.ownerRepository = new OwnerRepositoryImpl();
    }

    @Override
    public void saveOwner(OwnerDTO ownerDTO) throws DuplicateOwnerException {
        OwnerDTO ownerDto=ownerRepository.findOwner((Integer) ownerDTO.getId());
        if(Objects.nonNull(ownerDto)){

            throw new DuplicateOwnerException(owner_Already_Exist+ownerDTO.getId());
        }else{
            ownerRepository.saveOwner(ownerDTO);
        }

    }

    @Override
    public OwnerDTO findOwner(int ownerId) throws OwnerNotFoundException {
        OwnerDTO ownerDTO=ownerRepository.findOwner(ownerId);
        if(Objects.isNull(ownerDTO)){
            throw new OwnerNotFoundException("Owner_not_found"+ownerId);

        }else{
            return ownerDTO;
        }

    }

    @Override
    public void updatePetDetails(int ownerId, String petName) throws OwnerNotFoundException {

    }

    @Override
    public void deleteOwner(int ownerId) throws OwnerNotFoundException {
    }

    @Override
    public List<OwnerDTO> findAllOwners() {
        return null;
    }

    @Override
    public List<OwnerDTO> findOwner(String ownerEmailId, LocalDate petBirthDate) {
        return null;
    }

}