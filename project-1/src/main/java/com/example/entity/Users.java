package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Users {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "id")
	    private int id;

	    @Column(name = "username", nullable = false)
	    private String username;

	    @Column(name = "email", nullable = false)
	    private String email;

	    @Column(name = "password" , length=10)
	    private String password;
	    
	    @ManyToOne
	    @JoinColumn(name = "role_id")  
	    private Role role;
	  

}
