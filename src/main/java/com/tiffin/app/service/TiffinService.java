package com.tiffin.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tiffin.app.model.Tiffin;
import com.tiffin.app.repository.TiffinRepository;

@Service
public class TiffinService {

	@Autowired
	private TiffinRepository repository;

	public Tiffin addTiffin(Tiffin tiffin) {
		return repository.save(tiffin);
	}

	public List<Tiffin> getAllTiffins() {
		return repository.findAll();
	}

	public Tiffin getTiffinById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Tiffin not found"));
	}

	public Tiffin updateTiffin(Long id, Tiffin updated) {
		Tiffin existing = getTiffinById(id);
		existing.setName(updated.getName());
		existing.setDescription(updated.getDescription());
		existing.setPrice(updated.getPrice());
		existing.setType(updated.getType());
		existing.setAvailability(updated.getAvailability());
		return repository.save(existing);
	}

	public void deleteTiffin(Long id) {
		repository.deleteById(id);
	}
}
