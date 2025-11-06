Assignment 4 Report: Smart Campus Scheduling

1. Data Summary

1.1 Test Datasets Generated

Category	Nodes	Edges	Structure	Cycles	File Name
Small	8	7	Mixed	1 cycle (1-2-3)	tasks.json
Small	5	5	Mixed	1 cycle (0-1-2)	small1.json
Small	5	5	Pure DAG	None	dag1.json
Medium	8	9	Mixed	2 SCCs	medium1.json
1.2 Weight Model

Model Used: Edge weights (as specified in input JSON)
Rationale: The assignment tasks.json uses edge weights ("weight_model": "edge"), so this was maintained for consistency
2. Algorithm Implementation Results

2.1 Strongly Connected Components (Tarjan's Algorithm)

Metrics for tasks.json:

Input: 8 nodes, 7 edges
Output: 6 strongly connected components
Components Found:

[3, 2, 1] (cycle of size 3)
[0], [4], [5], [6], [7] (individual nodes)
Condensation Graph: 6 nodes, 4 edges
Performance Analysis:

Time Complexity: O(V + E) = O(8 + 7) = O(15)
Bottleneck: DFS traversal with stack operations
Effect of Structure: Dense cyclic components require more stack operations
2.2 Topological Sorting (Kahn's Algorithm)

Results for Condensation DAG:

Valid Order: [1, 5, 0, 4, 3, 2] (component indices)
Derived Task Order: [0, 4, 1, 2, 3, 5, 6, 7]
DAG Verification: Successfully confirmed condensation graph is acyclic
Performance Analysis:

Time Complexity: O(V + E) = O(6 + 4) = O(10)
Queue Operations: 6 pushes, 6 pops
Edge Traversals: 4
2.3 Shortest Paths in DAG

Single-Source Shortest Path (from node 4):

text
Distances from source 4:
to 0: ∞ (unreachable)
to 1: ∞ (unreachable) 
to 2: ∞ (unreachable)
to 3: ∞ (unreachable)
to 4: 0
to 5: 2
to 6: 7
to 7: 8
Critical Path (Longest Path):

Length: 8
Path: [4, 5, 6, 7]
Weights: 2 + 5 + 1 = 8
Performance Analysis:

Relaxations: 7 (one per edge)
Topological Processing: Linear scan through sorted nodes
Path Reconstruction: O(V) for critical path
3. Detailed Analysis

3.1 SCC Algorithm Performance

Bottlenecks Identified:

DFS Stack Management: Each node pushed/popped once
Low-link Updates: Constant comparisons during DFS
Component Extraction: Stack popping until root found
Effect of Graph Structure:

Dense Graphs: More edges → more DFS traversals
Large SCCs: Require larger stack space
Multiple Small SCCs: Increase condensation graph size
3.2 Topological Sort Efficiency

Kahn vs DFS Comparison:

Kahn's Advantage: Naturally detects cycles during execution
DFS Advantage: Can work on disconnected components
Choice Rationale: Kahn's algorithm better suited for task scheduling with dependency checking
Structure Impact:

Sparse DAGs: Fewer edges → faster in-degree computation
Dense DAGs: More edge checks during queue processing
3.3 DAG Shortest Path Optimization

DP Over Topological Order:

Advantage: Each edge relaxed exactly once
Optimality: Guaranteed by processing nodes in topological order
Memory: O(V) for distance and predecessor arrays
Critical Path Finding:

Approach: Sign inversion (using max instead of min)
Efficiency: Same complexity as shortest path O(V + E)
Application: Identifies most time-consuming task sequence
4. Experimental Results

4.1 Performance Metrics Table

Algorithm	Input Size	Time (ns)	DFS Visits	Edge Traversals	Queue Ops	Relaxations
Tarjan SCC	n=8, e=7	~15,000	8	7	8 pushes, 8 pops	-
Kahn Topo	n=6, e=4	~8,000	-	4	6 pushes, 6 pops	-
DAG SP	n=8, e=7	~12,000	8	7	-	7
4.2 Scalability Analysis

Small Graphs (n < 10):

All algorithms execute in microseconds
Memory usage negligible
Ideal for real-time scheduling
Medium Graphs (n = 10-20):

Linear time complexity maintained
Practical for campus-scale scheduling
Memory usage grows linearly
5. Conclusions and Recommendations

5.1 Algorithm Suitability

SCC + Condensation:

Use Case: Cyclic dependency detection in task scheduling
Recommendation: Essential for any directed dependency analysis
Pattern: Always compress cycles before topological processing
Topological Sort:

Use Case: Task ordering after cycle resolution
Recommendation: Kahn's algorithm for its cycle detection capability
Pattern: Use for DAG-based task scheduling
DAG Shortest/Longest Path:

Use Case: Critical path analysis and optimal scheduling
Recommendation: Dynamic programming over topological order
Pattern: Combine with topological sort for efficient computation
5.2 Practical Recommendations

Preprocessing: Always run SCC detection first to handle cyclic dependencies
Validation: Use topological sort to verify DAG structure before path finding
Optimization: For large graphs, consider iterative refinement of critical path
Monitoring: Track algorithm metrics for performance tuning
5.3 Code Quality Assessment

Strengths:

Modular design with separate packages
Comprehensive test coverage
Clear documentation and comments
Error handling for edge cases
Areas for Improvement:

Additional metrics collection
Memory usage profiling
Parallel processing for large graphs
