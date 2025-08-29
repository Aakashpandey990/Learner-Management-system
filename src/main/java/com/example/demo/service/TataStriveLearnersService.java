package com.example.demo.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.exception.IdNotFoundException;
import com.example.demo.exception.LearnerNotFoundException;
import com.example.demo.exception.NotCreateException;
import com.example.demo.exception.NotUpdateException;
import com.example.demo.model.TataStriveLearners;

@Service

public interface TataStriveLearnersService {

	public ResponseEntity<String> createLearner(TataStriveLearners tsl)
			throws NotCreateException, DataIntegrityViolationException;

	public ResponseEntity<String> updateLearner(TataStriveLearners tsl) throws NotUpdateException;

	public ResponseEntity<String> deleteLearner(Long learnerId) throws IdNotFoundException;

	public ResponseEntity<TataStriveLearners> getLearner(Long learnerId) throws LearnerNotFoundException;

	public List<TataStriveLearners> getAllLearners();
}
