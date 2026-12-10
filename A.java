package com.tka.file_task_1;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class A {

	//create Country and Flower Directory and Files
	public void fileFolderDirectoryCreation() {
		File file=new File("D:\\Siddhesh\\Country");
		file.mkdirs();
		System.out.println("Country Folder Created...");
		File countryFile1=new File(file.toString()+"\\India.txt");
		File countryFile2=new File(file.toString()+"\\Japan.txt");
		File countryFile3=new File(file.toString()+"\\USA.txt");
		File file2=new File("D:\\Siddhesh\\Flower");
		file2.mkdir();
		File flowerFile1=new File(file2.toString()+"\\Lotus.txt");
		File flowerFile2=new File(file2.toString()+"\\Lilly.txt");
		File flowerFile3=new File(file2.toString()+"\\Rose.txt");
		try {
			countryFile1.createNewFile();
			countryFile2.createNewFile();
			countryFile3.createNewFile();
			System.out.println("Country File Created...");
			flowerFile1.createNewFile();
			flowerFile2.createNewFile();
			flowerFile3.createNewFile();
			System.out.println("Flowers File Created...");
		} catch(IOException e) {
			System.out.println(e);
		}
	}
	
	//write data into file
	public void writeDataIntoCountryAndFlower() {
		String directory1="D:\\Siddhesh\\Country\\";
		String fileName1="India.txt";
		File file1=new File(directory1+fileName1);
		String fileName2="Japan.txt";
		File file2=new File(directory1+fileName2);
		String fileName3="USA.txt";
		File file3=new File(directory1+fileName3);
		
		String directory2="D:\\Siddhesh\\Flower\\";
		String fileName4="Lilly.txt";
		File file4=new File(directory2+fileName4);
		String fileName5="Lotus.txt";
		File file5=new File(directory2+fileName5);
		String fileName6="Rose.txt";
		File file6=new File(directory2+fileName6);
		try {
			//India Country
			FileWriter fileWriter1=new FileWriter(file1,true);
			BufferedWriter bufferedWriter1=new BufferedWriter(fileWriter1);
			bufferedWriter1.write("India Capital: New Delhi");
			bufferedWriter1.newLine();
			bufferedWriter1.write("Currency: Indian Rupees");
			bufferedWriter1.newLine();
			bufferedWriter1.write("Official Language: Hindi, English");
			bufferedWriter1.flush();
			bufferedWriter1.close();
			
			//Japan Country
			FileWriter fileWriter2=new FileWriter(file2,true);
			BufferedWriter bufferedWriter2=new BufferedWriter(fileWriter2);
			bufferedWriter2.write("Japan Capital: Tokyo");
			bufferedWriter2.newLine();
			bufferedWriter2.write("Currency: Japanese Yen");
			bufferedWriter2.newLine();
			bufferedWriter2.write("Official Language: Japanese");
			bufferedWriter2.flush();
			bufferedWriter2.close();
			
			//USA Country
			FileWriter fileWriter3=new FileWriter(file3,true);
			BufferedWriter bufferedWriter3=new BufferedWriter(fileWriter3);
			bufferedWriter3.write("USA Capital: Washington, D.C");
			bufferedWriter3.newLine();
			bufferedWriter3.write("Currency: US Dollar");
			bufferedWriter3.newLine();
			bufferedWriter3.write("Official Language: English");
			bufferedWriter3.flush();
			bufferedWriter3.close();
			
			//Lilly Flower
			FileWriter fileWriter4=new FileWriter(file4,true);
			BufferedWriter bufferedWriter4=new BufferedWriter(fileWriter4);
			bufferedWriter4.write("Colour: White");
			bufferedWriter4.flush();
			bufferedWriter4.close();
			
			//Lotus Flower
			FileWriter fileWriter5=new FileWriter(file5,true);
			BufferedWriter bufferedWriter5=new BufferedWriter(fileWriter5);
			bufferedWriter5.write("Colour: Pink");
			bufferedWriter5.flush();
			bufferedWriter5.close();
			
			//Rose Flower
			FileWriter fileWriter6=new FileWriter(file6,true);
			BufferedWriter bufferedWriter6=new BufferedWriter(fileWriter6);
			bufferedWriter6.write("Colour: Red");
			bufferedWriter6.flush();
			bufferedWriter6.close();
			System.out.println("All Country and Flower Data Written Successfully...");
		} catch(IOException e) {
			System.out.println(e);
		}
	}
	
	
	//create Result Directory and myFlower files inside it
	public void createResultDirectory() {
		File file=new File("D:\\Result");
		file.mkdirs();
		System.out.println("Folder Created");
		File file2=new File(file.toString()+"\\myFlower.txt");
		try {
			file2.createNewFile();
			System.out.println("File Created...");
		} catch(IOException e) {
			System.out.println(e);
		}
	}
	
	//copy India.txt file from Siddhesh and paste in Result
	public void copyFileFromOneDirectoryToOther() {
		String source = "D:\\Siddhesh\\Country\\India.txt";
	    String destination = "D:\\Result\\India.txt";

	    File directory = new File("D:\\Result");
	    directory.mkdirs();

	    Path sourcePath = Paths.get(source);
	    Path destinationPath = Paths.get(destination);
	    try {
	        Files.copy(sourcePath, destinationPath,
	                StandardCopyOption.REPLACE_EXISTING);
	        System.out.println("File Copied Successfully...");
	    } catch (IOException e) {
	        System.out.println(e);
	    }
	}
	
	//copy Rose Data Into MyFlower
	public void copyRoseDataIntoMyFlower() {
	    String source = "D:\\Siddhesh\\Flower\\Rose.txt";
	    String destination = "D:\\Result\\MyFlower.txt";

	    File directory = new File("D:\\Result");
	    directory.mkdirs();

	    Path sourcePath = Paths.get(source);
	    Path destinationPath = Paths.get(destination);
	    try {
	        Files.copy(sourcePath, destinationPath,
	                StandardCopyOption.REPLACE_EXISTING);
	        System.out.println("Rose Data Copied Into MyFlower.txt");
	    } catch (IOException e) {
	        System.out.println(e);
	    }
	}
	
	//move USA file from Country to Result
	public void moveFileFromOneDirectoryToOther() {
	    String source = "D:\\Siddhesh\\Country\\USA.txt";
	    String destination = "D:\\Result\\USA.txt";

	    File directory = new File("D:\\Result");
	    directory.mkdirs();

	    Path sourcePath = Paths.get(source);
	    Path destinationPath = Paths.get(destination);
	    try {
	        Files.move(sourcePath, destinationPath,
	                StandardCopyOption.REPLACE_EXISTING);
	        System.out.println("USA File Moved Successfully...");
	    } catch (IOException e) {
	        System.out.println(e);
	    }
	}
}
