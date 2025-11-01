package tetris_question;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

public class Block {
	
	public int x, y;
	public Color color;
	private int[][] shape;
	
	// どの座標にブロックがあるかを定義
	private static final int[][][] SHAPES = {
			{{0,0},{1,0},{0,1},{1,1}}, // O型
			{{0,0},{1,0},{2,0},{1,1}}, // T型
			{{0,0},{0,1},{1,1},{2,1}}, // L型
			{{2,0},{0,1},{1,1},{2,1}}, // J型
			{{1,0},{2,0},{0,1},{1,1}}, // S型
			{{0,0},{1,0},{1,1},{1,2}}, // Z型
			{{0,0},{0,1},{0,2},{0,3}}  // I型
	};
	
	// ブロックの数だけ色を定義
	private static final Color[] COLORS = {
			new Color(255, 255, 0),  // 黄色 O型
			new Color(128, 0, 128),  // 紫色 T型
			new Color(255, 165, 0),  // 橙色 L型
			new Color(0, 0, 255),    // 青色 J型
			new Color(0, 128, 0),    // 緑色 S型
			new Color(255, 0, 0),    // 赤色 Z型
			new Color(135, 206, 250) // 水色 I型
	};
	
	public Block(int startX, int startY) {
		// 乱数を用いて、どのブロックが降りてくるかを決める
		Random rand = new Random();
		// 乱数を取り出す
		int type = rand.nextInt(SHAPES.length);
		// 形と色を決める
		shape = SHAPES[type];
		color = COLORS[type];
		// x, yに開始のx座標、y座標を入れる
		this.x = startX;
		this.y = startY;
	}
	

	
	public void move(int dx, int dy) {
		x += dx;
		y += dy;
	}
	
	public int[][] getShape() {
		return shape;
	}
	
	public void rotateRight() {
		for (int i = 0; i < shape.length; i++) {
			int oldX = shape[i][0];
			int oldY = shape[i][1];
			shape[i][0] = -oldY;
			shape[i][1] = oldX;
		}
		normalize();
	}
	
	public void rotateLeft() {
		for (int i = 0; i < shape.length; i++) {
			int oldX = shape[i][0];
			int oldY = shape[i][1];
			shape[i][0] = oldY;
			shape[i][1] = -oldX;
		}
		normalize();
	}
	
	/**
	 * 回転後に左上を原点に戻す
	 */
	private void normalize() {
		int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE;
		for (int[] c : shape) {
			minX = Math.min(minX, c[0]);
			minY = Math.min(minY, c[1]);
		}
		for (int[] c : shape) {
			c[0] -= minX;
			c[1] -= minY;
		}
	}
	
	/**
	 * 描画処理するメソッド
	 * @param g
	 * @param tile
	 * @param space
	 */
	public void draw(Graphics g, int tile, int xSpace, int ySpace) {
		g.setColor(color);
		for (int[] cell : shape) {
			int drawX = (x + cell[0]) * tile;
			int drawY = (y + cell[1]) * tile;
			g.fillRect(drawX + xSpace, drawY + ySpace, tile, tile);
		}
	}
}
