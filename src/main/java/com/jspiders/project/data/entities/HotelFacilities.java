package com.jspiders.project.data.entities;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotel_facilities ")
@Data
public class HotelFacilities {
    @Id//Mark this as Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Column(name = "hotel_id")
    private  Long hotel_id; //(FK)
    private  String facilityname;
    private  String facilityid;
    private  String groupname;
    private  String groupid;
}
