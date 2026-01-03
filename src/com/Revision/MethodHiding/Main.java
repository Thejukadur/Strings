package com.Revision.MethodHiding;

public class Main {
	public static void main(String[] args) {
		Person person = new Person();
		person.work();
		Employee employee = new Employee();
		employee.work();
		Manger m= new Manger();
		m.work();
		Person p = employee;
		p.work();
		
	}

}
