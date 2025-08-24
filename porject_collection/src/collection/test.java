package collection;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;



public class test {
	
	
	public static void main(String[] args) {
		 
	
		// TODO Auto-generated method stub
      RCB c=new RCB("Virat",18,12345,"batter","RCB");
      RCB c1=new RCB("Phil Salt", 10, 1100, "Wicketkeeper", "RCB");
      RCB c2= new RCB("Rajat Patidar", 20, 900, "Batter", "RCB");
      RCB c3= new RCB("Liam Livingstone", 7, 800, "All-rounder", "RCB");
      RCB c4= new RCB("Krunal Pandya", 24, 1500, "All-rounder", "RCB");
      RCB c5= new RCB("Jitesh Sharma", 99, 700, "Wicketkeeper", "RCB");
      RCB c6= new RCB("Tim David", 21, 1000, "All-rounder", "RCB");
      RCB c7= new RCB("Romario Shepherd", 34, 400, "All-rounder", "RCB");
      RCB c8=  new RCB("Bhuvneshwar Kumar", 15, 900, "Bowler", "RCB");
      RCB c9= new RCB("Josh Hazlewood", 38, 500, "Bowler", "RCB");
      RCB c10=new RCB("Yash Dayal", 16, 200, "Bowler", "RCB");
      System.out.println("----------------------------------------------------------------------------------------------------------");
      
      ArrayList<RCB> arc=new ArrayList<>();
      arc.add(c);
      arc.add(c1);
      arc.add(c2);
      arc.add(c3);
      arc.add(c4);
      arc.add(c5);
      arc.add(c6);
      arc.add(c7);
      arc.add(c8);
      arc.add(c9);
      arc.add(c10);
    

      System.err.println("-----------------RCB-------------------------------------------------------------");
      System.out.println("------------------------------*Arraylist------------------------------------------------*"); 
      
      System.out.println("NAME"+"                   JR_NUMBER"+"                 RUNS"+"                    Spacialization"+"                  TEAM_NAME");
        
      for (RCB rcb : arc) {
		System.out.println(rcb.getName()+"                  "+rcb.getJr()+"                        "+rcb.getRuns()+"                   "+rcb.getSpacialization()+"                          "+rcb.getTeam_name());
		
	} 
      System.err.println("***************************************************************************************");
      System.err.println("PRINT THE NAME START WITH J");
      for (RCB rcb : arc) {
    
 
    	 
      if(rcb.getName().startsWith("J")) {
    	
    	 System.out.println(rcb.getName());
      
      }
      }
     
      System.err.println("***************************************************************************************");

    System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 700");
for (RCB rcb2 : arc) {
	if(rcb2.getRuns()>=700) {
  	  
  	  System.out.println(rcb2.getName());
    
 	
	}
}
System.err.println("***************************************************************************************");

	  System.err.println("PRINT THE NAME WHOSE THE BATTER");
	  for (RCB rcb3 : arc) {
		
		  if(rcb3.getSpacialization().equalsIgnoreCase("Batter")) {
		    	 
	    	  System.out.println(rcb3.getName());
		  }
	  }
	  System.err.println("***************************************************************************************");

	  System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 1000 AND ALL-ROUNDER");
	  for (RCB rcb4 : arc) {
		
		  if(rcb4.getSpacialization().equalsIgnoreCase("All-rounder")&&(rcb4.getRuns()>=700)){
	    	  System.out.println(rcb4.getName());
	    	  
	    	 
		  }}
	  System.err.println("***************************************************************************************");
System.err.println("PRINT THE NAME WOSE LAST CHARACTER IS A");
	  for (RCB rcb5 : arc) {
		    if (rcb5.getName().endsWith("a")) {
		        System.out.println(rcb5.getName());
		    }
	  }
      
      LinkedList<RCB>arc1=new LinkedList<>();
      arc1.add(c);
      arc1.add(c1);
      arc1.add(c2);
      arc1.add(c3);
      arc1.add(c4);
      arc1.add(c5);
      arc1.add(c6);
      arc1.add(c7);
      arc1.add(c8);
      arc1.add(c9);
      arc1.add(c10);
    
      System.err.println("----------------------RCB--------------------------");
      System.out.println("-------------------*Linkedlist-----------------------*");
      for (RCB rcb1 : arc) {
      	System.out.println(rcb1);
      }
      Vector<RCB>arc2=new Vector<>();
      arc2.add(c);
      arc2.add(c1);
      arc2.add(c2);
      arc2.add(c3);
      arc2.add(c4);
      arc2.add(c5);
      arc2.add(c6);
      arc2.add(c7);
      arc2.add(c8);
      arc2.add(c9);
      arc2.add(c10);
     
      System.err.println("-----------------------RCB---------------------");
      System.out.println("----------------------*vector------------------*");
      for (RCB rcb2 : arc2) {
      	System.out.println(rcb2);
      }

      

 
     
       CSK s1= new CSK("Ruturaj Gaikwad (c)", 31, 1800, "Batter", "CSK");
       CSK s2 =new CSK("Devon Conway", 88, 924, "Batter", "CSK");
       CSK s3= new CSK("Shivam Dube", 70, 1250, "All-rounder", "CSK");
       CSK s4= new CSK("MS Dhoni (wk)", 7, 5082, "Wicketkeeper", "CSK");
       CSK s5= new CSK("Moeen Ali", 18, 1030, "All-rounder", "CSK");
       CSK s6= new CSK("Ravindra Jadeja", 8, 2692, "All-rounder", "CSK");
       CSK s7= new CSK("Sameer Rizvi", 99, 250, "Batter", "CSK");
       CSK s8= new CSK("Deepak Chahar", 90, 286, "Bowler", "CSK");
       CSK s9= new CSK("Matheesa Pathirana", 19, 150, "Bowler", "CSK");
       CSK s10=new CSK("Tushar Deshpande", 6, 100, "Bowler", "CSK");
       CSK s11=new CSK("Mustafizur Rahman", 90, 112, "Bowler", "CSK");
       System.out.println("---------------------------------------------------------------------");

       ArrayList<CSK>ar=new ArrayList<>();
   	ar.add(s1);
   	ar.add(s2);
   	ar.add(s3);
   	ar.add(s4);
   	ar.add(s5);
   	ar.add(s6);
   	ar.add(s7);
   	ar.add(s8);
   	ar.add(s9);
   	ar.add(s10);
   	ar.add(s11);
   	System.err.println("***************************CSK***************");
   	System.out.println("**********************Arraylist*************************");
    System.out.println("NAME"+"                   JR_NUMBER"+"                 RUNS"+"                    Spacialization"+"                  TEAM_NAME");

   	for (CSK csk : ar) {
		System.out.println(csk.getName()+"                  "+csk.getJr()+"                        "+csk.getRuns()+"                   "+csk.getSpacialization()+"                          "+csk.getTeam_name());
   	}
	  System.err.println("***************************************************************************************");
	  System.err.println("PRINT THE NAME START WITH M");
      for (CSK csk : ar) {
    
 
    	 
      if(csk.getName().startsWith("M")) {
    	
    	 System.out.println(csk.getName());
      
      }
      }
      System.err.println("***************************************************************************************");

      System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 700");
  for (CSK csk2 : ar) {
  	if(csk2.getRuns()>=700) {
    	  
    	  System.out.println(csk2.getName());
      
   	
  	}
  }
  System.err.println("***************************************************************************************");

  	  System.err.println("PRINT THE NAME WHOSE THE BATTER");
  	  for (CSK csk3 : ar) {
  		
  		  if(csk3.getSpacialization().equalsIgnoreCase("Batter")) {
  		    	 
  	    	  System.out.println(csk3.getName());
  		  }
  	  }
  	  System.err.println("***************************************************************************************");

  	  System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 1000 AND ALL-ROUNDER");
  	  for (CSK csk4 : ar) {
  		
  		  if(csk4.getSpacialization().equalsIgnoreCase("All-rounder")&&(csk4.getRuns()>=700)){
  	    	  System.out.println(csk4.getName());
  	    	  
  	    	 
  		  }}
  	  System.err.println("***************************************************************************************");
  System.err.println("PRINT THE NAME WOSE LAST CHARACTER IS A");
  	  for (CSK csk5 : ar) {
  		    if (csk5.getName().endsWith("a")) {
  		        System.out.println(csk5.getName());
  		    }
  	  }
   	LinkedList<CSK>ar1=new LinkedList<>();
   	ar1.add(s1);
   	ar1.add(s2);
   	ar1.add(s3);
   	ar1.add(s4);
   	ar1.add(s5);
   	ar1.add(s6);
   	ar1.add(s6);
   	ar1.add(s7);
   	ar1.add(s8);
   	ar1.add(s9);
   	ar1.add(s10);
   	ar1.add(s11);
   	System.err.println("***********************CSK*************************");
   	System.out.println("********************Linkedlist*********************");
   	for (CSK csk : ar1) {
   		System.out.println(csk);
   	}
   	Vector<CSK>ar2=new Vector<>();
   	ar2.add(s1);
   	ar2.add(s2);
   	ar2.add(s2);
   	ar2.add(s3);
   	ar2.add(s4);
   	ar2.add(s5);
   	ar2.add(s6);
   	ar2.add(s7);
   	ar2.add(s8);
   	ar2.add(s9);
   	ar2.add(s10);
   	ar2.add(s11);
   	System.err.println("***********************CSK********************");
   	System.out.println("**********************vector***************************");
   	for (CSK csk : ar2) {
   		System.out.println(csk);
   	}
   	

       
      LSG L1= new LSG("KL Rahul (c)", 1, 4217, "Batter", "LSG");
      LSG L2= new LSG("Quinton de Kock", 12, 2764, "Wicketkeeper", "LSG");
      LSG L3=  new LSG("Deepak Hooda", 5, 1236, "All-rounder", "LSG");
      LSG L4=  new LSG("Marcus Stoinis", 17, 1471, "All-rounder", "LSG");
      LSG L5= new LSG("Nicholas Pooran", 29, 1270, "Wicketkeeper", "LSG");
      LSG L6= new LSG("Ayush Badoni", 11, 399, "Batter", "LSG");
      LSG L7= new LSG("Krunal Pandya", 24, 1517, "All-rounder", "LSG");
      LSG L8=new LSG("Ravi Bishnoi", 56, 78, "Bowler", "LSG");
      LSG L9=new LSG("Ravi Bishnoi", 56, 78, "Bowler", "LSG");
      LSG L10= new LSG("Mohsin Khan", 99, 45, "Bowler", "LSG");
      LSG L11=  new LSG("Yash Thakur", 23, 12, "Bowler", "LSG");
          
      ArrayList<LSG>ls=new ArrayList<>();
      ls.add(L1);
      ls.add(L2);
      ls.add(L3);
      ls.add(L4);
      ls.add(L5);
      ls.add(L6);
      ls.add(L7);
      ls.add(L8);
      ls.add(L9);
      ls.add(L10);
      ls.add(L11);

      System.err.println("----------------------LSG----------------------------");
      System.out.println("------------------------*Arraylist----------------*");
      System.out.println("NAME"+"                   JR_NUMBER"+"                 RUNS"+"                    Spacialization"+"                  TEAM_NAME");

  	for (LSG lsg : ls) {
		System.out.println(lsg.getName()+"                  "+lsg.getJr()+"                        "+lsg.getRuns()+"                   "+lsg.getSpacialization()+"                          "+lsg.getTeam_name());
   	}
      System.err.println("***************************************************************************************");
	  System.err.println("PRINT THE NAME START WITH M");
	  for (LSG lsg: ls) {
		    
		  
	    	 
	      if(lsg.getName().startsWith("M")) {
	    	
	    	 System.out.println(lsg.getName());
	      
	      }
	      }
	 
    System.err.println("***************************************************************************************");

    System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 700");
for (LSG lsg2 : ls) {
	if(lsg2.getRuns()>=700) {
  	  
  	  System.out.println(lsg2.getName());
    
 	
	}
}
System.err.println("***************************************************************************************");

  System.err.println("PRINT THE NAME WHOSE THE BATTER");
  for (LSG lsg3 : ls) {
	
	  if(lsg3.getSpacialization().equalsIgnoreCase("Batter")) {
	    	 
    	  System.out.println(lsg3.getName());
	  }
  }
  System.err.println("***************************************************************************************");

  System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 1000 AND ALL-ROUNDER");
  for (LSG lsg4 : ls) {
	
	  if(lsg4.getSpacialization().equalsIgnoreCase("All-rounder")&&(lsg4.getRuns()>=700)){
    	  System.out.println(lsg4.getName());
    	  
    	 
	  }}
  System.err.println("***************************************************************************************");
System.err.println("PRINT THE NAME WOSE LAST CHARACTER IS A");
  for (LSG lsg5 : ls) {
	    if (lsg5.getName().endsWith("a")) {
	        System.out.println(lsg5.getName());
	    }
  }
	  
      
      LinkedList<LSG>lsg1=new LinkedList<>();
      lsg1.add(L1);
      lsg1.add(L2);
      lsg1.add(L3);
      lsg1.add(L4);
      lsg1.add(L5);
      lsg1.add(L6);
      lsg1.add(L7);
      lsg1.add(L8);
      lsg1.add(L10);
      lsg1.add(L11);
      System.err.println("-------------------*LSG---------------------------*");
      System.out.println("-------------------*Linkedlist-----------------------*");
      for (LSG lsg2 : lsg1) {
      	System.out.println(lsg2);
      }
      Vector<LSG>lsg2=new Vector<>();
      lsg2.add(L1);
      lsg2.add(L2);
      lsg2.add(L3);
      lsg2.add(L4);
      lsg2.add(L5);
      lsg2.add(L6);
      lsg2.add(L7);
      lsg2.add(L8);
      lsg2.add(L10);
      lsg2.add(L11);
      System.err.println("----------------------LSG------------------");
      System.out.println("----------------------*vector------------------*");
      for (LSG lsg3 : lsg2) {
      	System.out.println(lsg3);
      	
      }
          
      
      
     GT G1= new GT("Shubman Gill", 77, 2500, "Batsman", "Gujarat Titans");
     GT G2 = new GT("Wriddhiman Saha", 8, 1500, "Wicketkeeper", "Gujarat Titans");
     GT G3 = new GT("Sai Sudharsan", 23, 900, "Batsman", "Gujarat Titans");
     GT G4 = new GT("David Miller", 10, 2400, "Batsman", "Gujarat Titans");
     GT G5 = new GT("Rahul Tewatia", 14, 1200, "All-rounder", "Gujarat Titans");
     GT G6 = new GT("Rashid Khan", 19, 550, "All-rounder", "Gujarat Titans");
     GT G7 = new GT("Mohammed Shami", 11, 150, "Bowler", "Gujarat Titans");
     GT G8= new GT("Noor Ahmad", 21, 50, "Bowler", "Gujarat Titans");
     GT G9 = new GT("Alzarri Joseph", 25, 80, "Bowler", "Gujarat Titans");
     GT G10 = new GT("Vijay Shankar", 29, 900, "All-rounder", "Gujarat Titans");
     GT G11 = new GT("Joshua Little", 34, 40, "Bowler", "Gujarat Titans");

     
     
     ArrayList<GT>gt=new ArrayList<>();
    gt.add(G1);
    gt.add(G2);
    gt.add(G3);
    gt.add(G4);
    gt.add(G5);
    gt.add(G6);
    gt.add(G7);
    gt.add(G8);
    gt.add(G9);
    gt.add(G10);
    gt.add(G11);
    
     

     System.err.println("----------------------GT----------------------------");
     System.out.println("------------------------*Arraylist----------------*");
     System.out.println("NAME"+"                   JR_NUMBER"+"                 RUNS"+"                    Spacialization"+"                  TEAM_NAME");

    for (GT gt2 : gt) {
		System.out.println(gt2.getName()+"                  "+gt2.getJr()+"                        "+gt2.getRuns()+"                   "+gt2.getSpacialization()+"                          "+gt2.getTeam_name());
		
	}
    System.err.println("***************************************************************************************");
	  System.err.println("PRINT THE NAME START WITH M");
	  for (GT gt3: gt) {
		    
		  
	    	 
	      if(gt3.getName().startsWith("M")) {
	    	
	    	 System.out.println(gt3.getName());
	      
	      }
	  }
		 
	    System.err.println("***************************************************************************************");

	    System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 700");
	for (GT gt4 : gt) {
		if(gt4.getRuns()>=700) {
	  	  
	  	  System.out.println(gt4.getName());
	    
	 	
		}
	}
		System.err.println("***************************************************************************************");

		  System.err.println("PRINT THE NAME WHOSE THE BATTER");
		  for (GT gt5 : gt) {
			
			  if(gt5.getSpacialization().equalsIgnoreCase("Batsman")) {
			    	 
		    	  System.out.println(gt5.getName());
			  }
		  }
		  System.err.println("***************************************************************************************");

		  System.err.println("PRINT THE NAME WHOSE RUNS GREATER THEN 700 AND ALL-ROUNDER");
		  for (GT gt6 : gt) {
			
			  if(gt6.getSpacialization().equalsIgnoreCase("All-rounder")&&(gt6.getRuns()>=700)){
		    	  System.out.println(gt6.getName());
		    	  
		    	 
			  }}
		  System.err.println("***************************************************************************************");
		System.err.println("PRINT THE NAME WOSE LAST CHARACTER IS R");
		  for (GT gt9 : gt) {
			    if (gt9.getName().endsWith("r")) {
			        System.out.println(gt9.getName());
			    }
		  }
	
	      
     LinkedList<GT>gt1=new LinkedList<>();
     gt1.add(G1);
     gt1.add(G2);
     gt1.add(G3);
     gt1.add(G4);
     gt1.add(G5);
     gt1.add(G6);
     gt1.add(G7);
     gt1.add(G8);
     gt1.add(G9);
     gt1.add(G10);
     gt1.add(G11);
     
     System.err.println("-------------------*GT--------------------------*");
     System.out.println("-------------------*Linkedlist-----------------------*");
    for (GT gt2 : gt1) {
    	System.out.println(gt2);
		
	}
     Vector<GT>gt2=new Vector<>();
     gt2.add(G1);
     gt2.add(G2);
     gt2.add(G3);
     gt2.add(G4);
     gt2.add(G5);
     gt2.add(G6);
     gt2.add(G7);
     gt2.add(G8);
     gt2.add(G9);
     gt2.add(G10);
     gt2.add(G11);
     
     System.err.println("----------------------GT-----------------");
     System.out.println("----------------------*vector------------------*");
     for (GT gt3 : gt2) {

 		System.out.println(gt3);
		
	}
     
	}
}

