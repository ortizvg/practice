package com.gov.practice.exercise;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.gov.practice.exercise.dtos.Animal;
import com.gov.practice.exercise.dtos.Cat;
import com.gov.practice.exercise.dtos.Chicken;
import com.gov.practice.exercise.dtos.Dog;
import com.gov.practice.exercise.dtos.DogRecord;
import com.gov.practice.exercise.dtos.CatRecord;
import com.gov.practice.exercise.dtos.IAnimal;
import com.gov.practice.exercise.dtos.ChickenRecord;

@SpringBootApplication
public class ExerciseApplication {

	public static void main(String[] args) {
		SpringApplication.run(ExerciseApplication.class, args);
		runDtos();
		runRecord();
	}

	private static void runDtos() {
		List<IAnimal> animals = Arrays.asList(
				new Dog("Firualis"),
				new Cat("Michi"),
				new Chicken("Chicken little")
				);
		for (IAnimal iAnimal : animals) {
			iAnimal.describeAnimal();
		}
		
	}

	private static void runRecord() {
		var animals = List.<Animal>of(
		        new DogRecord("Firulais Record"),
		        new CatRecord("Michi Record"),
		        new ChickenRecord("Chicken little Record")
				);
		
		for (var animal : animals) {
			animal.describe();
			
	        String actividad = switch (animal) {
            case DogRecord p -> p.name() + " sale a pasear.";
            case CatRecord c  -> c.name() + " duerme al sol.";
            case ChickenRecord ch  -> ch.name() + " pasta en el campo.";
        };
        System.out.println("  -> " + actividad);
		}
		
	}

}
