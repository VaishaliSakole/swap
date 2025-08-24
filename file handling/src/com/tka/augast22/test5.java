package com.tka.augast22;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class test5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String path="C:\\Users\\aishw\\OneDrive\\Desktop\\filehandling\\db4.txt.txt";
 
 student s1=new student("vaishu","vaishu@gmil.com","vaishu@1234");
 FileOutputStream fo=null;
 ObjectOutputStream os=null;
 
 
 try {
	fo=new  FileOutputStream(path);
	try {
		os=new  ObjectOutputStream(fo);
	    os.writeObject(s1);
	    
	    System.out.println("writing is sucessfully----");
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
} catch (FileNotFoundException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
 finally {
	 if(fo !=null)
		 if(os !=null)
		try {
			fo.close();
			os.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

 }
	}
	

}
