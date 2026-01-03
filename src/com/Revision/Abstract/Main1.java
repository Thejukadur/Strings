package com.Revision.Abstract;

public class Main1 {
	public static void main(String[] args) {
		FitnessTrainer yi = new YogaInstructor();
		FitnessTrainer wtc = new WeightTrainingCoach();
		wtc.conductSession();
		session(yi);
		session(wtc);
	}
	public static void session(FitnessTrainer ft) {
		ft.conductSession();
		ft.giveAdvice();
	}

}
