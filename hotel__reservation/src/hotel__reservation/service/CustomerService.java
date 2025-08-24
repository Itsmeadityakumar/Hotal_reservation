package hotel__reservation.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

import hotel__reservation.model.Customer;


public class CustomerService {
	
	private static final CustomerService INST = new CustomerService();
	private final Map<String, Customer> custdir=new LinkedHashMap<String, Customer>();
	private CustomerService() {
	}
	public static CustomerService getins() {
		return INST ;
	}
	
	 public void addCustomer(String email, String foreName, String familyName) {
	        Customer c = new Customer(foreName, familyName, email);
	        custdir.put(c.getEmail().toLowerCase(), c);
	    }
	
	 public Customer getCustomer(String email) {
	        if (email == null) return null;
	        return custdir.get(email.toLowerCase());
	    }
	 public Collection<Customer> getAllCustomers() {
	        return new ArrayList<>(custdir.values());
	    }

}
