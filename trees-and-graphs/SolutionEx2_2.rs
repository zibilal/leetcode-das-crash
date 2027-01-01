use std::cell::RefCell;
use std::rc::Rc;
use std::collections::VecDeque;
use std::collections::HashSet;
use std::collections::HashMap;

type Tree = Option<Rc<RefCell<Node>>>;
struct Node {
    val: i32,
    left: Tree,
    right: Tree,
}

struct Solution;
impl Solution {
    fn distance_k(root: Tree, target: Tree, k: i32) -> Vec<i32> {
        fn dfs(node: &Tree, parent: Option<i32>, graph: &mut HashMap<i32, Vec<i32>>) {
            let Some(node) = node else { return };
            let node = node.borrow();

            let neighbors = graph.entry(node.val).or_default();
            for child in [&node.left, &node.right].into_iter().flatten() {
                neighbors.push(child.borrow().val);
            }
            neighbors.extend(parent);
            dfs(&node.left, Some(node.val), graph);
            dfs(&node.right, Some(node.val), graph);
        }

        let Some(target) = target else { return Vec::new() };
        let start = target.borrow().val;

        let mut seen = HashSet::from([start]);
        let mut queue = VecDeque::from([start]);
        let mut distance = 0;

        let mut graph = HashMap::new();
        dfs(&root, None, &mut graph);

        while !queue.is_empty() && distance < k {
            for _ in 0..queue.len() {
                let val = queue.pop_front().unwrap();
                for &neighbor in &graph[&val] {
                    if seen.insert(neighbor) {
                        queue.push_back(neighbor);
                    }
                }
            }
            distance += 1;
        }
        queue.into_iter().collect()
    }
}

fn node(val: i32, left: Tree, right: Tree) -> Tree {
    Some(Rc::new(RefCell::new(Node { val, left, right })))
}

fn leaf(val: i32) -> Tree {
    node(val, None, None)
}

fn main() {
    let five = node(5, leaf(6), node(6, leaf(7), leaf(4)));
    let three = node(3, five.clone(), node(1, leaf(0), leaf(8)));
    println!("{:?}", Solution::distance_k(three, five, 2));
}