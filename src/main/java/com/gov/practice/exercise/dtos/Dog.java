package com.gov.practice.exercise.dtos;

public class Dog implements IAnimal {

	private final String name;
	
	public Dog(String name) {
		this.name = name;
	}

	@Override
	public String name() {
		return name;
	}

	@Override
	public String doSound() {
		String sound = "guau, guau";
		return sound;
	}

	@Override
	public String eat() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public String getName() {
		return name;
	}

}
