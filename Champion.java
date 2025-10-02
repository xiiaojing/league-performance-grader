
public class Champion {
	protected String yourChampionName;
    protected double yourChampionDifficulty;
    protected String enemyChampionName;
    protected double enemyChampionDifficulty;
    protected double killNum;
    protected double deathNum;
    protected double assistNum;
    protected double kdaNum;

    public void setYourChampionName(String yourChampion) {
    	yourChampionName = yourChampion;
    }
    
    public String getYourChampionName() {
    	return yourChampionName;
    }
    
    public void setYourChampionDifficulty(double yourDifficulty) {
    	yourChampionDifficulty = yourDifficulty;
    }
    
    public double getYourChampionDifficulty() {
    	return yourChampionDifficulty;
    }
    
    public void setEnemyChampionName(String enemyChampion) {
    	enemyChampionName = enemyChampion;
    }
    
    public String getEnemyChampionName() {
    	return enemyChampionName;
    }
    
    public void setEnemyChampionDifficulty(double enemyDifficulty) {
    	enemyChampionDifficulty = enemyDifficulty;
    }
    
    public double getEnemyChampionDifficulty() {
    	return enemyChampionDifficulty;
    }
    
    public void setKillNum(double killNumber) {
	    killNum = killNumber;
    }
   
    public double getKillNum() {
	    return killNum;
    }
   
    public void setDeathNum(double deathNumber) {
    	if (deathNumber == 0) {
    		deathNum = 1;
		}
    	else {
    		deathNum = deathNumber;
    	}
	}
	   
	public double getDeathNum() {
	   	return deathNum;
	}
   
	public void setAssistNum(double assistNumber) {
		assistNum = assistNumber;
	}
		   
	public double getAssistNum() {
		return assistNum;
	}
	
	public double calculateKDA() {
		kdaNum = (killNum + assistNum) / deathNum;
		return kdaNum;
	}
}
