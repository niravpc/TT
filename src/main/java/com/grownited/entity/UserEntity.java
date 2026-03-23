package com.grownited.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity // create table
@Table(name="users") // this will assign table name =>users
public class UserEntity {

	@Id // primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY) // auto increment
	private Integer userId;
	private String firstName;
	private String lastName;
	private String email;
	private String password;
	@Column(columnDefinition = "DATETIME(0)")
	private LocalDateTime createdAt;
	
	@Enumerated(EnumType.STRING)
	private Role role; // admin , project manager , developers
	
	private String gender;	
	private String contactNum;	
	private String profilePicURL;	
	private String otp;
	
	@Enumerated(EnumType.STRING)
	private Status status;	


	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	
	
	// -------------------
	// Formatted getters for display
	// -------------------

	// Returns only the date part of createdAt in dd-MM-yyyy format
	
	public String getCreatedAtDate() {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	    return createdAt.format(formatter);
	}

	// Returns date + time part of createdAt in dd-MM-yyyy HH:mm:ss format
	
	public String getCreatedAtDateTime() {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
	    return createdAt.format(formatter);
	}
	
	// -------------------
	// End
	// -------------------
	
	
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getContactNum() {
		return contactNum;
	}
	public void setContactNum(String contactNum) {
		this.contactNum = contactNum;
	}
	public String getProfilePicURL() {
		return profilePicURL;
	}
	public void setProfilePicURL(String profilePicURL) {
		this.profilePicURL = profilePicURL;
	}
	public String getOtp() {
		return otp;
	}
	public void setOtp(String otp) {
		this.otp = otp;
	}
	public Status getStatus() {
		return status;
	}
	public void setStatus(Status status) {
		this.status = status;
	}
	
	// -------------------
    // Nested Public Enums
    // -------------------

	public enum Role {
        ADMIN,
        PROJECT_MANAGER,
        DEVELOPER
    }
    
	 public enum Status {
	        ACTIVE,
	        INACTIVE
	    }
}
