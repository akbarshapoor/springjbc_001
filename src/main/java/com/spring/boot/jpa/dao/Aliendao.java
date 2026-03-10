package com.spring.boot.jpa.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.spring.boot.jpa.Alien;

public interface Aliendao extends JpaRepository<Alien, Integer>
{
	
	List<Alien> findByTech(String tech);
	List<Alien> findByIdGreaterThan(int id);
	
	@Query("from Alien where tech=?1 order by name")
	List<Alien> findByTechSorted(String tech);

}
