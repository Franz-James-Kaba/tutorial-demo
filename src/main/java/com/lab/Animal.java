package com.lab;

import org.w3c.dom.ls.LSOutput;

public abstract class Animal {
    public String nameOfAnimal;
    public Integer numberOfLegs;
    private Boolean canMakeSoup = true;
    public  String isNice =  " THis is very nice";


    public Animal(String nameOfAnimal, Integer numberOfLegs) {
        this.nameOfAnimal = nameOfAnimal;
        this.numberOfLegs = numberOfLegs;
    }

    public Boolean getCanMakeSoup() {
        return canMakeSoup;
    }

    @Override
    public String toString(){
        return "Animal { name of animal = '"+ nameOfAnimal+ "', number of legs = "+ numberOfLegs+"}";
    }

    public void showGoat(){
        System.out.println(" Merrrh");
    }
    public void showCow(){
        System.out.println("Muuuuh");
    }

    protected void isCow(){
        System.out.println(" This is a cow and it is a big beautiful cow.");

    }

}
