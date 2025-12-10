package com.lab;

public class OriginalGoat extends Animal {
    public OriginalGoat(String nameOfAnimal, Integer numberOfLegs) {
        super(nameOfAnimal, numberOfLegs);
    }

    @Override
    public void isCow(){
        System.out.println("This is a cow and it is not as beautiful period");
    }

}
