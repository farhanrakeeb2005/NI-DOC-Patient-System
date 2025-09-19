/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop_assignment;


/**
 *
 * @author trrfa
 */
public class Patient {
    private StringBuilder hospitalNo;
    private String forename;
    private String surename;
    private String type;  
    private String address;
    private String lastVisit;
    private Boolean fluJab;
    private Boolean covidJab;
    private double BMI;
    private int age;
    
    public Patient(StringBuilder hospitalNumber, String forename, String surname, String address, int age, String lastVisit, Boolean flueJab, Boolean CovidJab, double weight, double height) {
        this.hospitalNo = hospitalNumber;
        this.forename = forename;
        this.surename = surname;
        this.address = address;
        this.age = age;
        this.lastVisit = lastVisit;
        this.fluJab = flueJab;
        this.covidJab = CovidJab;
        this.BMI = calcBMI(weight, height);
        this.type = ageGroup(age);
     
    }
    
    
    public StringBuilder getHospitalNo(){
        return hospitalNo;
    }
    public String getForename(){
        return forename;
    }
    public String getSurename(){
        return surename;
    }
    public String getType(){
        return type;
    }
    public String getAddress(){
        return address;
    }
    public String getLastVisit(){
        return lastVisit;
    }
    public Boolean getFluJab(){
        return fluJab;
    }
    public Boolean getCovidJab(){
        return covidJab;
    }
    public Double getBMI(){
        return BMI;
    }
    public int getAge(){
        return age;
    }
    public void setForename(String firstname){
        forename=firstname;
    }
    public void setSurename(String lastname){
        surename=lastname;
    }
    public void setType(String agegroup){
        type = agegroup;
    }
    public void setAddress(String adres){
        address = adres;
    }
    public void setLastVisit(String lastDate){
        lastVisit = lastDate;
    }
    public void setFluJab(Boolean flu){
        fluJab = flu;
    }
    public void setCovidJab(Boolean covid){
        covidJab = covid;
    }
    public void setAge(int Age){
        age = Age;
    }
    public double calcBMI(double weight, double height){
        return weight / (height*height);
    }
    public String ageGroup(int age){
        if (age < 18) return "Child";
        if (age < 65) return "Adult";
        return "OAP"; 
    }
    
    public String getDetails(){
        String info = "Patient Details\n";
        info += "Hospital Number: " +hospitalNo;
        info += "\nForename: " +forename;
        info += "\nSurename: " +surename;
        info += "\nType: " +type;
        info += "\nAddress: " +address;
        info += "\nFlue Jab: " +fluJab;
        info += "\nCovid Jab: " +covidJab;
        info += "\nBMI: " + String.format("%.2f",BMI);
        info += "\nAge: " +age;
        info += "\nLast Visit: "+lastVisit;
        return info;
    }
    
}
