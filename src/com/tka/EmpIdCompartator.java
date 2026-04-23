package com.tka;

import java.util.Comparator;

public class EmpIdCompartator implements Comparator<Employee> {

	@Override
	public int compare(Employee o1, Employee o2) {
				return o1.getEmp_id() - o2.emp_id;
	}

}
