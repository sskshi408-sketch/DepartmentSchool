package tetris_question;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener {
	
	private final int WIDTH = 10;  // 横マス数
    private final int HEIGHT = 20; // 縦マス数
    private final int TILE = 30;   // 1マスの大きさ（ピクセル）
    
    private final int LEFT_SPACE = 300;  // 左側の余白
    private final int RIGHT_SPACE = 300; // 右側の余白
    
    private final int NEXTBLOCK_TOP_SPACE = 50; // 次のブロックの表示領域における上側のスペース
    
    // 時間を処理する変数
    private Timer timer;
    // 盤面を処理する変数
    private Board board;
    // 現在操作しているブロックを処理する変数
    private Block currentBlock;
    // 次に操作するブロックを処理する
    private Block nextBlock;
    
    // 消える予定の行の始まりのインデックスを保持するリスト
    private ArrayList<Integer> delLineIndex = new ArrayList<Integer>();
    // 消える予定の行の範囲を保持するリスト
    private ArrayList<Integer> delLineRange = new ArrayList<Integer>();
    
    // 消えた行の総数を保持する変数
    private int delLineCntSum;
    
    // 問題文を表示したりするクラスQuestionを定義
    private Question question ;
    
    // 問題文を表示するラベルを定義
    private JTextArea questionArea;
    
    // 選択肢となるボタンを定義
    private JButton choiceBtn1;
    private JButton choiceBtn2;
    private JButton choiceBtn3;
    private JButton choiceBtn4;
    
    // 正答を保持する変数
    private String currentAnswer = "0";
    
    // ボタンクリック後に問題文を表示する時間を計る変数
    private int displayQuestionTimer = -1;
    
    // 正解したかを保持するフラグ
    private boolean isCorrect = false;
    
    
    // 問題の表示座標を指定
    private final int QUESTION_X = 20;
    private final int QUESTION_Y = 30;
    private final int BTN_Y = 300;
    private final int QUESTION_WIDTH = 260;
    private final int QUESTION_HEIGHT = 240;
    private final int BTN_HEIGHT = 40;
    
    
    
    /**
     * GamePanelのコンストラクタ
     */
    public GamePanel() {
    	// 画面の大きさを定義 x軸とy軸
    	this.setPreferredSize(new Dimension(WIDTH * TILE + RIGHT_SPACE + LEFT_SPACE, HEIGHT * TILE));
    	// 背景色の定義
    	this.setBackground(Color.BLACK);
    	// 画面を開いたら、その画面に自動でフォーカスが当たるようにする
    	this.setFocusable(true);
    	
    	this.setLayout(null); // 絶対配置モード
    	
    	// Questionクラスをインスタンス化
    	question = new Question();
    	
    	// 問題文と選択肢
    	questionArea = new JTextArea("");
    	choiceBtn1 = new JButton("");
    	choiceBtn2 = new JButton("");
    	choiceBtn3 = new JButton("");
    	choiceBtn4 = new JButton("");
    	
    	// 問題文を描画する座標を指定
    	questionArea.setBounds(QUESTION_X, QUESTION_Y, QUESTION_WIDTH, QUESTION_HEIGHT);
    	
    	// 問題文の表示形式を指定
    	questionArea.setLineWrap(true);      // 自動改行
    	questionArea.setWrapStyleWord(true); // 単語単位で改行 
    	questionArea.setEditable(false);     // 入力不可にする
    	questionArea.setBackground(Color.BLACK); // 背景色を黒
    	questionArea.setForeground(Color.WHITE); // 文字色を白
    	
    	// ボタンを描画する座標を指定
    	choiceBtn1.setBounds(QUESTION_X, BTN_Y, QUESTION_WIDTH, BTN_HEIGHT); // x, y, width, height
    	choiceBtn2.setBounds(QUESTION_X, BTN_Y + BTN_HEIGHT + 10, QUESTION_WIDTH, BTN_HEIGHT); 
    	choiceBtn3.setBounds(QUESTION_X, BTN_Y + BTN_HEIGHT * 2 + 20, QUESTION_WIDTH, BTN_HEIGHT); 
    	choiceBtn4.setBounds(QUESTION_X, BTN_Y + BTN_HEIGHT * 3 + 30, QUESTION_WIDTH, BTN_HEIGHT); 
    	
    	// ボタンをクリックした際の処理
    	choiceBtn1.addActionListener(e -> {
    		if (!currentAnswer.equals("0")) {
    			// 正解の場合
    			if (currentAnswer.equals("1")) {
    				isCorrect = true;

    			} else {
    				isCorrect = false;
    				
    			}
    			displayQuestionTimer = 0;
				currentAnswer = "0";
				
    		}
    		this.requestFocusInWindow();
    	});
    	
    	// ボタンをクリックした際の処理
    	choiceBtn2.addActionListener(e -> {
    		if (!currentAnswer.equals("0")) {
    			// 正解の場合
    			if (currentAnswer.equals("2")) {
    				isCorrect = true;

    			} else {
    				isCorrect = false;
    				
    			}
    			displayQuestionTimer = 0;
				currentAnswer = "0";
				
    		}
    		this.requestFocusInWindow();
    	});
    	
    	// ボタンをクリックした際の処理
    	choiceBtn3.addActionListener(e -> {
    		if (!currentAnswer.equals("0")) {
    			// 正解の場合
    			if (currentAnswer.equals("3")) {
    				isCorrect = true;

    			} else {
    				isCorrect = false;
    				
    			}
    			displayQuestionTimer = 0;
				currentAnswer = "0";
				
    		}
    		this.requestFocusInWindow();
    	});
    	
    	// ボタンをクリックした際の処理
    	choiceBtn4.addActionListener(e -> {
    		if (!currentAnswer.equals("0")) {
    			// 正解の場合
    			if (currentAnswer.equals("4")) {
    				isCorrect = true;

    			} else {
    				isCorrect = false;
    				
    			}
    			displayQuestionTimer = 0;
				currentAnswer = "0";
				
    		}
    		this.requestFocusInWindow();
    	});
    	
    	// 問題文とボタンをフレーム内に追加
    	this.add(questionArea);
    	this.add(choiceBtn1);
    	this.add(choiceBtn2);
    	this.add(choiceBtn3);
    	this.add(choiceBtn4);
    	
    	
    	board = new Board(WIDTH, HEIGHT);
    	currentBlock = new Block(WIDTH / 2 - 1, 0);
    	
    	// キー操作
    	this.addKeyListener(new KeyAdapter() {
    		@Override
    		public void keyPressed(KeyEvent e) {
    			int key = e.getKeyCode();
    			
    			switch (key) {
	    			case KeyEvent.VK_LEFT -> {
	    				if (!board.isColliding(currentBlock, -1, 0))
	    					currentBlock.move(-1, 0);
	    			}
	    			case KeyEvent.VK_A -> {
	    				if (!board.isColliding(currentBlock, -1, 0))
	    					currentBlock.move(-1, 0);
	    			}
	    			case KeyEvent.VK_RIGHT -> {
	    				if (!board.isColliding(currentBlock, 1, 0))
	    					currentBlock.move(1, 0);
	    			}
	    			case KeyEvent.VK_D -> {
	    				if (!board.isColliding(currentBlock, -1, 0))
	    					currentBlock.move(1, 0);
	    			}
	    			case KeyEvent.VK_DOWN -> dropBlock();
	    			case KeyEvent.VK_S -> dropBlock();
	    			case KeyEvent.VK_UP -> {
	    				currentBlock.rotateRight();
	    				if (board.isColliding(currentBlock, 0, 0)) {
	    					// 回転して衝突したら元に戻す
	    					currentBlock.rotateLeft();
	    				}
	    			}
	    			case KeyEvent.VK_W -> {
	    				currentBlock.rotateRight();
	    				if (board.isColliding(currentBlock, 0, 0)) {
	    					// 回転して衝突したら元に戻す
	    					currentBlock.rotateLeft();
	    				}
	    			}
	    			
    			}
    			repaint();
    		}
    	});
    }
    
    /**
     * 時間を計る
     */
    public void startGame() {
    	// 最初のブロックを準備
    	nextBlock = new Block(WIDTH / 2 - 1, 0);
    	timer = new Timer(500, this);
    	timer.start();
    }
    
    /**
     * 時間経過時の処理
     */
    @Override
    public void actionPerformed(ActionEvent e) {
    	dropBlock();
    	repaint();
    }
    
    /**
     * ブロックが落ちる処理
     */
    private void dropBlock() {
    	if (!board.isColliding(currentBlock, 0, 1)) {
    		currentBlock.move(0, 1);
    	} else {
    		// 消える予定の行数を取得
    	    int[] indexAndRange = board.fixBlock(currentBlock, delLineIndex, delLineRange);
    		// 消える予定の行がある場合の処理
    		if (indexAndRange[0] != 0) {
    			
    			// 消える予定の行インデックスと範囲を保持
    			delLineIndex.add(0, indexAndRange[0]);
    			delLineRange.add(0, indexAndRange[1]);
    		}
    		if (!delLineIndex.isEmpty() && questionArea.getText().equals("")) {
    			// 問題文と選択肢を更新
    			String[] currentQuestion = question.getEasyQuestion();
    			questionArea.setText(currentQuestion[0]);
    			choiceBtn1.setText(currentQuestion[1]);
    			choiceBtn2.setText(currentQuestion[2]);
    			choiceBtn3.setText(currentQuestion[3]);
    			choiceBtn4.setText(currentQuestion[4]);
    			currentAnswer = currentQuestion[5];
    			
    		/*// 消えた行数を取得
    		currentDelLineCnt = board.fixBlock(currentBlock);
    		// 行が消えた場合の処理
    		if (currentDelLineCnt != 0) {
    	    	// 今まで動いていたタイマーを止める
    	    	timer.stop();
    			// 消えた行の総数を保持する変数に合計を入れる
    			delLineCntSum += currentDelLineCnt;
    			// 消えた行の総数が40以下かどうかで処理を分ける
    	    	if (delLineCntSum < 40) {
    	    		timer = new Timer(500 - delLineCntSum * 10, this); // 0.5 - 消えた行数 * 10　秒ごとにactionPerformed()が呼ばれる
    	    	} else {
    	    		timer = new Timer(100, this); // 0.1秒ごとにactionPerformed()が呼ばれる
    	    	}
    	    	// 新しいタイマーをスタート
    	    	timer.start();*/
    		} else {
    			if (displayQuestionTimer == 0 ) {
    	    		if (isCorrect) {
    	    		    questionArea.setText("正解！");
    	    		} else {
    	    			questionArea.setText("不正解！");
    	    		}
    	    		displayQuestionTimer++;
    	    		
    	    	} else if (0 < displayQuestionTimer && displayQuestionTimer <= 5) {
    	    		displayQuestionTimer++;
    	    		
    	    	} else if (displayQuestionTimer > 5) {
    				questionArea.setText("");
    				choiceBtn1.setText("");
    				choiceBtn2.setText("");
    				choiceBtn3.setText("");
    				choiceBtn4.setText("");
    				
    				displayQuestionTimer = -1;
    				
    				// 行を消す+消えた行数を取得
    				int currentDelLineCnt = board.clearLines(delLineIndex.get(0), delLineRange.get(0));
    				// 消えた行の総数を保持する変数に合計を入れる
        			delLineCntSum += currentDelLineCnt;
        			// 消えた行の総数が40以下かどうかで処理を分ける
        	    	if (delLineCntSum < 40) {
        	    		timer = new Timer(500 - delLineCntSum * 10, this); // 0.5 - 消えた行数 * 10　秒ごとにactionPerformed()が呼ばれる
        	    	} else {
        	    		timer = new Timer(100, this); // 0.1秒ごとにactionPerformed()が呼ばれる
        	    	}
        	    	
        	    	delLineIndex.remove(0);
        	    	delLineRange.remove(0);
        	    	// 新しいタイマーをスタート
        	    	timer.start();
    	    	}
    			System.out.println(displayQuestionTimer);
    		}
    		currentBlock = nextBlock;
    		nextBlock = new Block(WIDTH / 2 - 1, 0);
    		if (board.isColliding(currentBlock, 0, 0)) {
    			timer.stop();
    			JOptionPane.showMessageDialog(this, "Game Over!");
    		}
    	}
}
    
    /**
     * ゲーム画面の描画
     */
    @Override
    protected void paintComponent(Graphics g) {
    	super.paintComponent(g);
    	Graphics2D g2 = (Graphics2D) g;
    	
    	// グリッド線（盤面）
    	g.setColor(Color.DARK_GRAY);
    	for (int i = 0; i <= WIDTH; i++) {
    		g.drawLine(i * TILE + LEFT_SPACE, 0, i * TILE + LEFT_SPACE, HEIGHT * TILE);
    	}
    	for (int j = 0; j <= HEIGHT; j++) {
    		g.drawLine(LEFT_SPACE, j * TILE, WIDTH * TILE + LEFT_SPACE, j * TILE);
    	}
    	
    	// 盤面
    	board.draw(g, TILE, LEFT_SPACE);
    	
    	// 落下中ブロック
    	currentBlock.draw(g, TILE, LEFT_SPACE, 0);
    	
    	// 次のブロック
    	nextBlock.draw(g, TILE, TILE + LEFT_SPACE + RIGHT_SPACE, NEXTBLOCK_TOP_SPACE);
    	
    	// 問題回答後に、〇もしくは×を描画 時間足りずに断念
    	/*if (0 <= displayQuestionTimer && displayQuestionTimer <= 200) {
    		 g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    		 
    		 // 正解の場合
    		 if (isCorrect) {
    			 // 〇を書く
    			 g2.setColor(Color.BLUE);
    		     g2.setStroke(new BasicStroke(3)); // 線の太さ
    		     g2.drawOval(50, 50, 80, 80); // x, y, 幅, 高さ
    		 // 不正解の場合
    		 } else {
    			 // ×を書く
    			 g2.setColor(Color.RED);
		         g2.setStroke(new BasicStroke(4));
		         int x = 200, y = 50, size = 80;
		         g2.drawLine(x, y, x + size, y + size);
		         g2.drawLine(x, y + size, x + size, y);
    		 } */
    	
    }
    
   

}
