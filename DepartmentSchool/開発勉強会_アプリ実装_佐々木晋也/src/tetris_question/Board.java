package tetris_question;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;

public class Board {
	
	private final int width;
	private final int height;
	private final Color[][] grid;
	
	/**
	 * Boardクラスのコンストラクタ
	 * @param width
	 * @param height
	 */
	public Board(int width, int height) {
		this.width = width;
		this.height = height;
		// グリッドの数を定義
		grid = new Color[height][width];
	}
	
	/**
	 * 画面外もしくは他のブロックとの衝突を判定
	 * @param block
	 * @param dx
	 * @param dy
	 * @return
	 */
	public boolean isColliding(Block block, int dx, int dy) {
		for (int[] cell : block.getShape()) {
			int x = block.x + cell[0] + dx;
			int y = block.y + cell[1] + dy;
			
			// 画面外チェック
			if (x < 0 || x >= width || y >= height)
				return true;
			
			// 他ブロックとの衝突
			if (y >= 0 && grid[y][x] != null)
				return true;
		}
		return false;
	}
	
	// ブロックの準備をするメソッド
	public int[] fixBlock(Block block, ArrayList<Integer> delLineIndex, ArrayList<Integer> delLineRange) {
		for (int[] cell : block.getShape()) {
			int x = block.x + cell[0];
			int y = block.y + cell[1];
			if (y >= 0 && y < height && x >= 0 && x < width) {
				grid[y][x] = block.color;
			}
		}
		return getClearLinesCnt(delLineIndex, delLineRange);
	}
	
	/**
	 * 行を削除するメソッド
	 */
	public int clearLines(Integer index, Integer range) {
		int delLineCnt = 0;
		for (int y = index; y != index + range; y++) {
			
			for (int yy = y; yy > 0; yy--) {
				grid[yy] = grid[yy - 1].clone();
			}
			grid[0] = new Color[width];
			y++;
			// 消えた行数を保持
			delLineCnt++;;
			
		}
		// 消えた行数を戻す
		return delLineCnt;
	}
	
	private int[] getClearLinesCnt(ArrayList<Integer> delLineIndex, ArrayList<Integer> delLineRange) {
		int[] indexAndRangeArray = new int[2];
		int index = 0;
		int range = 0;
		fullLineIndex : for (int y = height - 1; y >= 0; y--) {
			boolean full = true;
			for (int x = 0; x < width; x++) {
				if (grid[y][x] == null) {
					full = false;
					break;
				}
			}
			if (full) {
				// 現在選択しているインデックスが既に登録済みかを判定
				if (!delLineIndex.isEmpty()) {
					for (int i = 0; i != delLineIndex.size(); i++) {
						if (delLineIndex.get(i) <= y && y < delLineIndex.get(i) + delLineRange.get(i)) {
							continue fullLineIndex;
						}
					}
				}
				// 消えた行数を保持
				index = y;
				range++;
			}
		}
		indexAndRangeArray[0] = index;
		indexAndRangeArray[1] = range;
		// 消えた行数を戻す
		return indexAndRangeArray;
	}
	
	/**
	 * ブロックの描画処理
	 * @param g
	 * @param tile
	 * @param space
	 */
	public void draw(Graphics g, int tile, int xSpace) {
		// 各グリッド内を走破
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				// ブロックが存在する場合に処理をする
				if (grid[y][x] != null) {
					g.setColor(grid[y][x]);
					g.fillRect(x * tile + xSpace, y * tile, tile, tile);
				}
			}
		}
	}
}
