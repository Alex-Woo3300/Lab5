import java.util.*;
import java.io.*;

public class AirlineSystem {

	private String [] cityNames;
	private Digraph G;

	public static void main (String[] args) throws IOException {
		AirlineSystem airline = new AirlineSystem();
		airline.readGraph();
		airline.printGraph();
	}

	public void readGraph () throws IOException {
		Scanner inScan = new Scanner(System.in);
		System.out.println("Please enter graph filename:");
		String fileName = inScan.nextLine();
		Scanner fileScan = new Scanner(new FileInputStream(fileName));

		int n = fileScan.nextInt();
		fileScan.nextLine();

		cityNames = new String[n];
		for (int i = 0; i < n; i++) {
			cityNames[i] = fileScan.nextLine();
		}

		G = new Digraph(n);

		while (fileScan.hasNextInt()) {
			int from = fileScan.nextInt();
			int to = fileScan.nextInt();
			G.addEdge(new DirectedEdge(from - 1, to - 1));
		}

		fileScan.close();
	}

	public void printGraph () {
		for (int i = 0; i < cityNames.length; i++) {
			System.out.print(cityNames[i] + ": ");
			for (DirectedEdge edge : G.adj(i)) {
				System.out.print(cityNames[edge.to()] + " ");
			}
			System.out.println();
		}
	}

	private class Digraph {

		private final int v;
		private int e;
		private LinkedList<DirectedEdge>[] adj;

		public Digraph (int v) {
			this.v = v;
			this.e = 0;
			@SuppressWarnings("unchecked")
			LinkedList<DirectedEdge>[] temp =
			(LinkedList<DirectedEdge>[]) new LinkedList[v];
			adj = temp;
			for (int i = 0; i < v; i++) adj[i] = new LinkedList<DirectedEdge>();
		}

		public void addEdge (DirectedEdge edge) {
			adj[edge.from()].add(edge);
			e++;
		}

		public Iterable<DirectedEdge> adj (int v) {
			return adj[v];
		}
	}

	private class DirectedEdge {
		private final int u;
		private final int v;

		public DirectedEdge (int u, int v) {
			this.u = u;
			this.v = v;
		}

		public int from () {
			return u;
		}

		public int to () {
			return v;
		}
	}
}
