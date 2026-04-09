/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculateaverage;

/**
 *
 * @author Student
 */
public class CalculateAverage {

    public static void main(String[] args) {
        double dAverage = CalculateAverage (23,40,10);
        System.out.print("Average "+ dAverage );
    } 
    public static double CalculateAverage(int a,int b,int c){
        double dAverage = (a+b+c)/3;
        return dAverage;
       
    }
}
