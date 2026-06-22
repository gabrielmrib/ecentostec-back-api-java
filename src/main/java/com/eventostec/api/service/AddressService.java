package com.eventostec.api.service;

import com.eventostec.api.domain.addrress.Address;
import com.eventostec.api.domain.event.Event;
import com.eventostec.api.domain.event.EventRequestDTO;
import com.eventostec.api.repositories.AddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AddressService {

    @Autowired
    private AddressRepository addressRepository;

    public Address createAddress(EventRequestDTO data, Event event){

        Address address = new Address();
        address.setCity(data.city());
        address.setUf(data.State());
        address.setEvent(event);

        this.addressRepository.save(address);
        return address;
    }


}
