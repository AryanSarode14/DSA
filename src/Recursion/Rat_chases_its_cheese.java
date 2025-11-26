package Recursion;

import java.util.*;

public class Rat_chases_its_cheese {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int m = sc.nextInt();
		int n = sc.nextInt();
		char[][] maze = new char[m][n];
		for (int i = 0; i < maze.length; i++) {
			String s = sc.next();
			for (int j = 0; j < s.length(); j++) {
				maze[i][j] = s.charAt(j);
			}
		}
		int[][] ans = new int[m][n];
		mazepath(maze, 0, 0, ans);
		if (val == false) {
			System.out.println("NO PATH FOUND");
		}
	}

	static boolean val = false;

	public static void mazepath(char[][] maze, int cr, int cc, int[][] ans) {
		if (cc < 0 || cr < 0 || cr >= maze.length || cc >= maze[0].length || maze[cr][cc] == 'X') {
			return;
		}
		if (cr == maze.length - 1 && cc == maze[0].length - 1) {
			ans[cr][cc] = 1;
			val = true;
			Display(ans);
		}

		maze[cr][cc] = 'X';
		ans[cr][cc] = 1;
		mazepath(maze, cr - 1, cc, ans);// up
		mazepath(maze, cr, cc - 1, ans);// left
		mazepath(maze, cr + 1, cc, ans);// down
		mazepath(maze, cr, cc + 1, ans);// right
		maze[cr][cc] = 'O';
		ans[cr][cc] = 0;
	}

	private static void Display(int[][] ans) {
		// TODO Auto-generated method stub
		for (int i = 0; i < ans.length; i++) {
			for (int j = 0; j < ans[0].length; j++) {
				System.out.print(ans[i][j] + " ");
			}
			System.out.println();
		}

	}
}
