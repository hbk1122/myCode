package janken;

import java.util.Random;

public class DoJanken {
	//フィールド
	public Integer user = null;
	public int cpu;
	
	//コンストラクタ
	public DoJanken (String userParam) {
		try {
		    if(userParam != null){
		        user = Integer.parseInt(userParam);
		    }
		} catch(NumberFormatException e){
		    user = null;
		}
		this.user = user;
		
		this.cpu = new Random().nextInt(3);
	}
	
	//メソッド
	public static String showResult (Integer user, int cpu) {
		String[][] result = {
				{"あいこ","勝ち","負け"},
				{"負け","あいこ","勝ち"},
				{"勝ち","負け","あいこ"}
		};
		return result[user][cpu];
	} 
	public static String playerHand (int player) {
		String[] janken = {"グー","チョキ","パー"};
		return janken[player]; 
	}

	//getter
	public Integer getUser() {
		return user;
	}
	public int getCpu() {
		return cpu;
	}

	
}