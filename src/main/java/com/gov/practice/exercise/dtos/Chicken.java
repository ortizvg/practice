package com.gov.practice.exercise.dtos;

public class Chicken implements IAnimal {

	private final String name;
	
	public Chicken(String name) {
		this.name = name;
	}
	
	@Override
	public String name() {
		
		return name;
	}

	@Override
	public String doSound() {
		String sound = "pio, pio";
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
