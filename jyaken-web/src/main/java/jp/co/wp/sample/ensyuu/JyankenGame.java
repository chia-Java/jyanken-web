package jp.co.wp.sample.ensyuu;

import java.io.Serializable;

// ゲームの状態（スコアや最新の結果）をまとめて管理する頭脳クラス
public class JyankenGame implements Serializable{
	private static final long serialVersionUID=1L;
	
	private int winCount=0; //あなたの勝ち数
	private int loseCount=0; //コンピューターの勝ち数
	
	private String playerHandName="-";
	private String computerHandName="-";
	private String roundResult="ボタンを押してゲームスタート！";
	private String finalResult="";
	private boolean isGameOver=false;
	
	// プレイヤーが手（g,c,p）を選んだ時に動くメイン処理
	public void playRound(String input) {
		if(isGameOver)return; // ゲーム終了後は動かさない
		
		int playerHand=-1;
		if(input.equals("g"))playerHand=0;
		else if(input.equals("c"))playerHand=1;
		else if(input.equals("p"))playerHand=2;
		else return; // 不正な入力は無視
		
		// コンピューターの手をランダムに決定（0～2）
		int computerHand=(int)(Math.random()*3);
		
		// 手の数字を日本語に変換
		this.playerHandName=getHandName(playerHand);
		this.computerHandName=getHandName(computerHand);
		
		// 勝敗判定
		if(playerHand==computerHand) {
			this.roundResult="Draw(引き分け)";
		}else if((playerHand==0&&computerHand==1)||
				(playerHand==1&&computerHand==2)||
				(playerHand==2&&computerHand==0)) {
			this.roundResult="You Win!（勝ち）";
			this.winCount++;
		}else {
			this.roundResult="You Lose...（負け）";
			this.loseCount++;
		}
		
		// どちらかが5勝先取したかチェック
		if(this.winCount==5){
	       this.finalResult="結果：あなたが先に5勝しました！あなたの総合勝利です！";
	       this.isGameOver=true;
	    }else if(this.loseCount == 5) {
	       this.finalResult="結果：コンピューターが先に5勝しました！総合勝利です・・・残念！";
	       this.isGameOver=true;
	    }
	}
	
	//ゲームを最初からやり直す処理
	public void reset() {
		this.winCount=0;
		this.loseCount=0;
		this.playerHandName="-";
		this.computerHandName="-";
		this.roundResult="ボタンを押してゲームスタート！";
		this.finalResult="";
		this.isGameOver=false;
	}
	
	private String getHandName(int hand) {
		if(hand==0)return"グー";
		if(hand==1)return"チョキ";
		return"パー";
	}

	//画面（HTNL)にデータを引き渡すための部品（ゲッター）
	public int getWinCount() {return winCount;}
	public int getLoseCount() {return loseCount;}
	public String getPlayerHandName() {return playerHandName;}
	public String getComputerHandName() {return computerHandName;}
	public String getRoundResult() {return roundResult;}
	public String getFinalResult() {return finalResult;}
	public boolean isGameOver() {return isGameOver;}
}
	
	