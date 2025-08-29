package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "Learners_Info")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TataStriveLearners {
 
	@Id
//	@GeneratedValue(strategy  = GenerationType.AUTO)
	private Long learnerId;
	
	@Column(unique = true)
	private String learnerName;
	
	@Column(nullable = false)
	private String learnerAddress;
}
