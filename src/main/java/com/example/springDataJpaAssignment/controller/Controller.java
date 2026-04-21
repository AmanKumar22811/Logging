package com.example.springDataJpaAssignment.controller;

import com.example.springDataJpaAssignment.entities.Trainee;
import com.example.springDataJpaAssignment.service.TraineeService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/trainees")
public class Controller {

	private static final Logger logger = LoggerFactory.getLogger(Controller.class);

	@Autowired
	private TraineeService service;

	// 1 Insert
	@PostMapping
	public ResponseEntity<Trainee> addTrainee(@Valid @RequestBody Trainee trainee) {
		logger.info("Adding new trainee: {}", trainee);

		Trainee saved = service.saveTrainee(trainee);

		logger.info("Trainee added successfully with ID: {}", saved.getTraineeId());
		return new ResponseEntity<>(saved, HttpStatus.CREATED);
	}

	// 2 List All
	@GetMapping
	public ResponseEntity<List<Trainee>> getAll() {
		logger.info("Fetching all trainees");

		List<Trainee> list = service.getAllTrainees();

		if (list.isEmpty()) {
			logger.warn("No trainees found");
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}

		logger.info("Total trainees fetched: {}", list.size());
		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 3 Find by ID
	@GetMapping("/{id}")
	public ResponseEntity<Trainee> getById(@PathVariable int id) {
		logger.info("Fetching trainee with ID: {}", id);

		Trainee t = service.getTraineeById(id);

		if (t != null) {
			return new ResponseEntity<>(t, HttpStatus.OK);
		} else {
			logger.error("Trainee not found with ID: {}", id);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

	// 4 Find by Name
	@GetMapping("/byname")
	public ResponseEntity<List<Trainee>> getByName(@RequestParam("name") String name) {
		logger.info("Fetching trainees with name: {}", name);

		List<Trainee> list = service.getTraineeByName(name);

		if (list.isEmpty()) {
			logger.error("No trainees found with name: {}", name);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(list, HttpStatus.OK);
	}

	// 5 Update
	@PutMapping("/{id}")
	public ResponseEntity<Trainee> update(@PathVariable int id, @RequestBody Trainee trainee) {
		logger.info("Updating trainee with ID: {}", id);

		Trainee updated = service.updateTrainee(id, trainee);

		if (updated != null) {
			logger.info("Trainee updated successfully: {}", id);
			return new ResponseEntity<>(updated, HttpStatus.OK);
		} else {
			logger.error("Update failed. Trainee not found: {}", id);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}

	// 6 Delete
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable int id) {
		logger.info("Deleting trainee with ID: {}", id);

		Trainee existing = service.getTraineeById(id);

		if (existing != null) {
			service.deleteTrainee(id);
			logger.info("Trainee deleted successfully: {}", id);
			return new ResponseEntity<>("Deleted Successfully", HttpStatus.OK);
		} else {
			logger.error("Delete failed. Trainee not found: {}", id);
			return new ResponseEntity<>("Trainee Not Found", HttpStatus.NOT_FOUND);
		}
	}
}