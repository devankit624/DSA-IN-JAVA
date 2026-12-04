import java.util.*;

class Solution {
    public int minStepToReachTarget(int knightPos[], int targetPos[], int n) {
        int[] dx = {-2, -2, -1, -1, 1, 1, 2, 2};
        int[] dy = {-1, 1, -2, 2, -2, 2, -1, 1};

        int startx = knightPos[0] - 1;
        int starty = knightPos[1] - 1;
        int targetx = targetPos[0] - 1;
        int targety = targetPos[1] - 1;

        Deque<int[]> dq = new ArrayDeque<>();
        boolean[][] visited = new boolean[n][n];

        dq.offer(new int[]{startx, starty, 0});
        visited[startx][starty] = true; 

        while (!dq.isEmpty()) {
            int[] curr = dq.poll();
            int oldx = curr[0];
            int oldy = curr[1];
            int oldsteps = curr[2];

            if (oldx == targetx && oldy == targety) {
                return oldsteps;
            }

            for (int i = 0; i < 8; i++) {
                int newx = oldx + dx[i];
                int newy = oldy + dy[i];

                
                if (newx >= 0 && newy >= 0 && newx < n && newy < n && !visited[newx][newy]) {
                    dq.offer(new int[]{newx, newy, oldsteps + 1});
                    visited[newx][newy] = true;
                }
            }
        }

        return -1;
    }
}
