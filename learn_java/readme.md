# Phân loại bài toán Quy hoạch động (DP) LeetCode theo dạng

> Ghi chú: Với ~700 bài, việc gán nhãn 100% chính xác cho từng bài là không khả thi tuyệt đối — nhiều bài (đặc biệt các bài mới, số hiệu 3000+) có thể thuộc nhiều dạng cùng lúc (VD: vừa là bitmask vừa là tree DP). Mình gán theo **kỹ thuật chủ đạo** để bạn dễ luyện theo nhóm. Nếu thấy một bài "lệch dạng" khi làm thử, cứ coi đó là dấu hiệu bài đó lai giữa 2 dạng — rất bình thường ở các bài khó.

---

## Tổng quan 17 dạng DP

| # | Dạng | Đặc điểm nhận diện | Bài gốc nên học trước |
|---|------|---------------------|------------------------|
| A | DP tuyến tính 1D (dãy số, Kadane, prefix) | `dp[i]` phụ thuộc vài `dp[i-1], dp[i-2]...`; bài toán trên 1 mảng | 70, 198, 53 |
| B | DP trên lưới/ma trận (Grid DP) | Di chuyển trên lưới 2D, `dp[i][j]` từ ô lân cận | 62, 64, 120 |
| C | DP khoảng (Interval DP) | Chia đoạn `[i..j]`, thử điểm cắt `k` ở giữa | 5, 312, 1000 |
| D | DP cái túi (Knapsack: 0/1, unbounded, subset-sum) | Chọn/không chọn phần tử, có "sức chứa" | 322, 416, 494 |
| E | DP hai chuỗi (LCS/Edit Distance family) | `dp[i][j]` so khớp 2 chuỗi song song | 1143, 72, 97 |
| F | DP dãy con tăng (LIS family) | Tìm dãy con thỏa điều kiện tăng/giảm | 300, 354, 673 |
| G | DP phân tách chuỗi (segmentation) | Cắt 1 chuỗi thành các đoạn hợp lệ | 91, 139, 140 |
| H | DP trạng thái máy (State machine — stock) | Có "trạng thái" (giữ/không giữ cổ phiếu...) đổi qua lại | 121, 122, 309 |
| I | DP trên cây (Tree DP) | DFS + trả về giá trị cho cha, thường có 2 trạng thái (chọn/không chọn nút) | 337, 124, 968 |
| J | DP bitmask | `n ≤ ~20`, trạng thái là tập con biểu diễn bằng bit | 526, 847, 698 |
| K | DP chữ số (Digit DP) | Đếm số trong khoảng `[1,N]` thỏa điều kiện chữ số | 233, 902, 2376 |
| L | DP trò chơi (Game theory) | 2 người chơi tối ưu, minimax | 877, 486, 464 |
| M | DP xác suất/kỳ vọng | Tính xác suất hoặc giá trị kỳ vọng | 688, 837 |
| N | DP trên đồ thị/DAG | Kết hợp Dijkstra/Topo sort với DP | 787, 1857 |
| O | DP đếm tổ hợp (Catalan, Stirling...) | Đếm số cách xây dựng cấu trúc | 96, 118 |
| P | DP tối ưu nâng cao (deque đơn điệu, DP+binary search, segment tree) | DP cơ bản đúng nhưng TLE, cần cấu trúc dữ liệu tối ưu | 1696, 1425, 2407 |
| Q | Khác/hỗn hợp (backtracking+memo đặc thù) | Không rơi gọn vào các dạng trên | 488, 964 |

**Lộ trình học đề xuất:** A → B → C → D → E → F → G → H → I → (J, K, L, M, N, O song song) → P.

---

###  DP bitmask
- **473**: Matchsticks to Square
- **526**: Beautiful Arrangement
- **638**: Shopping Offers
- **691**: Stickers to Spell Word
- **698**: Partition to K Equal Sum Subsets
- **773**: Sliding Puzzle
- **847**: Shortest Path Visiting All Nodes
- **943**: Find the Shortest Superstring
- **996**: Number of Squareful Arrays
- **1066**: Campus Bikes II
- **1125**: Smallest Sufficient Team
- **1255**: Maximum Score Words Formed by Letters
- **1349**: Maximum Students Taking Exam
- **1434**: Number of Ways to Wear Different Hats to Each Other
- **1444**: Number of Ways of Cutting a Pizza
- **1595**: Minimum Cost to Connect Two Groups of Points
- **1655**: Distribute Repeating Integers
- **1659**: Maximize Grid Happiness
- **1681**: Minimum Incompatibility
- **1723**: Find Minimum Time to Finish All Jobs
- **1799**: Maximize Score After N Operations
- **1815**: Maximum Number of Groups Getting Fresh Donuts
- **1879**: Minimum XOR Sum of Two Arrays
- **1900**: The Earliest and Latest Rounds Where Players Compete
- **1947**: Maximum Compatibility Score Sum
- **1986**: Minimum Number of Work Sessions to Finish the Tasks
- **1994**: The Number of Good Subsets
- **2002**: Maximum Product of the Length of Two Palindromic Subsequences
- **2035**: Partition Array Into Two Arrays to Minimize Sum Difference
- **2152**: Minimum Number of Lines to Cover Points
- **2172**: Maximum AND Sum of Array
- **2247**: Maximum Cost of Trip With K Highways
- **2305**: Fair Distribution of Cookies
- **2403**: Minimum Time to Kill All Monsters
- **2741**: Special Permutations
- **2850**: Minimum Moves to Spread Stones Over Grid
- **2992**: Number of Self-Divisible Permutations
- **3149**: Find the Minimum Cost Array Permutation
- **3276**: Select Cells in Grid With Maximum Score
- **3287**: Find the Maximum Sequence Value of Array
- **3376**: Minimum Time to Break Locks I
- **3444**: Minimum Increments for Target Multiples in an Array
- **3530**: Maximum Profit from Valid Topological Order in DAG
- **3533**: Concatenated Divisibility
- **3539**: Find Sum of Array Product of Magical Sequences
- **3670**: Maximum Product of Two Integers With No Common Bits

### DP hai chuỗi (LCS / Edit Distance family)
- **10**: Regular Expression Matching
- **44**: Wildcard Matching
- **72**: Edit Distance
- **97**: Interleaving String
- **115**: Distinct Subsequences
- **583**: Delete Operation for Two Strings
- **712**: Minimum ASCII Delete Sum for Two Strings
- **718**: Maximum Length of Repeated Subarray
- **727**: Minimum Window Subsequence
- **1035**: Uncrossed Lines
- **1062**: Longest Repeating Substring
- **1092**: Shortest Common Supersequence
- **1143**: Longest Common Subsequence
- **1187**: Make Array Strictly Increasing
- **1458**: Max Dot Product of Two Subsequences
- **1639**: Number of Ways to Form a Target String Given a Dictionary
- **2060**: Check if an Original String Exists Given Two Encoded Strings
- **3135**: Equalize Strings by Adding or Removing Characters at Ends

### DP trạng thái máy (State Machine — chủ yếu bài Stock)
- **121**: Best Time to Buy and Sell Stock
- **122**: Best Time to Buy and Sell Stock II
- **123**: Best Time to Buy and Sell Stock III
- **188**: Best Time to Buy and Sell Stock IV
- **256**: Paint House
- **265**: Paint House II
- **309**: Best Time to Buy and Sell Stock with Cooldown
- **714**: Best Time to Buy and Sell Stock with Transaction Fee
- **1473**: Paint House III
- **3259**: Maximum Energy Boost From Two Drinks
- **3429**: Paint House IV
- **3466**: Maximum Coin Collection
- **3562**: Maximum Profit from Trading Stocks with Discounts
- **3573**: Best Time to Buy and Sell Stock V

### DP xác suất / kỳ vọng
- **688**: Knight Probability in Chessboard
- **808**: Soup Servings
- **837**: New 21 Game
- **1227**: Airplane Seat Assignment Probability
- **1230**: Toss Strange Coins
- **1467**: Probability of a Two Boxes Having The Same Number of Distinct Balls

### DP trên lưới/ma trận (Grid DP)
- **62**: Unique Paths
- **63**: Unique Paths II
- **64**: Minimum Path Sum
- **85**: Maximal Rectangle
- **120**: Triangle
- **174**: Dungeon Game
- **221**: Maximal Square
- **329**: Longest Increasing Path in a Matrix
- **361**: Bomb Enemy
- **542**: 01 Matrix
- **562**: Longest Line of Consecutive One in Matrix
- **576**: Out of Boundary Paths
- **741**: Cherry Pickup
- **764**: Largest Plus Sign
- **799**: Champagne Tower
- **931**: Minimum Falling Path Sum
- **1139**: Largest 1-Bordered Square
- **1162**: As Far from Land as Possible
- **1277**: Count Square Submatrices with All Ones
- **1289**: Minimum Falling Path Sum II
- **1301**: Number of Paths with Max Score
- **1463**: Cherry Pickup II
- **1504**: Count Submatrices With All Ones
- **1594**: Maximum Non Negative Product in a Matrix
- **2088**: Count Fertile Pyramids in a Land
- **2267**: Check if There Is a Valid Parentheses String Path
- **2304**: Minimum Path Cost in a Grid
- **2328**: Number of Increasing Paths in a Grid
- **2435**: Paths in Matrix Whose Sum Is Divisible by K
- **2510**: Check if There is a Path With Equal Number of 0's And 1's
- **2556**: Disconnect Path in a Binary Matrix by at Most One Flip
- **2617**: Minimum Number of Visited Cells in a Grid
- **2684**: Maximum Number of Moves in a Grid
- **2713**: Maximum Strictly Increasing Cells in a Matrix
- **3122**: Minimum Number of Operations to Satisfy Conditions
- **3148**: Maximum Difference Score in a Grid
- **3225**: Maximum Score From Grid Operations
- **3332**: Maximum Points Tourist Can Earn
- **3363**: Find the Maximum Number of Fruits Collected
- **3393**: Count Paths With the Given XOR Value
- **3418**: Maximum Amount of Money Robot Can Earn
- **3459**: Length of Longest V-Shaped Diagonal Segment
- **3603**: Minimum Cost Path with Alternating Directions II
- **3651**: Minimum Cost Path with Teleportations
- **3665**: Twisted Mirror Path Count
- **3742**: Maximum Path Score in a Grid
- **3797**: Count Routes to Climb a Rectangular Grid
- **3882**: Minimum XOR Path in a Grid
- **3906**: Count Good Integers on a Grid Path
- **3938**: Maximum Path Intersection Sum in a Grid

### DP cái túi (Knapsack: 0/1, Unbounded, Subset-Sum)
- **279**: Perfect Squares
- **322**: Coin Change
- **343**: Integer Break
- **377**: Combination Sum IV
- **416**: Partition Equal Subset Sum
- **474**: Ones and Zeroes
- **494**: Target Sum
- **518**: Coin Change II
- **638**: Shopping Offers
- **805**: Split Array With Same Average
- **879**: Profitable Schemes
- **956**: Tallest Billboard
- **1049**: Last Stone Weight II
- **1155**: Number of Dice Rolls With Target Sum
- **1230**: Toss Strange Coins
- **1449**: Form Largest Integer With Digits That Add up to Target
- **1735**: Count Ways to Make Array With Product
- **1774**: Closest Dessert Cost
- **1799**: Maximize Score After N Operations
- **2143**: Choose Numbers From Two Arrays in Range
- **2188**: Minimum Time to Finish the Race
- **2189**: Number of Ways to Build House of Cards
- **2218**: Maximum Value of K Coins From Piles
- **2291**: Maximum Profit From Trading Stocks
- **2311**: Longest Binary Subsequence Less Than or Equal to K
- **2431**: Maximize Total Tastiness of Purchased Fruits
- **2466**: Count Ways To Build Good Strings
- **2518**: Number of Great Partitions
- **2585**: Number of Ways to Earn Points
- **2708**: Maximum Strength of a Group
- **2742**: Painting the Walls
- **2787**: Ways to Express an Integer as Sum of Powers
- **2809**: Minimum Time to Make Array Sum At Most x
- **2902**: Count of Sub-Multisets With Bounded Sum
- **2915**: Length of the Longest Subsequence That Sums to Target
- **2979**: Most Expensive Item That Can Not Be Bought
- **3082**: Find the Sum of the Power of All Subsequences
- **3098**: Find the Sum of Subsequence Powers
- **3183**: The Number of Ways to Make the Sum
- **3317**: Find the Number of Possible Ways for an Event
- **3336**: Find the Number of Subsequences With Equal GCD
- **3343**: Count Number of Balanced Permutations
- **3366**: Minimum Array Sum
- **3489**: Zero Array Transformation IV
- **3509**: Maximum Product of Subsequences With an Alternating Sum Equal to K
- **3592**: Inverse Coin Change
- **3610**: Minimum Number of Primes to Sum to Target
- **3647**: Maximum Weight in Two Bags
- **3685**: Subsequence Sum After Capping Elements
- **3725**: Count Ways to Choose Coprime Integers from Rows
- **3757**: Number of Effective Subsequences
- **3836**: Maximum Score Using Exactly K Pairs
- **3877**: Minimum Removals to Achieve Target XOR
- **3883**: Count Non Decreasing Arrays With Given Digit Sums
- **3946**: Maximum Number of Items From Sale I
- **3954**: Sum of Compatible Numbers in Range I

### DP trò chơi (Game Theory / Minimax)
- **294**: Flip Game II
- **464**: Can I Win
- **486**: Predict the Winner
- **877**: Stone Game
- **913**: Cat and Mouse
- **1025**: Divisor Game
- **1140**: Stone Game II
- **1406**: Stone Game III
- **1510**: Stone Game IV
- **1728**: Cat and Mouse II
- **1908**: Game of Nim
- **3320**: Count The Number of Winning Sequences

### DP phân tách chuỗi (String Segmentation)
- **91**: Decode Ways
- **139**: Word Break
- **140**: Word Break II
- **467**: Unique Substrings in Wraparound String
- **472**: Concatenated Words
- **639**: Decode Ways II
- **678**: Valid Parenthesis String
- **940**: Distinct Subsequences II
- **1977**: Number of Ways to Separate Numbers
- **1987**: Number of Unique Good Subsequences
- **2707**: Extra Characters in a String
- **2767**: Partition String Into Minimum Beautiful Substrings
- **2977**: Minimum Cost to Convert String II
- **3144**: Minimum Substring Partition of Equal Character Frequency
- **3213**: Construct String with Minimum Cost

### DP đếm tổ hợp (Catalan, Stirling, xây cấu trúc)
- **95**: Unique Binary Search Trees II
- **96**: Unique Binary Search Trees
- **118**: Pascal's Triangle
- **119**: Pascal's Triangle II
- **629**: K Inverse Pairs Array
- **634**: Find the Derangement of An Array
- **823**: Binary Trees With Factors
- **894**: All Possible Full Binary Trees
- **920**: Number of Music Playlists
- **1259**: Handshakes That Don't Cross
- **1359**: Count All Valid Pickup and Delivery Options
- **1569**: Number of Ways to Reorder Array to Get Same BST
- **1643**: Kth Smallest Instructions
- **1866**: Number of Ways to Rearrange Sticks With K Sticks Visible

### DP khoảng (Interval DP)
- **5**: Longest Palindromic Substring
- **87**: Scramble String
- **131**: Palindrome Partitioning
- **132**: Palindrome Partitioning II
- **241**: Different Ways to Add Parentheses
- **312**: Burst Balloons
- **375**: Guess Number Higher or Lower II
- **435**: Non-overlapping Intervals
- **471**: Encode String with Shortest Length
- **516**: Longest Palindromic Subsequence
- **546**: Remove Boxes
- **553**: Optimal Division
- **646**: Maximum Length of Pair Chain
- **647**: Palindromic Substrings
- **664**: Strange Printer
- **730**: Count Different Palindromic Subsequences
- **813**: Largest Sum of Averages
- **887**: Super Egg Drop
- **1000**: Minimum Cost to Merge Stones
- **1039**: Minimum Score Triangulation of Polygon
- **1130**: Minimum Cost Tree From Leaf Values
- **1147**: Longest Chunked Palindrome Decomposition
- **1216**: Valid Palindrome III
- **1246**: Palindrome Removal
- **1278**: Palindrome Partitioning III
- **1312**: Minimum Insertion Steps to Make a String Palindrome
- **1335**: Minimum Difficulty of a Job Schedule
- **1388**: Pizza With 3n Slices
- **1478**: Allocate Mailboxes
- **1547**: Minimum Cost to Cut a Stick
- **1563**: Stone Game V
- **1682**: Longest Palindromic Subsequence II
- **1690**: Stone Game VII
- **1745**: Palindrome Partitioning IV
- **1770**: Maximum Score from Performing Multiplication Operations
- **1771**: Maximize Palindrome Length From Subsequences
- **1872**: Stone Game VIII
- **1896**: Minimum Cost to Change the Final Value of Expression
- **2019**: The Score of Students Solving Math Expression
- **2312**: Selling Pieces of Wood
- **2472**: Maximum Number of Non-overlapping Palindrome Substrings
- **2484**: Count Palindromic Subsequences
- **2911**: Minimum Changes to Make K Semi-palindromes
- **3077**: Maximum Strength of K Disjoint Subarrays
- **3218**: Minimum Cost for Cutting Cake I
- **3277**: Maximum XOR Score Subarray Queries
- **3472**: Longest Palindromic Subsequence After at Most K Operations
- **3503**: Longest Palindrome After Substring Concatenation I
- **3504**: Longest Palindrome After Substring Concatenation II
- **3538**: Merge Operations for Minimum Travel Time
- **3563**: Lexicographically Smallest String After Adjacent Removals
- **3743**: Maximize Cyclic Partition Score
- **3801**: Minimum Cost to Merge Sorted Lists
- **3844**: Longest Almost-Palindromic Substring
- **3857**: Minimum Cost to Split into Ones

### DP tối ưu nâng cao (deque đơn điệu / DP + binary search / segment tree / Fenwick)
- **410**: Split Array Largest Sum
- **1235**: Maximum Profit in Job Scheduling
- **1425**: Constrained Subsequence Sum
- **1696**: Jump Game VI
- **1751**: Maximum Number of Events That Can Be Attended II
- **1937**: Maximum Number of Points with Cost
- **2054**: Two Best Non-Overlapping Events
- **2355**: Maximum Number of Books You Can Take
- **2617**: Minimum Number of Visited Cells in a Grid
- **2926**: Maximum Balanced Subsequence Sum
- **2945**: Find Maximum Non-decreasing Array Length
- **2969**: Minimum Number of Coins for Fruits II
- **3117**: Minimum Sum of Values by Dividing Array
- **3165**: Maximum Sum of Subsequence With Non-adjacent Elements
- **3186**: Maximum Total Damage With Spell Casting
- **3292**: Minimum Number of Valid Strings to Form Target II
- **3337**: Total Characters in String After Transformations II
- **3414**: Maximum Score of Non-overlapping Intervals
- **3661**: Maximum Walls Destroyed by Robots
- **3700**: Number of ZigZag Arrays II
- **3915**: Maximum Sum of Alternating Subsequence With Distance at Least K
- **3957**: Maximum Sum of M Non-Overlapping Subarrays II

### DP trên đồ thị / DAG (kết hợp Dijkstra, Topo sort)
- **568**: Maximum Vacation Days
- **787**: Cheapest Flights Within K Stops
- **1334**: Find the City With the Smallest Number of Neighbors at a Threshold Distance
- **1548**: The Most Similar Path in a Graph
- **1786**: Number of Restricted Paths From First to Last Node
- **1857**: Largest Color Value in a Directed Graph
- **1928**: Minimum Cost to Reach Destination in Time
- **1976**: Number of Ways to Arrive at Destination
- **2876**: Count Visited Nodes in a Directed Graph
- **3534**: Path Existence Queries in a Graph II
- **3553**: Minimum Weighted Subgraph With the Required Paths II
- **3615**: Longest Palindromic Path in Graph
- **3620**: Network Recovery Pathways
- **3977**: Minimum Time to Reach Target With Limited Power

### DP dãy con tăng (LIS family)
- **300**: Longest Increasing Subsequence
- **354**: Russian Doll Envelopes
- **368**: Largest Divisible Subset
- **446**: Arithmetic Slices II - Subsequence
- **673**: Number of Longest Increasing Subsequence
- **960**: Delete Columns to Make Sorted III
- **1027**: Longest Arithmetic Subsequence
- **1048**: Longest String Chain
- **1218**: Longest Arithmetic Subsequence of Given Difference
- **1626**: Best Team With No Conflicts
- **1671**: Minimum Number of Removals to Make Mountain Array
- **1691**: Maximum Height by Stacking Cuboids
- **2370**: Longest Ideal Subsequence
- **2407**: Longest Increasing Subsequence II
- **2501**: Longest Square Streak in an Array
- **2552**: Count Increasing Quadruplets
- **2826**: Sorting Three Groups
- **2901**: Longest Unequal Adjacent Groups Subsequence II
- **3098**: Find the Sum of Subsequence Powers
- **3176**: Find the Maximum Length of a Good Subsequence I
- **3177**: Find the Maximum Length of a Good Subsequence II
- **3250**: Find the Count of Monotonic Pairs I
- **3251**: Find the Count of Monotonic Pairs II
- **3351**: Sum of Good Subsequences
- **3409**: Longest Subsequence With Decreasing Adjacent Difference
- **3654**: Minimum Sum After Divisible Sum Deletions
- **3738**: Longest Non-Decreasing Subarray After Replacing at Most One Element
- **3757**: Number of Effective Subsequences

### Khác / hỗn hợp (backtracking + memo đặc thù, khó xếp dạng)
- **458**: Poor Pigs
- **465**: Optimal Account Balancing
- **466**: Count The Repetitions
- **488**: Zuma Game
- **750**: Number Of Corner Rectangles
- **792**: Number of Matching Subsequences
- **828**: Count Unique Characters of All Substrings of a Given String
- **898**: Bitwise ORs of Subarrays
- **964**: Least Operators to Express Number
- **1182**: Shortest Distance to Target Color
- **2573**: Find the String with LCP

### DP tuyến tính 1D
- **42**: Trapping Rain Water
- **45**: Jump Game II
- **53**: Maximum Subarray
- **55**: Jump Game
- **70**: Climbing Stairs
- **152**: Maximum Product Subarray
- **198**: House Robber
- **213**: House Robber II
- **264**: Ugly Number II
- **276**: Paint Fence
- **313**: Super Ugly Number
- **338**: Counting Bits
- **376**: Wiggle Subsequence
- **396**: Rotate Function
- **397**: Integer Replacement
- **403**: Frog Jump
- **413**: Arithmetic Slices
- **418**: Sentence Screen Fitting
- **487**: Max Consecutive Ones II
- **509**: Fibonacci Number
- **514**: Freedom Trail
- **552**: Student Attendance Record II
- **650**: 2 Keys Keyboard
- **651**: 4 Keys Keyboard
- **656**: Coin Path
- **689**: Maximum Sum of 3 Non-Overlapping Subarrays
- **740**: Delete and Earn
- **746**: Min Cost Climbing Stairs
- **790**: Domino and Tromino Tiling
- **801**: Minimum Swaps To Make Sequences Increasing
- **818**: Race Car
- **845**: Longest Mountain in Array
- **871**: Minimum Number of Refueling Stops
- **903**: Valid Permutations for DI Sequence
- **907**: Sum of Subarray Minimums
- **918**: Maximum Sum Circular Subarray
- **926**: Flip String to Monotone Increasing
- **935**: Knight Dialer
- **975**: Odd Even Jump
- **978**: Longest Turbulent Subarray
- **983**: Minimum Cost For Tickets
- **1014**: Best Sightseeing Pair
- **1024**: Video Stitching
- **1031**: Maximum Sum of Two Non-Overlapping Subarrays
- **1043**: Partition Array for Maximum Sum
- **1105**: Filling Bookcase Shelves
- **1137**: N-th Tribonacci Number
- **1186**: Maximum Subarray Sum with One Deletion
- **1191**: K-Concatenation Maximum Sum
- **1220**: Count Vowels Permutation
- **1223**: Dice Roll Simulation
- **1262**: Greatest Sum Divisible by Three
- **1269**: Number of Ways to Stay in the Same Place After Some Steps
- **1320**: Minimum Distance to Type a Word Using Two Fingers
- **1326**: Minimum Number of Taps to Open to Water a Garden
- **1340**: Jump Game V
- **1363**: Largest Multiple of Three
- **1387**: Sort Integers by The Power Value
- **1395**: Count Number of Teams
- **1402**: Reducing Dishes
- **1411**: Number of Ways to Paint N × 3 Grid
- **1416**: Restore The Array
- **1420**: Build Array Where You Can Find The Maximum Exactly K Comparisons
- **1477**: Find Two Non-overlapping Sub-arrays Each With Target Sum
- **1493**: Longest Subarray of 1's After Deleting One Element
- **1524**: Number of Sub-arrays With Odd Sum
- **1525**: Number of Good Ways to Split a String
- **1526**: Minimum Number of Increments on Subarrays to Form a Target Array
- **1531**: String Compression II
- **1537**: Get the Maximum Score
- **1553**: Minimum Number of Days to Eat N Oranges
- **1567**: Maximum Length of Subarray With Positive Product
- **1575**: Count All Possible Routes
- **1578**: Minimum Time to Make Rope Colorful
- **1611**: Minimum One Bit Operations to Make Integers Zero
- **1621**: Number of Sets of K Non-Overlapping Line Segments
- **1638**: Count Substrings That Differ by One Character
- **1641**: Count Sorted Vowel Strings
- **1653**: Minimum Deletions to Make String Balanced
- **1668**: Maximum Repeating Substring
- **1687**: Delivering Boxes from Storage to Ports
- **1692**: Count Ways to Distribute Candies
- **1714**: Sum Of Special Evenly-Spaced Elements In Array
- **1746**: Maximum Subarray Sum After One Operation
- **1749**: Maximum Absolute Sum of Any Subarray
- **1787**: Make the XOR of All Segments Equal to Zero
- **1824**: Minimum Sideway Jumps
- **1871**: Jump Game VII
- **1883**: Minimum Skips to Arrive at Meeting On Time
- **1888**: Minimum Number of Flips to Make the Binary String Alternating
- **1911**: Maximum Alternating Subsequence Sum
- **1931**: Painting a Grid With Three Different Colors
- **1955**: Count Number of Special Subsequences
- **1997**: First Day Where You Have Been in All the Rooms
- **2008**: Maximum Earnings From Taxi
- **2036**: Maximum Alternating Subarray Sum
- **2052**: Minimum Cost to Separate Sentence Into Rows
- **2063**: Vowels of All Substrings
- **2086**: Minimum Number of Food Buckets to Feed the Hamsters
- **2100**: Find Good Days to Rob the Bank
- **2110**: Number of Smooth Descent Periods of a Stock
- **2140**: Solving Questions With Brainpower
- **2147**: Number of Ways to Divide a Long Corridor
- **2163**: Minimum Difference in Sums After Removal of Elements
- **2167**: Minimum Time to Remove All Cars Containing Illegal Goods
- **2184**: Number of Ways to Build Sturdy Brick Wall
- **2209**: Minimum White Tiles After Covering With Carpets
- **2222**: Number of Ways to Select Buildings
- **2262**: Total Appeal of A String
- **2263**: Make Array Non-decreasing or Non-increasing
- **2266**: Count Number of Texts
- **2272**: Substring With Largest Variance
- **2289**: Steps to Make Array Non-decreasing
- **2297**: Jump Game VIII
- **2310**: Sum of Numbers With Units Digit K
- **2318**: Number of Distinct Roll Sequences
- **2320**: Count Number of Ways to Place Houses
- **2321**: Maximum Score Of Spliced Array
- **2327**: Number of People Aware of a Secret
- **2361**: Minimum Costs Using the Train Line
- **2369**: Check if There is a Valid Partition For The Array
- **2380**: Time Needed to Rearrange a Binary String
- **2393**: Count Strictly Increasing Subarrays
- **2400**: Number of Ways to Reach a Position After Exactly k Steps
- **2420**: Find All Good Indices
- **2430**: Maximum Deletions on a String
- **2436**: Minimum Split Into Subarrays With GCD Greater Than One
- **2439**: Minimize Maximum of Array
- **2463**: Minimum Total Distance Traveled
- **2464**: Minimum Subarrays in a Valid Split
- **2478**: Number of Beautiful Partitions
- **2495**: Number of Subarrays Having Even Product
- **2522**: Partition String Into Substrings With Values at Most K
- **2533**: Number of Good Binary Strings
- **2547**: Minimum Cost to Split an Array
- **2560**: House Robber IV
- **2571**: Minimum Operations to Reduce an Integer to 0
- **2606**: Find the Substring With Maximum Cost
- **2645**: Minimum Additions to Make Valid String
- **2681**: Power of Heroes
- **2712**: Minimum Cost to Make All Characters Equal
- **2745**: Construct the Longest New String
- **2746**: Decremental String Concatenation
- **2750**: Ways to Split Array Into Good Subarrays
- **2770**: Maximum Number of Jumps to Reach the Last Index
- **2771**: Longest Non-decreasing Subarray From Two Arrays
- **2786**: Visit Array Positions to Maximize Score
- **2811**: Check if it is Possible to Split Array
- **2892**: Minimizing Array After Replacing Pairs With Their Product
- **2896**: Apply Operations to Make Two Strings Equal
- **2900**: Longest Unequal Adjacent Groups Subsequence I
- **2919**: Minimum Increment Operations to Make Array Beautiful
- **2930**: Number of Strings Which Can Be Rearranged to Contain Substring
- **2944**: Minimum Number of Coins for Fruits
- **2957**: Remove Adjacent Almost-Equal Characters
- **3018**: Maximum Number of Removal Queries That Can Be Processed I
- **3040**: Maximum Number of Operations With the Same Score II
- **3041**: Maximize Consecutive Elements in an Array After Modification
- **3129**: Find All Possible Stable Binary Arrays I
- **3130**: Find All Possible Stable Binary Arrays II
- **3147**: Taking Maximum Energy From the Mystic Dungeon
- **3154**: Find Number of Ways to Reach the K-th Stair
- **3180**: Maximum Total Reward Using Operations I
- **3181**: Maximum Total Reward Using Operations II
- **3192**: Minimum Operations to Make Binary Array Elements Equal to One II
- **3193**: Count the Number of Inversions
- **3196**: Maximize Total Cost of Alternating Subarrays
- **3201**: Find the Maximum Length of Valid Subsequence I
- **3202**: Find the Maximum Length of Valid Subsequence II
- **3205**: Maximum Array Hopping Score I
- **3229**: Minimum Operations to Make Array Equal to Target
- **3256**: Maximum Value Sum by Placing Three Rooks I
- **3257**: Maximum Value Sum by Placing Three Rooks II
- **3269**: Constructing Two Increasing Arrays
- **3284**: Sum of Consecutive Subarrays
- **3290**: Maximum Multiplication Score
- **3291**: Minimum Number of Valid Strings to Form Target I
- **3299**: Sum of Consecutive Subsequences
- **3302**: Find the Lexicographically Smallest Valid Sequence
- **3316**: Find Maximum Removals From Source String
- **3333**: Find the Original Typed String II
- **3335**: Total Characters in String After Transformations I
- **3339**: Find the Number of K-Even Arrays
- **3388**: Count Beautiful Splits in an Array
- **3389**: Minimum Operations to Make Character Frequencies Equal
- **3410**: Maximize Subarray Sum After Removing All Occurrences of One Element
- **3434**: Maximum Frequency After Subarray Operation
- **3441**: Minimum Cost Good Caption
- **3448**: Count Substrings Divisible By Last Digit
- **3458**: Select K Disjoint Special Substrings
- **3469**: Find Minimum Cost to Remove Array Elements
- **3473**: Sum of K Subarrays With Length at Least M
- **3500**: Minimum Cost to Divide Array Into Subarrays
- **3505**: Minimum Operations to Make Elements Within K Subarrays Equal
- **3524**: Find X Value of Array I
- **3557**: Find Maximum Number of Non Intersecting Substrings
- **3579**: Minimum Steps to Convert String with Operations
- **3599**: Partition Array to Minimize XOR
- **3628**: Maximum Number of Subsequences After One Inserting
- **3638**: Maximum Balanced Shipments
- **3640**: Trionic Array II
- **3660**: Jump Game IX
- **3686**: Number of Stable Subsequences
- **3693**: Climbing Stairs II
- **3699**: Number of ZigZag Arrays I
- **3717**: Minimum Operations to Make the Array Beautiful
- **3811**: Number of Alternating XOR Partitions
- **3826**: Minimum Partition Score
- **3830**: Longest Alternating Subarray After Removing At Most One Element
- **3850**: Count Sequences to K
- **3891**: Minimum Increase to Maximize Special Indices
- **3892**: Minimum Operations to Achieve At Least K Peaks
- **3916**: Number of ZigZag Arrays III
- **3929**: Minimum Partition Score II
- **3952**: Maximum Total Value of Covered Indices
- **3956**: Maximum Sum of M Non-Overlapping Subarrays I
- **3976**: Maximum Subarray Sum After Multiplier

### DP chữ số / đếm số theo tính chất (Digit DP)
- **233**: Number of Digit One
- **351**: Android Unlock Patterns
- **357**: Count Numbers with Unique Digits
- **600**: Non-negative Integers without Consecutive Ones
- **788**: Rotated Digits
- **902**: Numbers At Most N Given Digit Set
- **1012**: Numbers With Repeated Digits
- **1067**: Digit Count in Range
- **1397**: Find All Good Strings
- **2338**: Count the Number of Ideal Arrays
- **2376**: Count Special Integers
- **2719**: Count of Integers
- **2801**: Count Stepping Numbers in Range
- **2827**: Number of Beautiful Integers in the Range
- **2999**: Count the Number of Powerful Integers
- **3007**: Maximum Number That Sum of the Prices Is Less Than or Equal to K
- **3032**: Count Numbers With Unique Digits II
- **3260**: Find the Largest Palindrome Divisible by K
- **3352**: Count K-Reducible Numbers Less Than N
- **3490**: Count Beautiful Numbers
- **3519**: Count Numbers with Non-Decreasing Digits
- **3621**: Number of Integers With Popcount-Depth Equal to K I
- **3704**: Count No-Zero Pairs That Sum to N
- **3747**: Count Distinct Integers After Removing Zeros
- **3751**: Total Waviness of Numbers in Range I
- **3753**: Total Waviness of Numbers in Range II
- **3791**: Number of Balanced Integers in a Range
- **3869**: Count Fancy Numbers in a Range
- **3906**: Count Good Integers on a Grid Path

### DP trên cây (Tree DP)
- **124**: Binary Tree Maximum Path Sum
- **333**: Largest BST Subtree
- **337**: House Robber III
- **834**: Sum of Distances in Tree
- **968**: Binary Tree Cameras
- **1372**: Longest ZigZag Path in a Binary Tree
- **1373**: Maximum Sum BST in Binary Tree
- **1483**: Kth Ancestor of a Tree Node
- **1916**: Count Ways to Build Rooms in an Ant Colony
- **2003**: Smallest Missing Genetic Value in Each Subtree
- **2005**: Subtree Removal Game with Fibonacci Tree
- **2050**: Parallel Courses III
- **2127**: Maximum Employees to Be Invited to a Meeting
- **2313**: Minimum Flips in Binary Tree to Get Result
- **2378**: Choose Edges to Maximize Score in a Tree
- **2538**: Difference Between Maximum and Minimum Price Sum
- **2581**: Count Number of Possible Root Nodes
- **2646**: Minimize the Total Price of the Trips
- **2673**: Make Costs of Paths Equal in a Binary Tree
- **2846**: Minimum Edge Weight Equilibrium Queries in a Tree
- **2858**: Minimum Edge Reversals So Every Node Is Reachable
- **2867**: Count Valid Paths in a Tree
- **2920**: Maximum Points After Collecting Coins From All Nodes
- **2925**: Maximum Score After Applying Operations on a Tree
- **2973**: Find Number of Coins to Place in Tree Nodes
- **3004**: Maximum Subtree of the Same Color
- **3068**: Find the Maximum Sum of Node Values
- **3241**: Time Taken to Mark All Nodes
- **3367**: Maximize Sum of Weights after Edge Removals
- **3543**: Maximum Weighted K-Edge Path
- **3544**: Subtree Inversion Sum
- **3559**: Number of Ways to Assign Edge Weights II
- **3575**: Maximum Good Subtree Score
- **3585**: Find Weighted Median Node in Tree
- **3593**: Minimum Increments to Equalize Leaf Paths
- **3772**: Maximum Subgraph Score in a Tree
- **3840**: House Robber V
- **3939**: Count Non Adjacent Subsets in a Rooted Tree
- **3949**: Subtree Inversion Sum II
- **3973**: Distinct Gate Paths to LCA
---

## Cách học đề xuất theo từng dạng

1. **Học lý thuyết dạng trước** — với mỗi dạng (A→P), đọc kỹ 2-3 bài "gốc" (cột cuối bảng tổng quan) trước, hiểu rõ:
    - Trạng thái `dp[...]` biểu diễn cái gì
    - Base case
    - Công thức chuyển trạng thái (transition)
    - Độ phức tạp và cách tối ưu (nếu cần)
2. **Làm 5-8 bài dễ/vừa cùng dạng** để quen "khuôn" trước khi sang bài khó.
3. **Bài khó trong mỗi dạng** thường là bản mở rộng (thêm chiều trạng thái, thêm ràng buộc `k`, thêm tối ưu bằng cấu trúc dữ liệu) — đây là lúc chuyển sang dạng P (tối ưu nâng cao).
4. Nhiều bài (nhất là dạng J - bitmask, I - tree DP) đòi hỏi đọc kỹ ràng buộc `n` để nhận diện: `n ≤ 20` gần như luôn là gợi ý bitmask.

---

## Bộ 50 bài test hỗn hợp (luyện tổng hợp sau khi học xong theo dạng)

Bộ này được chọn trải đều 17 dạng, sắp theo thứ tự gợi ý làm (từ dễ đến khó trong từng nhóm), để bạn tự kiểm tra xem đã nhận diện dạng nhanh và code đúng chưa — cố gắng **nhận diện dạng trong 1-2 phút đầu** trước khi đặt bút code.

### Digit DP
- **233**: Number of Digit One
- **902**: Numbers At Most N Given Digit Set

### Bitmask
- **526**: Beautiful Arrangement
- **847**: Shortest Path Visiting All Nodes
- **698**: Partition to K Equal Sum Subsets
- **1125**: Smallest Sufficient Team

### Tối ưu nâng cao
- **1696**: Jump Game VI

### DP cái túi
- **322**: Coin Change
- **518**: Coin Change II
- **416**: Partition Equal Subset Sum
- **494**: Target Sum
- **474**: Ones and Zeroes

### Graph DP
- **787**: Cheapest Flights Within K Stops
- **1786**: Number of Restricted Paths From First to Last Node

### Xác suất/kỳ vọng
- **688**: Knight Probability in Chessboard
- **837**: New 21 Game

### DP tuyến tính
- **70**: Climbing Stairs
- **198**: House Robber
- **213**: House Robber II
- **53**: Maximum Subarray
- **152**: Maximum Product Subarray

### Game theory
- **877**: Stone Game
- **486**: Predict the Winner

### DP lưới
- **62**: Unique Paths
- **64**: Minimum Path Sum
- **120**: Triangle
- **221**: Maximal Square

### State machine / Stock
- **121**: Best Time to Buy and Sell Stock
- **122**: Best Time to Buy and Sell Stock II
- **309**: Best Time to Buy and Sell Stock with Cooldown
- **714**: Best Time to Buy and Sell Stock with Transaction Fee

### DP khoảng
- **5**: Longest Palindromic Substring
- **516**: Longest Palindromic Subsequence
- **312**: Burst Balloons
- **1000**: Minimum Cost to Merge Stones

### DP hai chuỗi
- **1143**: Longest Common Subsequence
- **72**: Edit Distance
- **97**: Interleaving String
- **115**: Distinct Subsequences

### Đếm tổ hợp
- **96**: Unique Binary Search Trees

### LIS family
- **300**: Longest Increasing Subsequence
- **354**: Russian Doll Envelopes
- **673**: Number of Longest Increasing Subsequence

### Phân tách chuỗi
- **91**: Decode Ways
- **139**: Word Break
- **140**: Word Break II

### Tree DP
- **337**: House Robber III
- **124**: Binary Tree Maximum Path Sum
- **968**: Binary Tree Cameras
- **1372**: Longest ZigZag Path in a Binary Tree



**Tổng: 50 bài.**

### Gợi ý cách chạy bộ test này
- Đặt giới hạn thời gian mỗi bài (VD: Easy/Medium 20-25 phút, Hard 35-40 phút).
- Nếu quá giờ mà chưa ra hướng, quay lại đọc lại phần lý thuyết của dạng đó thay vì xem lời giải ngay.
- Sau khi làm xong 1 nhóm (VD nhóm D), tự viết lại 1 đoạn ngắn tóm tắt "công thức chuyển trạng thái chung" của dạng đó — cách này giúp nhớ dạng lâu hơn nhiều so với việc chỉ làm bài.