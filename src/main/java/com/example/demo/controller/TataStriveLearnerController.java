package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.IdNotFoundException;
import com.example.demo.exception.LearnerNotFoundException;
import com.example.demo.exception.NotCreateException;
import com.example.demo.exception.NotUpdateException;
import com.example.demo.model.TataStriveLearners;
import com.example.demo.service.TataStriveLearnersService;

@RestController
@RequestMapping("/tatastrivelearners")
public class TataStriveLearnerController {
	
	@Autowired
	TataStriveLearnersService tslService;

	//constructor of service interface
	public TataStriveLearnerController(TataStriveLearnersService tslService) {
		super();
		this.tslService = tslService;
	}
	
	//To get a Specific learners Details by id
	@GetMapping("/get{learnerId}")
	public ResponseEntity<TataStriveLearners> getTSLearnerDetailsById(@PathVariable Long learnerId) throws LearnerNotFoundException {
		return tslService.getLearner(learnerId);
	}
	
	//To create a learner
	@PostMapping
	public String createTSLearnerDetails(@RequestBody TataStriveLearners tataStriveLearners) throws NotCreateException {
		tslService.createLearner(tataStriveLearners);
		return "Learner Created Successfully!";
	}
	
	//To update a learners details
	@PutMapping
	public String updateTSLernersDeatils(@RequestBody TataStriveLearners tataStriveLearners) throws NotUpdateException {
		tslService.updateLearner(tataStriveLearners);
		return "Details of a learner updated successfully!";
	}
	
	//To delete a specific learner by id
	@DeleteMapping("/delete{learnerId}")
	public String deleteLearnersDetailsById(@PathVariable Long learnerId) throws IdNotFoundException {
		tslService.deleteLearner(learnerId);
		return "Learner is deleted successfully!";
	}
	
	//To get all learners object
	@GetMapping("/getAll")
	public List<TataStriveLearners> getAllLearners(){
		return tslService.getAllLearners();
	}

}
