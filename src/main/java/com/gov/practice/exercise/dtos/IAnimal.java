package com.gov.practice.exercise.dtos;

public interface IAnimal {

	String name();
	String doSound();
	String eat();
	
    default void describeAnimal() {
        System.out.println(name() + " dice: " + doSound());
    }
}
