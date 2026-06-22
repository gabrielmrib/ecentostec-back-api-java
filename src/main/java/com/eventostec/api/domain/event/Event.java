package com.eventostec.api.domain.event;

import com.eventostec.api.domain.addrress.Address;
import com.eventostec.api.service.AddressService;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.UUID;

@Table(name="event")
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Event {
    @Id
    @GeneratedValue
    private UUID id;

    private String title;
    private String description;
    private String eventUrl;
    private Boolean remote;
    private Date date;
    private String imgUrl;

    @OneToOne(mappedBy = "event", cascade =  CascadeType.ALL)
    private Address address;


}
