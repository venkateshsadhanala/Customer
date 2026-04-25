package com.cus.Service;

import com.cus.Dao.CustomerEntity;

public interface CustomerService {

	public CustomerEntity CreateCustomer(CustomerEntity entity);
	
	public CustomerEntity GetCustomer(Integer Id);
	
	public CustomerEntity UpdateCustomer(CustomerEntity entity, Integer id);
	
	public void DeleteCustomer(Integer Id);
}
