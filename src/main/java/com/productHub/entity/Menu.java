package com.productHub.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="menus")
@Getter
@Setter
public class Menu extends BaseEntity{

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false, unique=true)
	private String name;
	
	private String icon;
	
	@Column(nullable=false)
	private Boolean active = true;
	
	@OneToMany(
	        mappedBy = "menu",
	        cascade = CascadeType.ALL,
	        orphanRemoval = true)
	private List<SubMenu> subMenus = new ArrayList<>();
	

}
