package tetris_question;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.util.Random;

public class Question {
	// 問題番号を保持する変数
	private int index = 0;
	// 問題文たち
	// ほんとはデータベースで実装したかったが、構築するための時間が取れず断念...
    private String[][] easyQuestions = {
    		{
    			"答えは1",
    			"選択肢1",
    			"選択肢2",
    			"選択肢3",
    			"選択肢4",
    			"1"
    		},{
    			"答えは2",
    			"選択肢1",
    			"選択肢2",
    			"選択肢3",
    			"選択肢4",
    			"2"
    		},{
    			"答えは3",
    			"選択肢1",
    			"選択肢2",
    			"選択肢3",
    			"選択肢4",
    			"3"
    		},{
    			"答えは4",
    			"選択肢1",
    			"選択肢2",
    			"選択肢3",
    			"選択肢4",
    			"4"
    		},{
    			"答えは3(2回目)",
    			"選択肢1",
    			"選択肢2",
    			"選択肢3",
    			"選択肢4",
    			"3"
    		},
    		
    };
    
    public Question() {
    	// 問題文のシャッフルを3回行う
    	shuffle(easyQuestions);
    	shuffle(easyQuestions);
    	shuffle(easyQuestions);
    }
    
    /**
     * 配列をシャッフルするメソッド
     * @param questions
     */
    public void shuffle(String[][] questions) {
    	// 配列の長さを取得
    	int length = questions.length;
    	// 配列の要素数が0か1ならば並び替えの必要がないので処理終了
    	if (length > 1) {
    		return;
    	}
        
    	// 乱数を生成
    	Random rand = new Random();
    	// 乱数を入れる変数を定義
    	int index;
    	// 配列の長さの分だけ繰り返し処理
    	for (int i = 0; i != questions.length; i++) {
    		// 整数乱数の値を配列の長さを最大値として取得
    	    index = rand.nextInt(questions.length);
    	    
    	    // iとindexの値が同じときはcontinue
    	    if (i == index) continue;
    	    
    	    // 要素入れ替え（swap）
    	    String[] temp = questions[i];
    	    questions[i] = questions[index];
    	    questions[index] = temp;
    	}
    }
    
    public void draw(Graphics g, int x, int y, int space) {
    	g.setColor(Color.WHITE);
    	g.setFont(new Font("SansSerif", Font.PLAIN, 16));
    	g.drawString(easyQuestions[index][0], x, y);
    	
    	int optionY = y + space;
    	for (int i = 0; i < easyQuestions[index].length; i++) {
    		g.drawString((i + 1) + ". " + easyQuestions[index][i], x, optionY);
    		optionY += space;
    	}
    }
    
    public String[] getEasyQuestion() {
    	return easyQuestions[index++];
    }
}
