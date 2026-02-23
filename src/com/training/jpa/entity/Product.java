package com.training.jpa.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
@Data
@Entity
public class Product {

@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
@Column(name="prod_id")
private long prodId;
@Column(nullable=false)
private String prodName;
private String prodDesc;
private double price;
private LocalDateTime createdAt;
	
	
	
}
