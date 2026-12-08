package com.gov.practice.exercise.dtos;

public record ChickenRecord(String name) implements Animal {

	@Override
	public String name() {
		// TODO Auto-generated method stub
		return name;
	}

	@Override
	public String doSound() {
		// TODO Auto-generated method stub
		return "Pio, Pio";
	}

}
