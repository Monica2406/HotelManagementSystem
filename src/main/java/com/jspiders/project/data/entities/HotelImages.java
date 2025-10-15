package com.jspiders.project.data.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hotel_images")
@Data
public class HotelImages {

        @Id//Mark this as Primary Key
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long hotel_id; // (FK)
        private String category;
        private String size;
        private String providerhref;
    }


