package com.ecommerce.project.service;

import com.ecommerce.project.exceptions.ResourceNotFoundException;
import com.ecommerce.project.model.Address;
import com.ecommerce.project.model.User;
import com.ecommerce.project.payload.AddressDTO;
import com.ecommerce.project.repositories.AddressRepository;
import com.ecommerce.project.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressServiceImpl implements AddressService{
    @Autowired
    ModelMapper modelMapper;

    @Autowired
    AddressRepository addressRepository;

    @Autowired
    UserRepository userRepository;

    @Override
    public AddressDTO createAddress(AddressDTO addressDTO, User loggedInUser) {
        // Convert the incoming address data (DTO) into a real database object (Entity)
        Address address = modelMapper.map(addressDTO, Address.class);

        // Get the list of existing addresses belonging to the current user
        List<Address> addresses = loggedInUser.getAddresses();

        // If the user doesn't have an address list yet, create a brand new empty list
        if (addresses == null) {
            addresses = new ArrayList<>();
        }

        // Add the new address to the user's list of addresses
        addresses.add(address);

        // Update the user object with the updated address list
        loggedInUser.setAddresses(addresses);

        // Link the new address object back to this specific user
        address.setUser(loggedInUser);

        // Save the new address into the database
        Address savedAddress = addressRepository.save(address);

        // Convert the saved database object back into a data transfer format (DTO) and send it back
        return modelMapper.map(savedAddress, AddressDTO.class);
    }

    @Override
    public List<AddressDTO> getAddresses() {
        return addressRepository.findAll()
                .stream()
                .map(address -> modelMapper.map(address, AddressDTO.class))
                .toList(); // Java 16+; use Collectors.toList() if older
    }

    @Override
    public AddressDTO getAddressById(Long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", id));
        return modelMapper.map(address, AddressDTO.class);
    }

    @Override
    public List<AddressDTO> getUserAddresses(User user) {
        return user.getAddresses()
                .stream()
                .map(address -> modelMapper.map(address, AddressDTO.class))
                .toList(); // or Collectors.toList() if using Java <16
    }

    @Override
    public AddressDTO updateAddress(Long addressId, AddressDTO dto) {
        Address addressFromDb = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", addressId));

        // Update fields
        addressFromDb.setCity(dto.getCity());
        addressFromDb.setPinCode(dto.getPinCode());
        addressFromDb.setState(dto.getState());
        addressFromDb.setCountry(dto.getCountry());
        addressFromDb.setBuildingName(dto.getBuildingName());
        addressFromDb.setStreet(dto.getStreet());

        // Save updated address
        Address updatedAddress = addressRepository.save(addressFromDb);

        // Update user’s address list (bidirectional consistency)
        User user = addressFromDb.getUser();
        user.getAddresses().removeIf(a -> a.getAddressId().equals(addressId));
        user.getAddresses().add(updatedAddress);
        userRepository.save(user);

        // Return DTO
        return modelMapper.map(updatedAddress, AddressDTO.class);
    }

    @Override
    @Transactional
    public String deleteAddress(Long id) {
        Address addressFromDb = addressRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Address", "id", id));

        // Remove from user’s address list
        User user = addressFromDb.getUser();
        user.getAddresses().removeIf(a -> a.getAddressId().equals(id));
        userRepository.save(user);

        // Delete from repository
        addressRepository.delete(addressFromDb);

        return "Address successfully deleted with ID " + id;
    }


}
