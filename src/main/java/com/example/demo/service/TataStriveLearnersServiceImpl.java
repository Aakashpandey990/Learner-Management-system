package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.exception.IdNotFoundException;
import com.example.demo.exception.LearnerNotFoundException;
import com.example.demo.exception.NotCreateException;
import com.example.demo.exception.NotUpdateException;
import com.example.demo.model.TataStriveLearners;
import com.example.demo.repository.TataStriveLearnerRepository;

@Service
public class TataStriveLearnersServiceImpl implements TataStriveLearnersService {
	
	@Autowired
	TataStriveLearnerRepository tataStriveRepo;
	
	//constructor of repository interface
	public TataStriveLearnersServiceImpl(TataStriveLearnerRepository tataStriveRepo) {
		super();
		this.tataStriveRepo = tataStriveRepo;
	}

    //To create a learner details
	@Override
	public ResponseEntity<String> createLearner(TataStriveLearners tsl) throws NotCreateException , DataIntegrityViolationException{
		Optional<TataStriveLearners> save = tataStriveRepo.findById(tsl.getLearnerId());
	      if(save.isEmpty()) {
	    	  tataStriveRepo.save(tsl);
	    	  return new ResponseEntity<String>("Created Successfully", HttpStatus.CREATED);
	      }
	      else {
	    	  throw new NotCreateException("Learner already exists and cannot be created again with id ");
	      }
	}

	//To update data of an existing learner
	@Override
	public ResponseEntity<String> updateLearner(TataStriveLearners tsl) throws NotUpdateException {
		Optional<TataStriveLearners> update = tataStriveRepo.findById(tsl.getLearnerId());
		if(update.isPresent()) {
			tataStriveRepo.save(tsl);
	    	  return new ResponseEntity<String>("Updated Successfully", HttpStatus.CREATED);
		}
		
		else {
	    	  throw new NotUpdateException("Details can not be Updated");
	      }
		
	}

	//To delete a learner from database
	@Override
	public ResponseEntity<String> deleteLearner(Long learnerId) throws IdNotFoundException {
		Optional<TataStriveLearners> del = tataStriveRepo.findById(learnerId);
		if(del.isPresent()) {
			tataStriveRepo.deleteById(learnerId);
			return new ResponseEntity<String>("Successfully Deleted", HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("ID to be deleted not found");
		}
	}

	//To get a specific learner by id
	@Override
	public ResponseEntity<TataStriveLearners> getLearner(Long learnerId) throws LearnerNotFoundException {
		Optional<TataStriveLearners> get = tataStriveRepo.findById(learnerId);
		if(get.isPresent()) {
			return new ResponseEntity<TataStriveLearners>(HttpStatus.OK);
		}
		else {
			throw new LearnerNotFoundException("Learner Not Found by id " +learnerId);
		}
			
	}

	@Override
	public List<TataStriveLearners> getAllLearners() {
		
		return tataStriveRepo.findAll();
	}

}
