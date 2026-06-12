package com.sumit.Ecom.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    @Id
    private int prodId;
    private String prodName;
    private int price;
    private String description;
    private String category;
    private Date dreateDate;
    private String brand;
    private boolean available;
    private int qauntity;
    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;
    


    
}
