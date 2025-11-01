package tetris_question;

import javax.swing.JFrame;

public class Tetris extends JFrame {
	// GamePanelを準備
	GamePanel panel;
	
	public Tetris() {
		panel= new GamePanel();
		this.add(panel);
		
		// タイトルを追加
		this.setTitle("Tetris");
		// 画面を閉じたときの処理
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		// 自動で画面のサイズを変えない
		this.setResizable(false);
		// GamePanelのサイズに合わせる
		this.pack();
		// 画面中央表示
		this.setLocationRelativeTo(null);
		// ウィンドウを表示
		this.setVisible(true);
		
		// ゲームスタート
		panel.startGame();
	}
}
