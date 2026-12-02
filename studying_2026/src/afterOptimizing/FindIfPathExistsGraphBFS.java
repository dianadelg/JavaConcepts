package afterOptimizing;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class FindIfPathExistsGraphBFS {
	
	/*
	 * When to use BFS: The biggest recognition cue for BFS is finding the shortest path in an unweighted graph, or finding the minimum number of steps to reach something when each step has equal cost.
	 */
	
	public static boolean validPath(int n, int[][] edges, int source, int destination) {

		List<List<Integer>> graph = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			graph.add(new ArrayList<>());
		}

		for (int[] edge : edges) { 
			graph.get(edge[0]).add(edge[1]); 
			graph.get(edge[1]).add(edge[0]);
		}

		// Track visited vertices
		boolean[] visited = new boolean[n];

		return BFS(source, destination, graph, visited);
	}

	// make helper method private
	// and new method for iterative using stack
	private static boolean BFS(int source, int destination, List<List<Integer>> graph, boolean[] visited) {

		// 1. Create our stack
		Queue<Integer> queue = new ArrayDeque<>(); //change from DFS
		queue.offer(source);//change from DFS
		
		visited[source] = true; //visited doesn't necessarily mean we've finished exploring a node. It means we've discovered it

		// 3. Continue while there are nodes to explore.
		//Stop when there are no more nodes to visit
		while (!queue.isEmpty()) { //O(V times in worst case)

			// FIFO for queue
			int current = queue.poll(); 

			// 4. Base case: destination found
			if (current == destination) {
				return true;
			}

			// 5. Explore neighbors
			for (int neighbor : graph.get(current)) {//this is happening for every neighbor

				if (!visited[neighbor]) {
					visited[neighbor] = true;
					queue.add(neighbor); //method change. Think of a queue!
				}
			}
		}
		return false;

	}
	
	

	public static void main(String[] args) {
		int[][] edges = { { 0, 1 }, { 1, 2 }, { 2, 0 } };
		System.out.println(validPath(3, edges, 0, 2)); // should be true

		int[][] edges2 = { { 0, 1 }, { 1, 3 }, { 2, 0 } };
		System.out.println(validPath(4, edges2, 2, 3)); // should be false
		
		int[][] edges3 = {{0, 1}, {2, 3}};
		System.out.println(validPath(4, edges3, 0, 3));
		// Expected: false
	}
	
	/*
	 * Implementation is basically the same as iterative DFS except:
	 * Queue --> use that instead of Deque interface
	 * we use add, poll, and offer (remember, it's about removing the first one and adding to the end of the queue)
	 * 
	 * 1. Time complexity: O(V + E)
			Switching from a stack to a queue doesn't change our overall time complexity.
			- Initializing the adjacency list: O(V)
			- Constructing the bidirectional edges: O(E)
			- Initializing the visited array: O(V)
			- Enqueuing and dequeuing each vertex at most once: O(V)
			- Exploring all adjacency lists: O(E), since each undirected edge is examined twice.
			
	  2. Space complexity: O(V + E)
	  		- N-1 nodes in the worst case in the queue

	 */

}
