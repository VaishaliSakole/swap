package com.tka.augast22;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class test1 {

	public static void main(String[] args) throws ClassNotFoundException {
		// TODO Auto-generated method stub
String path= "C:\\Users\\aishw\\OneDrive\\Desktop\\filehandling\\db.txt.txt";
 FileInputStream fi =null;
 ObjectInputStream fio=null;
try {
 fi= new FileInputStream(path);
 System.out.println(" file openned successfully in reading mode");
fio=new  ObjectInputStream(fi);
    Object obj= fio.readObject();
    student s1=(student)obj;
    System.out.println(s1);
    
	}
catch(FileNotFoundException e) {
	e.printStackTrace();
} catch (IOException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
finally {
	
	if(fi !=null && fio !=null ) {
//	fo.close();
//	foo.close();
		 try {
		        if (fi != null) fi.close();
		        if (fio != null) fio.close();
		    } catch (IOException e) {
		        e.printStackTrace();
}
	}
}
	}
}
