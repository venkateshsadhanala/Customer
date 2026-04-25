package com.cus;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.cus.Dao.CustomerEntity;
import com.cus.Dao.CustomerRepo;
import com.cus.Service.CustomerService;

@Service
public class CustomerServiceImpl implements CustomerService {

	private CustomerRepo customerRepo;

	@Override
	public CustomerEntity CreateCustomer(CustomerEntity entity) {
		return customerRepo.save(entity);
	}

	@Override
	public CustomerEntity GetCustomer(Integer Id) {
		Optional<CustomerEntity> byId = customerRepo.findById(Id);
		CustomerEntity customerEntity = null;
		if (byId.isPresent()) {
			CustomerEntity customerentity = byId.get();
		}
		return customerEntity;
	}

	@Override
	public CustomerEntity UpdateCustomer(CustomerEntity entity, Integer id) {
		Optional<CustomerEntity> byId = customerRepo.findById(id);
		if (byId.isPresent()) {
			CustomerEntity customerEntity = byId.get();
			if (customerEntity.getCustomerName() != null && !(customerEntity.getCustomerName().isEmpty())) {
				customerEntity.setCustomerName(customerEntity.getCustomerName());
			}
			if (customerEntity.getCustomerAddress() != null && !(customerEntity.getCustomerAddress().isEmpty())) {
				customerEntity.setCustomerAddress(customerEntity.getCustomerAddress());
			}
			if (customerEntity.getCustomerEmail() != null && !(customerEntity.getCustomerEmail().isEmpty())) {
				customerEntity.setCustomerEmail(customerEntity.getCustomerEmail());
			}
			return customerRepo.save(customerEntity);
		}
		return customerRepo.save(null);
	}

	@Override
	public void DeleteCustomer(Integer Id) {
		customerRepo.deleteById(Id);
	}

}
