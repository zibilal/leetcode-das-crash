from collections import deque
class Solution:
    def updateMatrix(self, mat):
        def valid(row, col, mat):
            return 0 <= row < m and 0 <= col < n and mat[row][col] == 1
        
        seen = set()
        queue = deque()
        m = len(mat)
        n = len(mat[0])
        directions = ((0, 1), (1, 0), (0, -1), (-1, 0))
        for row in range(m):
            for col in range(n):
                if mat[row][col] == 0:
                    seen.add((row, col))
                    queue.append((row, col, 1))
        while queue:
            (row, col, steps) = queue.popleft()
            for (dx, dy) in directions:
                next_row, next_col = dy + row, dx + col
                if valid(next_row, next_col, mat) and (next_row, next_col) not in seen:
                    seen.add((next_row, next_col))
                    queue.append((next_row, next_col, steps + 1))
                    mat[next_row][next_col] = steps
        return mat

if __name__ == "__main__":
    mat = [[0, 0, 0], [0, 1, 0], [1, 1, 1]]
    solution = Solution()
    print(solution.updateMatrix(mat))