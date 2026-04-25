package com.cus.Controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cus.Dao.CustomerEntity;
import com.cus.Dao.CustomerRepo;

@RestController
public class CustomerController {

	@Autowired
	private CustomerRepo customerRepo;
	
	@PostMapping("/Ram")
	public ResponseEntity<CustomerEntity> CreateCustomer (@RequestBody CustomerEntity entity){
		CustomerEntity customerEntity = customerRepo.save(entity);
		return new ResponseEntity<CustomerEntity>(customerEntity,HttpStatus.OK);
	}
	@GetMapping("/sita")
	public ResponseEntity<CustomerEntity> getCustomer(@RequestParam Integer Id){
		Optional<CustomerEntity> byId = customerRepo.findById(Id);	
		return new ResponseEntity<CustomerEntity>(byId.get(),HttpStatus.OK);	
	}
	public ResponseEntity<CustomerEntity> updateEntity(@RequestBody CustomerEntity entity,@RequestParam Integer Id){
		Optional<CustomerEntity> byId = customerRepo.findById(Id);
		return new ResponseEntity<CustomerEntity>( HttpStatus.OK);	
	}
	public void DeleteCustomer(Integer Id){
		customerRepo.deleteById(Id);
	}
}
