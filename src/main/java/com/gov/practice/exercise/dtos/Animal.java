package com.gov.practice.exercise.dtos;

public sealed interface Animal permits DogRecord, CatRecord, ChickenRecord {
    String name();
    String doSound();

    default void describe() {
        System.out.println(name() + " dice: " + doSound());
    }
	
}

