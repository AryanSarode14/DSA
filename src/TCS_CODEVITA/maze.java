package TCS_CODEVITA;

import java.util.*;

public class maze {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int R = sc.nextInt();
		int C = sc.nextInt();
		int[][] maze = new int[R][C];

		// Input maze
		for (int i = 0; i < R; i++) {
			for (int j = 0; j < C; j++) {
				maze[i][j] = sc.nextInt();
			}
		}

		// Starting block coordinates
		int startRow = sc.nextInt();
		int startCol = sc.nextInt();

		// Target block coordinates
		int targetRow = sc.nextInt();
		int targetCol = sc.nextInt();

		// Variables to store the result
		int[] result = new int[1];
		result[0] = Integer.MAX_VALUE;

		// Helper function to find the shortest path
		findShortestPath(maze, startRow, startCol, targetRow, targetCol, 0, new boolean[R][C], result, 0);

		// Output result
		if (result[0] == Integer.MAX_VALUE) {
			findShortestPath2(maze, startRow, startCol, targetRow, targetCol, 0, new boolean[R][C], result, 0, 0,
					Integer.MAX_VALUE);
		}

		if (result[0] == Integer.MAX_VALUE) {
			System.out.println("STUCK");
		} else {
			System.out.println(result[0]);
		}
	}

	// Helper function to find the shortest path
	public static void findShortestPath(int[][] maze, int cr, int cc, int er, int ec, int steps, boolean[][] visited,
			int[] result, int two) {
		if (maze[cr][cc] == 2) {
			two++;
		}
		if (cr < 0 || cr >= maze.length || cc < 0 || cc >= maze[0].length || visited[cr][cc] || maze[cr][cc] == 1
				|| steps >= result[0] || two > 2 || maze[cr][cc] == 3) {
			return;
		}

		if (cr == er && cc == ec) {
			result[0] = Math.min(result[0], steps);
			return;
		}

		visited[cr][cc] = true;

		// Move up
		if (cr - 1 >= 0) {
			findShortestPath(maze, cr - 1, cc, er, ec, steps + 1, visited, result, two);
		}

		// Move down
		if (cr + 1 < maze.length) {
			findShortestPath(maze, cr + 1, cc, er, ec, steps + 1, visited, result, two);
		}

		// Move left
		if (cc - 1 >= 0) {
			findShortestPath(maze, cr, cc - 1, er, ec, steps + 1, visited, result, two);
		}

		// Move right
		if (cc + 1 < maze[0].length) {
			findShortestPath(maze, cr, cc + 1, er, ec, steps + 1, visited, result, two);
		}

		visited[cr][cc] = false;
	}

	public static void findShortestPath2(int[][] maze, int cr, int cc, int er, int ec, int steps, boolean[][] visited,
			int[] result, int two, int three, int max) {
		if (maze[cr][cc] == 2) {
			two++;
		}
		if (maze[cr][cc] == 3) {
			three++;
		}
		if (three>0&&three < max) {
			max = three;
		}

		if (cr < 0 || cr >= maze.length || cc < 0 || cc >= maze[0].length || visited[cr][cc] || maze[cr][cc] == 1
				|| steps >= result[0] || two > 2) {
			return;
		}

		if (cr == er && cc == ec && max <= three) {
			result[0] = steps;
			three = 0;
			return;
		}

		visited[cr][cc] = true;

		// Move up
		if (cr - 1 >= 0) {
			findShortestPath2(maze, cr - 1, cc, er, ec, steps + 1, visited, result, two, three, max);
		}

		// Move down
		if (cr + 1 < maze.length) {
			findShortestPath2(maze, cr + 1, cc, er, ec, steps + 1, visited, result, two, three, max);
		}

		// Move left
		if (cc - 1 >= 0) {
			findShortestPath2(maze, cr, cc - 1, er, ec, steps + 1, visited, result, two, three, max);
		}

		// Move right
		if (cc + 1 < maze[0].length) {
			findShortestPath2(maze, cr, cc + 1, er, ec, steps + 1, visited, result, two, three, max);
		}

		visited[cr][cc] = false;
	}
}
