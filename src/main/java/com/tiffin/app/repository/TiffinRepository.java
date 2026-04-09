package com.tiffin.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tiffin.app.model.Tiffin;

public interface TiffinRepository extends JpaRepository<Tiffin,Long> {

}
