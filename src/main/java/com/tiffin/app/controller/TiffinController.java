package com.tiffin.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tiffin.app.model.Tiffin;
import com.tiffin.app.service.TiffinService;

@RestController
@RequestMapping("/api/tiffins")
public class TiffinController {

	@Autowired
	private TiffinService service;

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Tiffin> addTiffin(@RequestBody Tiffin tiffin) {
		return ResponseEntity.ok(service.addTiffin(tiffin));
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Tiffin> updateTiffin(@PathVariable Long id, @RequestBody Tiffin tiffin) {
		return ResponseEntity.ok(service.updateTiffin(id, tiffin));
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<String> deleteTiffin(@PathVariable Long id) {
		service.deleteTiffin(id);
		return ResponseEntity.ok("Deleted Successfully");
	}

	@GetMapping
	public ResponseEntity<List<Tiffin>> getAllTiffins() {
		return ResponseEntity.ok(service.getAllTiffins());
	}

	@GetMapping("/{id}")
	public ResponseEntity<Tiffin> getTiffinById(@PathVariable Long id) {
		return ResponseEntity.ok(service.getTiffinById(id));
	}
}
