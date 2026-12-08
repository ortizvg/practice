package com.gov.practice.exercise.dtos;

public class Cat implements IAnimal {
	
	private final String name;
	
	public Cat(String name) {
		this.name = name;
	}

	@Override
	public String name() {
		
		return name;
	}

	@Override
	public String doSound() {
		String sound = "miau, miau";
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
