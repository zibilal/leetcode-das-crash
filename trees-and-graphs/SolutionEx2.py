from collections import deque

class TreeNode:
    def __init__(self, val):
        self.val = val
        self.left = None
        self.right = None

class SolutionEx2:
    def distanceK(self, root, target, k):
        def dfs(node, parent):
            if not node:
                return
            node.parent = parent
            dfs(node.left, node)
            dfs(node.right, node)

        dfs(root, None)
        queue = deque([target])
        seen = {target}
        distance = 0

        while queue and distance < k:
            current_length = len(queue)
            for _ in range(current_length):
                node = queue.popleft()
                for neighbor in [node.left, node.right, node.parent]:
                    if neighbor and neighbor not in seen:
                        seen.add(neighbor)
                        queue.append(neighbor)
            distance += 1
        return [node.val for node in queue]

if __name__ == "__main__":
    three, five, one, six, two, zero, eight, seven, four = [TreeNode(val) for val in [3, 5, 1, 6, 2, 0, 8, 7, 4]]
    three.left, three.right = five, one
    five.left, five.right = six, two
    two.left, two.right = seven, four
    one.left, one.right = zero, eight

    solution = SolutionEx2()
    print(solution.distanceK(three, five, 2))
