package com.productHub.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="refresh_tokens")
public class RefreshToken extends BaseEntity {
	
	 @Id
	 @GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;

	@Column(nullable=false,unique=true,length=500)
	private String token;
	
	@Column(nullable=false)
	private LocalDateTime expiryDate;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="user_id",nullable=false)
	private User user;
	
	@Column(nullable = false)
	private Boolean revoked;
	

	private LocalDateTime revokedAt;
	 
	 
	public String getToken() {
		return token;
	}
	
	public void setToken(String token) {
		this.token = token;
	}
	
	public LocalDateTime getExpiryDate() {
		return expiryDate;
	}
	
	public void setExpiryDate(LocalDateTime expiryDate) {
		this.expiryDate =expiryDate;
	}
	
	public User getUser() {
		return user;
	}
	
	public void setUser(User user) {
		this.user= user;
	}
	
	public Boolean getRevoked() {
	    return revoked;
	}

	public void setRevoked(Boolean revoked) {
	    this.revoked = revoked;
	}
	
	public LocalDateTime getRevokedAt() {
		return revokedAt;
	}
	
	public void setRevokedAt(LocalDateTime revokedAt) {
		this.revokedAt = revokedAt;
	}
}
