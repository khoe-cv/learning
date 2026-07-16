import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String problems= "5. Longest Palindromic Substring\n" +
                "10. Regular Expression Matching\n" +
                "22. Generate Parentheses\n" +
                "32. Longest Valid Parentheses\n" +
                "42. Trapping Rain Water\n" +
                "44. Wildcard Matching\n" +
                "45. Jump Game II\n" +
                "53. Maximum Subarray\n" +
                "55. Jump Game\n" +
                "62. Unique Paths\n" +
                "63. Unique Paths II\n" +
                "64. Minimum Path Sum\n" +
                "70. Climbing Stairs\n" +
                "72. Edit Distance\n" +
                "85. Maximal Rectangle\n" +
                "87. Scramble String\n" +
                "91. Decode Ways\n" +
                "95. Unique Binary Search Trees II\n" +
                "96. Unique Binary Search Trees\n" +
                "97. Interleaving String\n" +
                "115. Distinct Subsequences\n" +
                "118. Pascal's Triangle\n" +
                "119. Pascal's Triangle II\n" +
                "120. Triangle\n" +
                "121. Best Time to Buy and Sell Stock\n" +
                "122. Best Time to Buy and Sell Stock II\n" +
                "123. Best Time to Buy and Sell Stock III\n" +
                "124. Binary Tree Maximum Path Sum\n" +
                "131. Palindrome Partitioning\n" +
                "132. Palindrome Partitioning II\n" +
                "139. Word Break\n" +
                "140. Word Break II\n" +
                "152. Maximum Product Subarray\n" +
                "174. Dungeon Game\n" +
                "188. Best Time to Buy and Sell Stock IV\n" +
                "198. House Robber\n" +
                "213. House Robber II\n" +
                "221. Maximal Square\n" +
                "233. Number of Digit One\n" +
                "241. Different Ways to Add Parentheses\n" +
                "256. Paint House\n" +
                "264. Ugly Number II\n" +
                "265. Paint House II\n" +
                "276. Paint Fence\n" +
                "279. Perfect Squares\n" +
                "294. Flip Game II\n" +
                "300. Longest Increasing Subsequence\n" +
                "309. Best Time to Buy and Sell Stock with Cooldown\n" +
                "312. Burst Balloons\n" +
                "313. Super Ugly Number\n" +
                "322. Coin Change\n" +
                "329. Longest Increasing Path in a Matrix\n" +
                "333. Largest BST Subtree\n" +
                "337. House Robber III\n" +
                "338. Counting Bits\n" +
                "343. Integer Break\n" +
                "351. Android Unlock Patterns\n" +
                "354. Russian Doll Envelopes\n" +
                "357. Count Numbers with Unique Digits\n" +
                "361. Bomb Enemy\n" +
                "368. Largest Divisible Subset\n" +
                "375. Guess Number Higher or Lower II\n" +
                "376. Wiggle Subsequence\n" +
                "377. Combination Sum IV\n" +
                "392. Is Subsequence\n" +
                "396. Rotate Function\n" +
                "397. Integer Replacement\n" +
                "403. Frog Jump\n" +
                "410. Split Array Largest Sum\n" +
                "413. Arithmetic Slices\n" +
                "416. Partition Equal Subset Sum\n" +
                "418. Sentence Screen Fitting\n" +
                "435. Non-overlapping Intervals\n" +
                "446. Arithmetic Slices II - Subsequence\n" +
                "458. Poor Pigs\n" +
                "464. Can I Win\n" +
                "465. Optimal Account Balancing\n" +
                "466. Count The Repetitions\n" +
                "467. Unique Substrings in Wraparound String\n" +
                "471. Encode String with Shortest Length\n" +
                "472. Concatenated Words\n" +
                "473. Matchsticks to Square\n" +
                "474. Ones and Zeroes\n" +
                "486. Predict the Winner\n" +
                "487. Max Consecutive Ones II\n" +
                "488. Zuma Game\n" +
                "494. Target Sum\n" +
                "509. Fibonacci Number\n" +
                "514. Freedom Trail\n" +
                "516. Longest Palindromic Subsequence\n" +
                "518. Coin Change II\n" +
                "526. Beautiful Arrangement\n" +
                "542. 01 Matrix\n" +
                "546. Remove Boxes\n" +
                "552. Student Attendance Record II\n" +
                "553. Optimal Division\n" +
                "562. Longest Line of Consecutive One in Matrix\n" +
                "568. Maximum Vacation Days\n" +
                "576. Out of Boundary Paths\n" +
                "583. Delete Operation for Two Strings\n" +
                "600. Non-negative Integers without Consecutive Ones\n" +
                "629. K Inverse Pairs Array\n" +
                "634. Find the Derangement of An Array\n" +
                "638. Shopping Offers\n" +
                "639. Decode Ways II\n" +
                "646. Maximum Length of Pair Chain\n" +
                "647. Palindromic Substrings\n" +
                "650. 2 Keys Keyboard\n" +
                "651. 4 Keys Keyboard\n" +
                "656. Coin Path\n" +
                "664. Strange Printer\n" +
                "673. Number of Longest Increasing Subsequence\n" +
                "678. Valid Parenthesis String\n" +
                "688. Knight Probability in Chessboard\n" +
                "689. Maximum Sum of 3 Non-Overlapping Subarrays\n" +
                "691. Stickers to Spell Word\n" +
                "698. Partition to K Equal Sum Subsets\n" +
                "712. Minimum ASCII Delete Sum for Two Strings\n" +
                "714. Best Time to Buy and Sell Stock with Transaction Fee\n" +
                "718. Maximum Length of Repeated Subarray\n" +
                "727. Minimum Window Subsequence\n" +
                "730. Count Different Palindromic Subsequences\n" +
                "740. Delete and Earn\n" +
                "741. Cherry Pickup\n" +
                "746. Min Cost Climbing Stairs\n" +
                "750. Number Of Corner Rectangles\n" +
                "764. Largest Plus Sign\n" +
                "773. Sliding Puzzle\n" +
                "787. Cheapest Flights Within K Stops\n" +
                "788. Rotated Digits\n" +
                "790. Domino and Tromino Tiling\n" +
                "792. Number of Matching Subsequences\n" +
                "799. Champagne Tower\n" +
                "801. Minimum Swaps To Make Sequences Increasing\n" +
                "805. Split Array With Same Average\n" +
                "808. Soup Servings\n" +
                "813. Largest Sum of Averages\n" +
                "818. Race Car\n" +
                "823. Binary Trees With Factors\n" +
                "828. Count Unique Characters of All Substrings of a Given String\n" +
                "834. Sum of Distances in Tree\n" +
                "837. New 21 Game\n" +
                "838. Push Dominoes\n" +
                "845. Longest Mountain in Array\n" +
                "847. Shortest Path Visiting All Nodes\n" +
                "871. Minimum Number of Refueling Stops\n" +
                "873. Length of Longest Fibonacci Subsequence\n" +
                "877. Stone Game\n" +
                "879. Profitable Schemes\n" +
                "887. Super Egg Drop\n" +
                "894. All Possible Full Binary Trees\n" +
                "898. Bitwise ORs of Subarrays\n" +
                "902. Numbers At Most N Given Digit Set\n" +
                "903. Valid Permutations for DI Sequence\n" +
                "907. Sum of Subarray Minimums\n" +
                "913. Cat and Mouse\n" +
                "918. Maximum Sum Circular Subarray\n" +
                "920. Number of Music Playlists\n" +
                "926. Flip String to Monotone Increasing\n" +
                "931. Minimum Falling Path Sum\n" +
                "935. Knight Dialer\n" +
                "940. Distinct Subsequences II\n" +
                "943. Find the Shortest Superstring\n" +
                "956. Tallest Billboard\n" +
                "960. Delete Columns to Make Sorted III\n" +
                "964. Least Operators to Express Number\n" +
                "968. Binary Tree Cameras\n" +
                "975. Odd Even Jump\n" +
                "978. Longest Turbulent Subarray\n" +
                "983. Minimum Cost For Tickets\n" +
                "996. Number of Squareful Arrays\n" +
                "1000. Minimum Cost to Merge Stones\n" +
                "1012. Numbers With Repeated Digits\n" +
                "1014. Best Sightseeing Pair\n" +
                "1024. Video Stitching\n" +
                "1025. Divisor Game\n" +
                "1027. Longest Arithmetic Subsequence\n" +
                "1031. Maximum Sum of Two Non-Overlapping Subarrays\n" +
                "1035. Uncrossed Lines\n" +
                "1039. Minimum Score Triangulation of Polygon\n" +
                "1043. Partition Array for Maximum Sum\n" +
                "1048. Longest String Chain\n" +
                "1049. Last Stone Weight II\n" +
                "1062. Longest Repeating Substring\n" +
                "1066. Campus Bikes II\n" +
                "1067. Digit Count in Range\n" +
                "1092. Shortest Common Supersequence\n" +
                "1105. Filling Bookcase Shelves\n" +
                "1125. Smallest Sufficient Team\n" +
                "1130. Minimum Cost Tree From Leaf Values\n" +
                "1137. N-th Tribonacci Number\n" +
                "1139. Largest 1-Bordered Square\n" +
                "1140. Stone Game II\n" +
                "1143. Longest Common Subsequence\n" +
                "1147. Longest Chunked Palindrome Decomposition\n" +
                "1155. Number of Dice Rolls With Target Sum\n" +
                "1162. As Far from Land as Possible\n" +
                "1182. Shortest Distance to Target Color\n" +
                "1186. Maximum Subarray Sum with One Deletion\n" +
                "1187. Make Array Strictly Increasing\n" +
                "1191. K-Concatenation Maximum Sum\n" +
                "1216. Valid Palindrome III\n" +
                "1218. Longest Arithmetic Subsequence of Given Difference\n" +
                "1220. Count Vowels Permutation\n" +
                "1223. Dice Roll Simulation\n" +
                "1227. Airplane Seat Assignment Probability\n" +
                "1230. Toss Strange Coins\n" +
                "1235. Maximum Profit in Job Scheduling\n" +
                "1246. Palindrome Removal\n" +
                "1255. Maximum Score Words Formed by Letters\n" +
                "1259. Handshakes That Don't Cross\n" +
                "1262. Greatest Sum Divisible by Three\n" +
                "1269. Number of Ways to Stay in the Same Place After Some Steps\n" +
                "1277. Count Square Submatrices with All Ones\n" +
                "1278. Palindrome Partitioning III\n" +
                "1289. Minimum Falling Path Sum II\n" +
                "1301. Number of Paths with Max Score\n" +
                "1312. Minimum Insertion Steps to Make a String Palindrome\n" +
                "1320. Minimum Distance to Type a Word Using Two Fingers\n" +
                "1326. Minimum Number of Taps to Open to Water a Garden\n" +
                "1334. Find the City With the Smallest Number of Neighbors at a Threshold Distance\n" +
                "1335. Minimum Difficulty of a Job Schedule\n" +
                "1340. Jump Game V\n" +
                "1349. Maximum Students Taking Exam\n" +
                "1359. Count All Valid Pickup and Delivery Options\n" +
                "1363. Largest Multiple of Three\n" +
                "1372. Longest ZigZag Path in a Binary Tree\n" +
                "1373. Maximum Sum BST in Binary Tree\n" +
                "1387. Sort Integers by The Power Value\n" +
                "1388. Pizza With 3n Slices\n" +
                "1395. Count Number of Teams\n" +
                "1397. Find All Good Strings\n" +
                "1402. Reducing Dishes\n" +
                "1406. Stone Game III\n" +
                "1411. Number of Ways to Paint N × 3 Grid\n" +
                "1416. Restore The Array\n" +
                "1420. Build Array Where You Can Find The Maximum Exactly K Comparisons\n" +
                "1425. Constrained Subsequence Sum\n" +
                "1434. Number of Ways to Wear Different Hats to Each Other\n" +
                "1444. Number of Ways of Cutting a Pizza\n" +
                "1449. Form Largest Integer With Digits That Add up to Target\n" +
                "1458. Max Dot Product of Two Subsequences\n" +
                "1463. Cherry Pickup II\n" +
                "1467. Probability of a Two Boxes Having The Same Number of Distinct Balls\n" +
                "1473. Paint House III\n" +
                "1477. Find Two Non-overlapping Sub-arrays Each With Target Sum\n" +
                "1478. Allocate Mailboxes\n" +
                "1483. Kth Ancestor of a Tree Node\n" +
                "1493. Longest Subarray of 1's After Deleting One Element\n" +
                "1494. Parallel Courses II\n" +
                "1504. Count Submatrices With All Ones\n" +
                "1510. Stone Game IV\n" +
                "1524. Number of Sub-arrays With Odd Sum\n" +
                "1525. Number of Good Ways to Split a String\n" +
                "1526. Minimum Number of Increments on Subarrays to Form a Target Array\n" +
                "1531. String Compression II\n" +
                "1537. Get the Maximum Score\n" +
                "1547. Minimum Cost to Cut a Stick\n" +
                "1548. The Most Similar Path in a Graph\n" +
                "1553. Minimum Number of Days to Eat N Oranges\n" +
                "1563. Stone Game V\n" +
                "1567. Maximum Length of Subarray With Positive Product\n" +
                "1569. Number of Ways to Reorder Array to Get Same BST\n" +
                "1575. Count All Possible Routes\n" +
                "1578. Minimum Time to Make Rope Colorful\n" +
                "1594. Maximum Non Negative Product in a Matrix\n" +
                "1595. Minimum Cost to Connect Two Groups of Points\n" +
                "1611. Minimum One Bit Operations to Make Integers Zero\n" +
                "1617. Count Subtrees With Max Distance Between Cities\n" +
                "1621. Number of Sets of K Non-Overlapping Line Segments\n" +
                "1626. Best Team With No Conflicts\n" +
                "1638. Count Substrings That Differ by One Character\n" +
                "1639. Number of Ways to Form a Target String Given a Dictionary\n" +
                "1641. Count Sorted Vowel Strings\n" +
                "1643. Kth Smallest Instructions\n" +
                "1653. Minimum Deletions to Make String Balanced\n" +
                "1655. Distribute Repeating Integers\n" +
                "1659. Maximize Grid Happiness\n" +
                "1668. Maximum Repeating Substring\n" +
                "1671. Minimum Number of Removals to Make Mountain Array\n" +
                "1681. Minimum Incompatibility\n" +
                "1682. Longest Palindromic Subsequence II\n" +
                "1687. Delivering Boxes from Storage to Ports\n" +
                "1690. Stone Game VII\n" +
                "1691. Maximum Height by Stacking Cuboids\n" +
                "1692. Count Ways to Distribute Candies\n" +
                "1696. Jump Game VI\n" +
                "1714. Sum Of Special Evenly-Spaced Elements In Array\n" +
                "1723. Find Minimum Time to Finish All Jobs\n" +
                "1728. Cat and Mouse II\n" +
                "1735. Count Ways to Make Array With Product\n" +
                "1745. Palindrome Partitioning IV\n" +
                "1746. Maximum Subarray Sum After One Operation\n" +
                "1749. Maximum Absolute Sum of Any Subarray\n" +
                "1751. Maximum Number of Events That Can Be Attended II\n" +
                "1755. Closest Subsequence Sum\n" +
                "1770. Maximum Score from Performing Multiplication Operations\n" +
                "1771. Maximize Palindrome Length From Subsequences\n" +
                "1774. Closest Dessert Cost\n" +
                "1786. Number of Restricted Paths From First to Last Node\n" +
                "1787. Make the XOR of All Segments Equal to Zero\n" +
                "1799. Maximize Score After N Operations\n" +
                "1815. Maximum Number of Groups Getting Fresh Donuts\n" +
                "1824. Minimum Sideway Jumps\n" +
                "1857. Largest Color Value in a Directed Graph\n" +
                "1866. Number of Ways to Rearrange Sticks With K Sticks Visible\n" +
                "1871. Jump Game VII\n" +
                "1872. Stone Game VIII\n" +
                "1879. Minimum XOR Sum of Two Arrays\n" +
                "1883. Minimum Skips to Arrive at Meeting On Time\n" +
                "1884. Egg Drop With 2 Eggs and N Floors\n" +
                "1888. Minimum Number of Flips to Make the Binary String Alternating\n" +
                "1896. Minimum Cost to Change the Final Value of Expression\n" +
                "1900. The Earliest and Latest Rounds Where Players Compete\n" +
                "1908. Game of Nim\n" +
                "1911. Maximum Alternating Subsequence Sum\n" +
                "1916. Count Ways to Build Rooms in an Ant Colony\n" +
                "1928. Minimum Cost to Reach Destination in Time\n" +
                "1931. Painting a Grid With Three Different Colors\n" +
                "1937. Maximum Number of Points with Cost\n" +
                "1947. Maximum Compatibility Score Sum\n" +
                "1955. Count Number of Special Subsequences\n" +
                "1959. Minimum Total Space Wasted With K Resizing Operations\n" +
                "1976. Number of Ways to Arrive at Destination\n" +
                "1977. Number of Ways to Separate Numbers\n" +
                "1981. Minimize the Difference Between Target and Chosen Elements\n" +
                "1986. Minimum Number of Work Sessions to Finish the Tasks\n" +
                "1987. Number of Unique Good Subsequences\n" +
                "1994. The Number of Good Subsets\n" +
                "1997. First Day Where You Have Been in All the Rooms\n" +
                "2002. Maximum Product of the Length of Two Palindromic Subsequences\n" +
                "2003. Smallest Missing Genetic Value in Each Subtree\n" +
                "2005. Subtree Removal Game with Fibonacci Tree\n" +
                "2008. Maximum Earnings From Taxi\n" +
                "2019. The Score of Students Solving Math Expression\n" +
                "2035. Partition Array Into Two Arrays to Minimize Sum Difference\n" +
                "2036. Maximum Alternating Subarray Sum\n" +
                "2050. Parallel Courses III\n" +
                "2052. Minimum Cost to Separate Sentence Into Rows\n" +
                "2054. Two Best Non-Overlapping Events\n" +
                "2060. Check if an Original String Exists Given Two Encoded Strings\n" +
                "2063. Vowels of All Substrings\n" +
                "2086. Minimum Number of Food Buckets to Feed the Hamsters\n" +
                "2088. Count Fertile Pyramids in a Land\n" +
                "2100. Find Good Days to Rob the Bank\n" +
                "2110. Number of Smooth Descent Periods of a Stock\n" +
                "2127. Maximum Employees to Be Invited to a Meeting\n" +
                "2140. Solving Questions With Brainpower\n" +
                "2143. Choose Numbers From Two Arrays in Range\n" +
                "2147. Number of Ways to Divide a Long Corridor\n" +
                "2152. Minimum Number of Lines to Cover Points\n" +
                "2163. Minimum Difference in Sums After Removal of Elements\n" +
                "2167. Minimum Time to Remove All Cars Containing Illegal Goods\n" +
                "2172. Maximum AND Sum of Array\n" +
                "2184. Number of Ways to Build Sturdy Brick Wall\n" +
                "2188. Minimum Time to Finish the Race\n" +
                "2189. Number of Ways to Build House of Cards\n" +
                "2209. Minimum White Tiles After Covering With Carpets\n" +
                "2218. Maximum Value of K Coins From Piles\n" +
                "2222. Number of Ways to Select Buildings\n" +
                "2247. Maximum Cost of Trip With K Highways\n" +
                "2262. Total Appeal of A String\n" +
                "2263. Make Array Non-decreasing or Non-increasing\n" +
                "2266. Count Number of Texts\n" +
                "2267. Check if There Is a Valid Parentheses String Path\n" +
                "2272. Substring With Largest Variance\n" +
                "2289. Steps to Make Array Non-decreasing\n" +
                "2291. Maximum Profit From Trading Stocks\n" +
                "2297. Jump Game VIII\n" +
                "2304. Minimum Path Cost in a Grid\n" +
                "2305. Fair Distribution of Cookies\n" +
                "2310. Sum of Numbers With Units Digit K\n" +
                "2311. Longest Binary Subsequence Less Than or Equal to K\n" +
                "2312. Selling Pieces of Wood\n" +
                "2313. Minimum Flips in Binary Tree to Get Result\n" +
                "2318. Number of Distinct Roll Sequences\n" +
                "2320. Count Number of Ways to Place Houses\n" +
                "2321. Maximum Score Of Spliced Array\n" +
                "2327. Number of People Aware of a Secret\n" +
                "2328. Number of Increasing Paths in a Grid\n" +
                "2338. Count the Number of Ideal Arrays\n" +
                "2355. Maximum Number of Books You Can Take\n" +
                "2361. Minimum Costs Using the Train Line\n" +
                "2369. Check if There is a Valid Partition For The Array\n" +
                "2370. Longest Ideal Subsequence\n" +
                "2376. Count Special Integers\n" +
                "2378. Choose Edges to Maximize Score in a Tree\n" +
                "2380. Time Needed to Rearrange a Binary String\n" +
                "2393. Count Strictly Increasing Subarrays\n" +
                "2400. Number of Ways to Reach a Position After Exactly k Steps\n" +
                "2403. Minimum Time to Kill All Monsters\n" +
                "2407. Longest Increasing Subsequence II\n" +
                "2420. Find All Good Indices\n" +
                "2430. Maximum Deletions on a String\n" +
                "2431. Maximize Total Tastiness of Purchased Fruits\n" +
                "2435. Paths in Matrix Whose Sum Is Divisible by K\n" +
                "2436. Minimum Split Into Subarrays With GCD Greater Than One\n" +
                "2439. Minimize Maximum of Array\n" +
                "2463. Minimum Total Distance Traveled\n" +
                "2464. Minimum Subarrays in a Valid Split\n" +
                "2466. Count Ways To Build Good Strings\n" +
                "2472. Maximum Number of Non-overlapping Palindrome Substrings\n" +
                "2478. Number of Beautiful Partitions\n" +
                "2484. Count Palindromic Subsequences\n" +
                "2495. Number of Subarrays Having Even Product\n" +
                "2501. Longest Square Streak in an Array\n" +
                "2510. Check if There is a Path With Equal Number of 0's And 1's\n" +
                "2518. Number of Great Partitions\n" +
                "2522. Partition String Into Substrings With Values at Most K\n" +
                "2533. Number of Good Binary Strings\n" +
                "2538. Difference Between Maximum and Minimum Price Sum\n" +
                "2547. Minimum Cost to Split an Array\n" +
                "2552. Count Increasing Quadruplets\n" +
                "2556. Disconnect Path in a Binary Matrix by at Most One Flip\n" +
                "2560. House Robber IV\n" +
                "2571. Minimum Operations to Reduce an Integer to 0\n" +
                "2572. Count the Number of Square-Free Subsets\n" +
                "2573. Find the String with LCP\n" +
                "2581. Count Number of Possible Root Nodes\n" +
                "2585. Number of Ways to Earn Points\n" +
                "2597. The Number of Beautiful Subsets\n" +
                "2606. Find the Substring With Maximum Cost\n" +
                "2616. Minimize the Maximum Difference of Pairs\n" +
                "2617. Minimum Number of Visited Cells in a Grid\n" +
                "2638. Count the Number of K-Free Subsets\n" +
                "2645. Minimum Additions to Make Valid String\n" +
                "2646. Minimize the Total Price of the Trips\n" +
                "2673. Make Costs of Paths Equal in a Binary Tree\n" +
                "2681. Power of Heroes\n" +
                "2684. Maximum Number of Moves in a Grid\n" +
                "2707. Extra Characters in a String\n" +
                "2708. Maximum Strength of a Group\n" +
                "2712. Minimum Cost to Make All Characters Equal\n" +
                "2713. Maximum Strictly Increasing Cells in a Matrix\n" +
                "2719. Count of Integers\n" +
                "2741. Special Permutations\n" +
                "2742. Painting the Walls\n" +
                "2745. Construct the Longest New String\n" +
                "2746. Decremental String Concatenation\n" +
                "2750. Ways to Split Array Into Good Subarrays\n" +
                "2767. Partition String Into Minimum Beautiful Substrings\n" +
                "2770. Maximum Number of Jumps to Reach the Last Index\n" +
                "2771. Longest Non-decreasing Subarray From Two Arrays\n" +
                "2786. Visit Array Positions to Maximize Score\n" +
                "2787. Ways to Express an Integer as Sum of Powers\n" +
                "2801. Count Stepping Numbers in Range\n" +
                "2809. Minimum Time to Make Array Sum At Most x\n" +
                "2811. Check if it is Possible to Split Array\n" +
                "2826. Sorting Three Groups\n" +
                "2827. Number of Beautiful Integers in the Range\n" +
                "2830. Maximize the Profit as the Salesman\n" +
                "2836. Maximize Value of Function in a Ball Passing Game\n" +
                "2846. Minimum Edge Weight Equilibrium Queries in a Tree\n" +
                "2850. Minimum Moves to Spread Stones Over Grid\n" +
                "2851. String Transformation\n" +
                "2858. Minimum Edge Reversals So Every Node Is Reachable\n" +
                "2867. Count Valid Paths in a Tree\n" +
                "2876. Count Visited Nodes in a Directed Graph\n" +
                "2892. Minimizing Array After Replacing Pairs With Their Product\n" +
                "2896. Apply Operations to Make Two Strings Equal\n" +
                "2900. Longest Unequal Adjacent Groups Subsequence I\n" +
                "2901. Longest Unequal Adjacent Groups Subsequence II\n" +
                "2902. Count of Sub-Multisets With Bounded Sum\n" +
                "2911. Minimum Changes to Make K Semi-palindromes\n" +
                "2912. Number of Ways to Reach Destination in the Grid\n" +
                "2915. Length of the Longest Subsequence That Sums to Target\n" +
                "2919. Minimum Increment Operations to Make Array Beautiful\n" +
                "2920. Maximum Points After Collecting Coins From All Nodes\n" +
                "2925. Maximum Score After Applying Operations on a Tree\n" +
                "2926. Maximum Balanced Subsequence Sum\n" +
                "2930. Number of Strings Which Can Be Rearranged to Contain Substring\n" +
                "2944. Minimum Number of Coins for Fruits\n" +
                "2945. Find Maximum Non-decreasing Array Length\n" +
                "2957. Remove Adjacent Almost-Equal Characters\n" +
                "2969. Minimum Number of Coins for Fruits II\n" +
                "2973. Find Number of Coins to Place in Tree Nodes\n" +
                "2977. Minimum Cost to Convert String II\n" +
                "2979. Most Expensive Item That Can Not Be Bought\n" +
                "2992. Number of Self-Divisible Permutations\n" +
                "2998. Minimum Number of Operations to Make X and Y Equal\n" +
                "2999. Count the Number of Powerful Integers\n" +
                "3003. Maximize the Number of Partitions After Operations\n" +
                "3004. Maximum Subtree of the Same Color\n" +
                "3007. Maximum Number That Sum of the Prices Is Less Than or Equal to K\n" +
                "3018. Maximum Number of Removal Queries That Can Be Processed I\n" +
                "3032. Count Numbers With Unique Digits II\n" +
                "3040. Maximum Number of Operations With the Same Score II\n" +
                "3041. Maximize Consecutive Elements in an Array After Modification\n" +
                "3068. Find the Maximum Sum of Node Values\n" +
                "3077. Maximum Strength of K Disjoint Subarrays\n" +
                "3082. Find the Sum of the Power of All Subsequences\n" +
                "3098. Find the Sum of Subsequence Powers\n" +
                "3117. Minimum Sum of Values by Dividing Array\n" +
                "3122. Minimum Number of Operations to Satisfy Conditions\n" +
                "3129. Find All Possible Stable Binary Arrays I\n" +
                "3130. Find All Possible Stable Binary Arrays II\n" +
                "3135. Equalize Strings by Adding or Removing Characters at Ends\n" +
                "3144. Minimum Substring Partition of Equal Character Frequency\n" +
                "3147. Taking Maximum Energy From the Mystic Dungeon\n" +
                "3148. Maximum Difference Score in a Grid\n" +
                "3149. Find the Minimum Cost Array Permutation\n" +
                "3154. Find Number of Ways to Reach the K-th Stair\n" +
                "3165. Maximum Sum of Subsequence With Non-adjacent Elements\n" +
                "3176. Find the Maximum Length of a Good Subsequence I\n" +
                "3177. Find the Maximum Length of a Good Subsequence II\n" +
                "3180. Maximum Total Reward Using Operations I\n" +
                "3181. Maximum Total Reward Using Operations II\n" +
                "3183. The Number of Ways to Make the Sum\n" +
                "3186. Maximum Total Damage With Spell Casting\n" +
                "3192. Minimum Operations to Make Binary Array Elements Equal to One II\n" +
                "3193. Count the Number of Inversions\n" +
                "3196. Maximize Total Cost of Alternating Subarrays\n" +
                "3201. Find the Maximum Length of Valid Subsequence I\n" +
                "3202. Find the Maximum Length of Valid Subsequence II\n" +
                "3205. Maximum Array Hopping Score I\n" +
                "3213. Construct String with Minimum Cost\n" +
                "3218. Minimum Cost for Cutting Cake I\n" +
                "3225. Maximum Score From Grid Operations\n" +
                "3229. Minimum Operations to Make Array Equal to Target\n" +
                "3241. Time Taken to Mark All Nodes\n" +
                "3247. Number of Subsequences with Odd Sum\n" +
                "3250. Find the Count of Monotonic Pairs I\n" +
                "3251. Find the Count of Monotonic Pairs II\n" +
                "3256. Maximum Value Sum by Placing Three Rooks I\n" +
                "3257. Maximum Value Sum by Placing Three Rooks II\n" +
                "3259. Maximum Energy Boost From Two Drinks\n" +
                "3260. Find the Largest Palindrome Divisible by K\n" +
                "3269. Constructing Two Increasing Arrays\n" +
                "3276. Select Cells in Grid With Maximum Score\n" +
                "3277. Maximum XOR Score Subarray Queries\n" +
                "3284. Sum of Consecutive Subarrays\n" +
                "3287. Find the Maximum Sequence Value of Array\n" +
                "3290. Maximum Multiplication Score\n" +
                "3291. Minimum Number of Valid Strings to Form Target I\n" +
                "3292. Minimum Number of Valid Strings to Form Target II\n" +
                "3299. Sum of Consecutive Subsequences\n" +
                "3302. Find the Lexicographically Smallest Valid Sequence\n" +
                "3316. Find Maximum Removals From Source String\n" +
                "3317. Find the Number of Possible Ways for an Event\n" +
                "3320. Count The Number of Winning Sequences\n" +
                "3332. Maximum Points Tourist Can Earn\n" +
                "3333. Find the Original Typed String II\n" +
                "3335. Total Characters in String After Transformations I\n" +
                "3336. Find the Number of Subsequences With Equal GCD\n" +
                "3337. Total Characters in String After Transformations II\n" +
                "3339. Find the Number of K-Even Arrays\n" +
                "3343. Count Number of Balanced Permutations\n" +
                "3351. Sum of Good Subsequences\n" +
                "3352. Count K-Reducible Numbers Less Than N\n" +
                "3363. Find the Maximum Number of Fruits Collected\n" +
                "3366. Minimum Array Sum\n" +
                "3367. Maximize Sum of Weights after Edge Removals\n" +
                "3376. Minimum Time to Break Locks I\n" +
                "3388. Count Beautiful Splits in an Array\n" +
                "3389. Minimum Operations to Make Character Frequencies Equal\n" +
                "3393. Count Paths With the Given XOR Value\n" +
                "3409. Longest Subsequence With Decreasing Adjacent Difference\n" +
                "3410. Maximize Subarray Sum After Removing All Occurrences of One Element\n" +
                "3414. Maximum Score of Non-overlapping Intervals\n" +
                "3418. Maximum Amount of Money Robot Can Earn\n" +
                "3428. Maximum and Minimum Sums of at Most Size K Subsequences\n" +
                "3429. Paint House IV\n" +
                "3434. Maximum Frequency After Subarray Operation\n" +
                "3441. Minimum Cost Good Caption\n" +
                "3444. Minimum Increments for Target Multiples in an Array\n" +
                "3448. Count Substrings Divisible By Last Digit\n" +
                "3458. Select K Disjoint Special Substrings\n" +
                "3459. Length of Longest V-Shaped Diagonal Segment\n" +
                "3466. Maximum Coin Collection\n" +
                "3469. Find Minimum Cost to Remove Array Elements\n" +
                "3472. Longest Palindromic Subsequence After at Most K Operations\n" +
                "3473. Sum of K Subarrays With Length at Least M\n" +
                "3489. Zero Array Transformation IV\n" +
                "3490. Count Beautiful Numbers\n" +
                "3500. Minimum Cost to Divide Array Into Subarrays\n" +
                "3503. Longest Palindrome After Substring Concatenation I\n" +
                "3504. Longest Palindrome After Substring Concatenation II\n" +
                "3505. Minimum Operations to Make Elements Within K Subarrays Equal\n" +
                "3509. Maximum Product of Subsequences With an Alternating Sum Equal to K\n" +
                "3519. Count Numbers with Non-Decreasing Digits\n" +
                "3524. Find X Value of Array I\n" +
                "3530. Maximum Profit from Valid Topological Order in DAG\n" +
                "3533. Concatenated Divisibility\n" +
                "3534. Path Existence Queries in a Graph II\n" +
                "3538. Merge Operations for Minimum Travel Time\n" +
                "3539. Find Sum of Array Product of Magical Sequences\n" +
                "3543. Maximum Weighted K-Edge Path\n" +
                "3544. Subtree Inversion Sum\n" +
                "3553. Minimum Weighted Subgraph With the Required Paths II\n" +
                "3557. Find Maximum Number of Non Intersecting Substrings\n" +
                "3559. Number of Ways to Assign Edge Weights II\n" +
                "3562. Maximum Profit from Trading Stocks with Discounts\n" +
                "3563. Lexicographically Smallest String After Adjacent Removals\n" +
                "3573. Best Time to Buy and Sell Stock V\n" +
                "3575. Maximum Good Subtree Score\n" +
                "3578. Count Partitions With Max-Min Difference at Most K\n" +
                "3579. Minimum Steps to Convert String with Operations\n" +
                "3585. Find Weighted Median Node in Tree\n" +
                "3592. Inverse Coin Change\n" +
                "3593. Minimum Increments to Equalize Leaf Paths\n" +
                "3599. Partition Array to Minimize XOR\n" +
                "3603. Minimum Cost Path with Alternating Directions II\n" +
                "3610. Minimum Number of Primes to Sum to Target\n" +
                "3615. Longest Palindromic Path in Graph\n" +
                "3620. Network Recovery Pathways\n" +
                "3621. Number of Integers With Popcount-Depth Equal to K I\n" +
                "3628. Maximum Number of Subsequences After One Inserting\n" +
                "3638. Maximum Balanced Shipments\n" +
                "3640. Trionic Array II\n" +
                "3647. Maximum Weight in Two Bags\n" +
                "3651. Minimum Cost Path with Teleportations\n" +
                "3654. Minimum Sum After Divisible Sum Deletions\n" +
                "3660. Jump Game IX\n" +
                "3661. Maximum Walls Destroyed by Robots\n" +
                "3665. Twisted Mirror Path Count\n" +
                "3670. Maximum Product of Two Integers With No Common Bits\n" +
                "3685. Subsequence Sum After Capping Elements\n" +
                "3686. Number of Stable Subsequences\n" +
                "3693. Climbing Stairs II\n" +
                "3699. Number of ZigZag Arrays I\n" +
                "3700. Number of ZigZag Arrays II\n" +
                "3704. Count No-Zero Pairs That Sum to N\n" +
                "3717. Minimum Operations to Make the Array Beautiful\n" +
                "3725. Count Ways to Choose Coprime Integers from Rows\n" +
                "3738. Longest Non-Decreasing Subarray After Replacing at Most One Element\n" +
                "3742. Maximum Path Score in a Grid\n" +
                "3743. Maximize Cyclic Partition Score\n" +
                "3747. Count Distinct Integers After Removing Zeros\n" +
                "3751. Total Waviness of Numbers in Range I\n" +
                "3753. Total Waviness of Numbers in Range II\n" +
                "3757. Number of Effective Subsequences\n" +
                "3772. Maximum Subgraph Score in a Tree\n" +
                "3791. Number of Balanced Integers in a Range\n" +
                "3797. Count Routes to Climb a Rectangular Grid\n" +
                "3801. Minimum Cost to Merge Sorted Lists\n" +
                "3811. Number of Alternating XOR Partitions\n" +
                "3826. Minimum Partition Score\n" +
                "3830. Longest Alternating Subarray After Removing At Most One Element\n" +
                "3836. Maximum Score Using Exactly K Pairs\n" +
                "3840. House Robber V\n" +
                "3844. Longest Almost-Palindromic Substring\n" +
                "3850. Count Sequences to K\n" +
                "3857. Minimum Cost to Split into Ones\n" +
                "3869. Count Fancy Numbers in a Range\n" +
                "3877. Minimum Removals to Achieve Target XOR\n" +
                "3882. Minimum XOR Path in a Grid\n" +
                "3883. Count Non Decreasing Arrays With Given Digit Sums\n" +
                "3891. Minimum Increase to Maximize Special Indices\n" +
                "3892. Minimum Operations to Achieve At Least K Peaks\n" +
                "3906. Count Good Integers on a Grid Path\n" +
                "3915. Maximum Sum of Alternating Subsequence With Distance at Least K\n" +
                "3916. Number of ZigZag Arrays III\n" +
                "3929. Minimum Partition Score II\n" +
                "3938. Maximum Path Intersection Sum in a Grid\n" +
                "3939. Count Non Adjacent Subsets in a Rooted Tree\n" +
                "3946. Maximum Number of Items From Sale I\n" +
                "3949. Subtree Inversion Sum II\n" +
                "3952. Maximum Total Value of Covered Indices\n" +
                "3954. Sum of Compatible Numbers in Range I\n" +
                "3956. Maximum Sum of M Non-Overlapping Subarrays I\n" +
                "3957. Maximum Sum of M Non-Overlapping Subarrays II\n" +
                "3973. Distinct Gate Paths to LCA\n" +
                "3976. Maximum Subarray Sum After Multiplier\n" +
                "3977. Minimum Time to Reach Target With Limited Power\n";
        Pattern pPattern= Pattern.compile("^(\\d+)\\.\\s*(.+?)\\s*$");
        Map<String, List<Integer>> categories= new HashMap<>();
        categories.put("DP tuyến tính 1D", List.of(42, 45, 53, 55, 70, 152, 198, 213, 264, 276, 313, 338, 376, 396, 397, 403, 413, 418, 487, 509, 514, 552, 650, 651, 656, 689, 740, 746, 790, 801, 818, 845, 871, 903, 907, 918, 926, 935, 975, 978, 983, 1014, 1024, 1031, 1043, 1105, 1137, 1186, 1191, 1220, 1223, 1262, 1269, 1320, 1326, 1340, 1363, 1387, 1395, 1402, 1411, 1416, 1420, 1477, 1493, 1524, 1525, 1526, 1531, 1537, 1553, 1567, 1575, 1578, 1611, 1621, 1638, 1641, 1653, 1668, 1687, 1692, 1714, 1746, 1749, 1787, 1824, 1871, 1883, 1888, 1911, 1931, 1955, 1997, 2008, 2036, 2052, 2063, 2086, 2100, 2110, 2140, 2147, 2163, 2167, 2184, 2209, 2222, 2262, 2263, 2266, 2272, 2289, 2297, 2310, 2318, 2320, 2321, 2327, 2361, 2369, 2380, 2393, 2400, 2420, 2430, 2436, 2439, 2463, 2464, 2478, 2495, 2522, 2533, 2547, 2560, 2571, 2606, 2645, 2681, 2712, 2745, 2746, 2750, 2770, 2771, 2786, 2811, 2892, 2896, 2900, 2919, 2930, 2944, 2957, 3018, 3040, 3041, 3129, 3130, 3147, 3154, 3180, 3181, 3192, 3193, 3196, 3201, 3202, 3205, 3229, 3256, 3257, 3269, 3284, 3290, 3291, 3299, 3302, 3316, 3333, 3335, 3339, 3388, 3389, 3410, 3434, 3441, 3448, 3458, 3469, 3473, 3500, 3505, 3524, 3557, 3579, 3599, 3628, 3638, 3640, 3660, 3686, 3693, 3699, 3717, 3811, 3826, 3830, 3850, 3891, 3892, 3916, 3929, 3952, 3956, 3976));
        categories.put("DP trên lưới/ma trận (Grid DP)", List.of(62, 63, 64, 85, 120, 174, 221, 329, 361, 542, 562, 576, 741, 764, 799, 931, 1139, 1162, 1277, 1289, 1301, 1463, 1504, 1594, 2088, 2267, 2304, 2328, 2435, 2510, 2556, 2617, 2684, 2713, 3122, 3148, 3225, 3332, 3363, 3393, 3418, 3459, 3603, 3651, 3665, 3742, 3797, 3882, 3906, 3938));
        categories.put("DP khoảng (Interval DP)", List.of(5, 87, 131, 132, 241, 312, 375, 435, 471, 516, 546, 553, 646, 647, 664, 730, 813, 887, 1000, 1039, 1130, 1147, 1216, 1246, 1278, 1312, 1335, 1388, 1478, 1547, 1563, 1682, 1690, 1745, 1770, 1771, 1872, 1896, 2019, 2312, 2472, 2484, 2911, 3077, 3218, 3277, 3472, 3503, 3504, 3538, 3563, 3743, 3801, 3844, 3857));
        categories.put("DP cái túi (Knapsack: 0/1, Unbounded, Subset-Sum)", List.of(279, 322, 343, 377, 416, 474, 494, 518, 638, 805, 879, 956, 1049, 1155, 1230, 1449, 1735, 1774, 1799, 2143, 2188, 2189, 2218, 2291, 2311, 2431, 2466, 2518, 2585, 2708, 2742, 2787, 2809, 2902, 2915, 2979, 3082, 3098, 3183, 3317, 3336, 3343, 3366, 3489, 3509, 3592, 3610, 3647, 3685, 3725, 3757, 3836, 3877, 3883, 3946, 3954));
        categories.put("DP hai chuỗi (LCS / Edit Distance family)", List.of(10, 44, 72, 97, 115, 583, 712, 718, 727, 1035, 1062, 1092, 1143, 1187, 1458, 1639, 2060, 3135));
        categories.put("DP dãy con tăng (LIS family)", List.of(300, 354, 368, 446, 673, 960, 1027, 1048, 1218, 1626, 1671, 1691, 2370, 2407, 2501, 2552, 2826, 2901, 3098, 3176, 3177, 3250, 3251, 3351, 3409, 3654, 3738, 3757));
        categories.put("DP phân tách chuỗi (String Segmentation)", List.of(91, 139, 140, 467, 472, 639, 678, 940, 1977, 1987, 2707, 2767, 2977, 3144, 3213));
        categories.put("DP trạng thái máy (State Machine — chủ yếu bài Stock)", List.of(121, 122, 123, 188, 256, 265, 309, 714, 1473, 3259, 3429, 3466, 3562, 3573));
        categories.put("DP trên cây (Tree DP)", List.of(124, 333, 337, 834, 968, 1372, 1373, 1483, 1916, 2003, 2005, 2050, 2127, 2313, 2378, 2538, 2581, 2646, 2673, 2846, 2858, 2867, 2920, 2925, 2973, 3004, 3068, 3241, 3367, 3543, 3544, 3559, 3575, 3585, 3593, 3772, 3840, 3939, 3949, 3973));
        categories.put(" DP bitmask", List.of(473, 526, 638, 691, 698, 773, 847, 943, 996, 1066, 1125, 1255, 1349, 1434, 1444, 1595, 1655, 1659, 1681, 1723, 1799, 1815, 1879, 1900, 1947, 1986, 1994, 2002, 2035, 2152, 2172, 2247, 2305, 2403, 2741, 2850, 2992, 3149, 3276, 3287, 3376, 3444, 3530, 3533, 3539, 3670));
        categories.put("DP chữ số / đếm số theo tính chất (Digit DP)", List.of(233, 351, 357, 600, 788, 902, 1012, 1067, 1397, 2338, 2376, 2719, 2801, 2827, 2999, 3007, 3032, 3260, 3352, 3490, 3519, 3621, 3704, 3747, 3751, 3753, 3791, 3869, 3906));
        categories.put("DP trò chơi (Game Theory / Minimax)", List.of(294, 464, 486, 877, 913, 1025, 1140, 1406, 1510, 1728, 1908, 3320));
        categories.put("DP xác suất / kỳ vọng", List.of(688, 808, 837, 1227, 1230, 1467));
        categories.put("DP trên đồ thị / DAG (kết hợp Dijkstra, Topo sort)", List.of(568, 787, 1334, 1548, 1786, 1857, 1928, 1976, 2876, 3534, 3553, 3615, 3620, 3977));
        categories.put("DP đếm tổ hợp (Catalan, Stirling, xây cấu trúc)", List.of(95, 96, 118, 119, 629, 634, 823, 894, 920, 1259, 1359, 1569, 1643, 1866));
        categories.put("DP tối ưu nâng cao (deque đơn điệu / DP + binary search / segment tree / Fenwick)", List.of(410, 1235, 1425, 1696, 1751, 1937, 2054, 2355, 2617, 2926, 2945, 2969, 3117, 3165, 3186, 3292, 3337, 3414, 3661, 3700, 3915, 3957));
        categories.put("Khác / hỗn hợp (backtracking + memo đặc thù, khó xếp dạng)", List.of(458, 465, 466, 488, 750, 792, 828, 898, 964, 1182, 2573));
        Pattern pattern = Pattern.compile("^([^\\(:]+).*?(\\d+(?:,\\s*\\d+)*)$");
        Map<String, List<Integer>> categories1= new HashMap<>();
        String text= "Nhóm A — DP tuyến tính (5 bài): 70, 198, 213, 53, 152\n" +
                "Nhóm B — DP lưới (4 bài): 62, 64, 120, 221\n" +
                "Nhóm C — DP khoảng (4 bài): 5, 516, 312, 1000\n" +
                "Nhóm D — DP cái túi (5 bài): 322, 518, 416, 494, 474\n" +
                "Nhóm E — DP hai chuỗi (4 bài): 1143, 72, 97, 115\n" +
                "Nhóm F — LIS family (3 bài): 300, 354, 673\n" +
                "Nhóm G — Phân tách chuỗi (3 bài): 91, 139, 140\n" +
                "Nhóm H — State machine / Stock (4 bài): 121, 122, 309, 714\n" +
                "Nhóm I — Tree DP (4 bài): 337, 124, 968, 1372\n" +
                "Nhóm J — Bitmask (4 bài): 526, 847, 698, 1125\n" +
                "Nhóm K — Digit DP (2 bài): 233, 902\n" +
                "Nhóm L — Game theory (2 bài): 877, 486\n" +
                "Nhóm M — Xác suất/kỳ vọng (2 bài): 688, 837\n" +
                "Nhóm N — Graph DP (2 bài): 787, 1786\n" +
                "Nhóm O — Đếm tổ hợp (1 bài): 96\n" +
                "Nhóm P — Tối ưu nâng cao (1 bài): 1696";
        List<String> rawStrings= Arrays.stream(text.split("\n")).map(t->t.substring(8)).toList();
        for (String raw : rawStrings) {
            Matcher matcher = pattern.matcher(raw.trim());

            if (matcher.find()) {
                // Lấy và làm sạch Key (ví dụ: "DP lưới")
                String key = matcher.group(1).trim();

                // Lấy chuỗi chứa các con số (ví dụ: "62, 64, 120, 221")
                String numbersPart = matcher.group(2);

                // Tách các con số bằng dấu phẩy và chuyển thành List<Integer>
                List<Integer> values = new ArrayList<>();
                for (String numStr : numbersPart.split(",\\s*")) {
                    values.add(Integer.parseInt(numStr.trim()));
                }

                // Đưa vào Map
                categories1.put(key, values);
            }
        }
        Map<Integer, String> problemsMap= new HashMap<>();
        for(String raw: Arrays.stream(problems.split("\n")).toList()){
            Matcher matcher= pPattern.matcher(raw);
            if(matcher.find()){
                String problemsId = matcher.group(1).trim();
                String problemsName = matcher.group(2);
                problemsMap.put(Integer.parseInt(problemsId.trim()), problemsName);
            }
        }
        try{

        exportMarkdown(
                "homework.md",
                "Homework",
                categories,
                problemsMap
        );

        exportMarkdown(
                "test.md",
                "Test",
                categories1,
                problemsMap
        );
        }catch (Exception e){

        }
    }
    static class Problem{
        private Integer id;
        private String name;
        public Integer getId(){return id;}
        public String getName(){return name;}
        public Problem(Integer id, String name){this.id=id; this.name=name;}
    }
    public static void exportMarkdown(
            String fileName,
            String title,
            Map<String, List<Integer>> categories,
            Map<Integer, String> problemsMap) throws IOException {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            writer.println("# " + title);
            writer.println();

            for (Map.Entry<String, List<Integer>> entry : categories.entrySet()) {
                writer.println("## " + entry.getKey());

                for (Integer id : entry.getValue()) {
                    Problem problem = new Problem(id, problemsMap.get(id));
                    writer.printf("- **%d**: %s%n", problem.getId(), problem.getName());
                }

                writer.println();
            }
        }
    }
}