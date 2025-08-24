package com.tka.aug8;

public class pattern2 {
 public void pattern(int n) {
     for (int i = n; i >= 1; i--) {

         for (int j = 1; j < i; j++) {
             System.out.print(" ");
         }

         for (int j = 0; j <= n - i; j++) {
             System.out.print("*");
         }

         System.out.println();
     
     }}
 }

