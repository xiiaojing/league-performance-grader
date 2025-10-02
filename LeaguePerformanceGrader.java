
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.IOException;

public class LeaguePerformanceGrader {
	public static void printArrayList(ArrayList<Champion> list) {
		String champion;
		double matchup;
		double numGrade;
		String letterGrade;
		for (int i = 0; i < list.size(); ++i) {
			champion = list.get(i).getYourChampionName();
	    	matchup = list.get(i).getYourChampionDifficulty() / list.get(i).getEnemyChampionDifficulty();
	    	numGrade = matchup * list.get(i).calculateKDA();
	    	  
	    	if (numGrade <= 1) {
	    		letterGrade = "D";
	    	}
	    	else if (numGrade <= 2) {
	    		letterGrade = "C";
	    	}
	    	else if (numGrade <= 5) {
	    		letterGrade = "B";
	    	}
	    	else if (numGrade <= 10) {
	    		letterGrade = "A";
	    	}
	    	else {
	    		letterGrade = "S";
	    	}
	    	
	        System.out.print(champion + " performance grade is: " + letterGrade);
	        System.out.println();
		}
	}

	
    public static void main(String[] args) throws IOException {
    	Scanner scnr = new Scanner(System.in);
	    System.out.println("Please insert text file name:");
	    String textFile = scnr.next();
	    scnr.close();
	    
	    FileInputStream fileByteStream = null; 
	    Scanner inFS = null;
	      
	    ArrayList<Champion> myChampions = new ArrayList<Champion>();
	    String yourChampionName;
	    double yourChampionDifficulty;
	    String enemyChampionName;
	    double enemyChampionDifficulty;
	    String kda;
	      
	    fileByteStream = new FileInputStream(textFile);
	    inFS = new Scanner(fileByteStream);
	      
	    while (inFS.hasNext()) {
	    	yourChampionName = inFS.next();
	        yourChampionDifficulty = inFS.nextDouble();
	        enemyChampionName = inFS.next();
	        enemyChampionDifficulty = inFS.nextDouble();
	        kda = inFS.next();
	            
	        String[] tokens = kda.split("/");
	        double kills = Integer.parseInt(tokens[0]);
	        double deaths = Integer.parseInt(tokens[1]);
	        double assists = Integer.parseInt(tokens[2]);
	            
	        Champion myChampion = new Champion();
	        myChampion.setYourChampionName(yourChampionName);
	        myChampion.setYourChampionDifficulty(yourChampionDifficulty);
	        myChampion.setEnemyChampionName(enemyChampionName);
	        myChampion.setEnemyChampionDifficulty(enemyChampionDifficulty);
	        myChampion.setKillNum(kills);
	        myChampion.setDeathNum(deaths);
	        myChampion.setAssistNum(assists);
	        myChampions.add(myChampion);
	    }
	      
	    printArrayList(myChampions);
	    inFS.close();
	    fileByteStream.close();
    }
}
