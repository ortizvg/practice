package com.gov.practice.exercise.dtos;

public record DogRecord(String name) implements Animal {

	@Override
	public String name() {
		// TODO Auto-generated method stub
		return name;
	}

	@Override
	public String doSound() {
		// TODO Auto-generated method stub
		return "Guau, Guau";
	}

}
