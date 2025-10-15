package com.jspiders.project.data.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotel_contact_info")
@Data
public class HotelContactInfoEntity {
    @Id//Mark this as Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long hotelId;
//    @Column(name = "hotel_id")
//    @OneToOne
//    @JoinColumn(name = "hotel_id")
//    private HotelInfoEntity hotelInfoEntity;

    private String address;
    private String city;
    private String cityCode;
    private String country;
    private String countryCode;
    private String postalCode;
    private String stateCode;
    private String phones;
    private String email;
    private String fax;

}
