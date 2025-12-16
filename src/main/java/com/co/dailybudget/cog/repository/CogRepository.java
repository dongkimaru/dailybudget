package com.co.dailybudget.cog.repository;

import com.co.dailybudget.cog.entity.Cog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface CogRepository extends JpaRepository<Cog, Integer> {
}
