class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {

        int n = rooms.size();

        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];

        q.add(0);
        visited[0] = true;

        while (!q.isEmpty()) {

            int openroom = q.poll();

            for (int neigh : rooms.get(openroom)) {

                if (!visited[neigh]) {

                    visited[neigh] = true;
                    q.add(neigh);
                }
            }
        }

        for (int j = 0; j < n; j++) {

            if (!visited[j]) {
                return false;
            }
        }

        return true;
    }
}