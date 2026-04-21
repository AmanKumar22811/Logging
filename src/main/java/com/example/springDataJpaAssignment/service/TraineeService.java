package com.example.springDataJpaAssignment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springDataJpaAssignment.entities.Trainee;
import com.example.springDataJpaAssignment.repositories.ITraineJpaRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Service
public class TraineeService {

	private static final Logger logger = LoggerFactory.getLogger(TraineeService.class);

	@Autowired
	private ITraineJpaRepository repository;

	public Trainee saveTrainee(Trainee trainee) {
		logger.info("Saving trainee to DB");
		return repository.save(trainee);
	}

	public List<Trainee> getAllTrainees() {
		logger.info("Fetching all trainees from DB");
		return repository.findAll();
	}

	public Trainee getTraineeById(int id) {
		logger.info("Fetching trainee by ID: {}", id);
		Optional<Trainee> t = repository.findById(id);

		if (t.isEmpty()) {
			logger.warn("Trainee not found in DB with ID: {}", id);
		}

		return t.orElse(null);
	}

	public List<Trainee> getTraineeByName(String name) {
		logger.info("Fetching trainees by name: {}", name);
		return repository.findBytarineeName(name);
	}

	public void deleteTrainee(int id) {
		logger.info("Deleting trainee from DB with ID: {}", id);

		Optional<Trainee> t = repository.findById(id);

		if (t.isPresent()) {
			repository.deleteById(id);
			logger.info("Trainee deleted from DB: {}", id);
		} else {
			logger.error("Delete failed. Trainee not found in DB: {}", id);
		}
	}

	public Trainee updateTrainee(int id, Trainee newData) {
		logger.info("Updating trainee in DB with ID: {}", id);

		return repository.findById(id).map(t -> {
			t.setTarineeName(newData.getTarineeName());
			t.setDomain(newData.getDomain());
			t.setLocation(newData.getLocation());

			logger.info("Trainee updated successfully in DB: {}", id);
			return repository.save(t);

		}).orElseGet(() -> {
			logger.error("Update failed. Trainee not found in DB: {}", id);
			return null;
		});
	}
}