<h2><a href="https://leetcode.com/problems/top-k-frequent-elements">347. Top K Frequent Elements</a></h2><h3>Medium</h3><hr><p>Given an integer array <code>nums</code> and an integer <code>k</code>, return <em>the</em> <code>k</code> <em>most frequent elements</em>. You may return the answer in <strong>any order</strong>.</p>

<p>&nbsp;</p>
<p><strong class="example">Example 1:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,1,1,2,2,3], k = 2</span></p>

<p><strong>Output:</strong> <span class="example-io">[1,2]</span></p>
</div>

<p><strong class="example">Example 2:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1], k = 1</span></p>

<p><strong>Output:</strong> <span class="example-io">[1]</span></p>
</div>

<p><strong class="example">Example 3:</strong></p>

<div class="example-block">
<p><strong>Input:</strong> <span class="example-io">nums = [1,2,1,2,1,2,3,1,3,2], k = 2</span></p>

<p><strong>Output:</strong> <span class="example-io">[1,2]</span></p>
</div>

<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= nums.length &lt;= 10<sup>5</sup></code></li>
	<li><code>-10<sup>4</sup> &lt;= nums[i] &lt;= 10<sup>4</sup></code></li>
	<li><code>k</code> is in the range <code>[1, the number of unique elements in the array]</code>.</li>
	<li>It is <strong>guaranteed</strong> that the answer is <strong>unique</strong>.</li>
</ul>

<p>&nbsp;</p>
<p><strong>Follow up:</strong> Your algorithm&#39;s time complexity must be better than <code>O(n log n)</code>, where n is the array&#39;s size.</p>
Explanation
- 1 appears 3 times.
- 2 appears 2 times.
- 3 appears 1 time.
The two most frequent elements are 1 and 2.
Approach: HashMap + Sorting
1. Use a HashMap<Integer, Integer> to count each number's frequency.
2. Copy the unique numbers (map keys) into an ArrayList.
3. Sort the list in descending order of frequency using a custom comparator.
4. Copy the first k elements into the result array.
Java Solution
import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count the frequency of each number
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Get all unique numbers
        List<Integer> list = new ArrayList<>(map.keySet());

        // Sort by frequency in descending order
        list.sort((a, b) -> map.get(b) - map.get(a));

        // Store the top k frequent numbers
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}
Complexity Analysis
Let:
- n = total number of elements in nums
- m = number of distinct elements in nums
Operation	Complexity
Build frequency map	O(n)
Create list of unique elements	O(m)
Sort unique elements	O(m log m)
Build result array	O(k)
Time Complexity: O(n + m log m)

Auxiliary Space Complexity: O(m) for the frequency map and unique-elements list. The returned result array requires an additional O(k) space.
Java Concepts Used
- HashMap
- ArrayList
- getOrDefault()
- Enhanced for loop
- Lambda expressions
- Custom sorting with a comparator
Note
If multiple elements have the same frequency, their relative order is not specified. Any valid set of k most frequent elements is acceptable.
Key Takeaway
A HashMap makes frequency counting efficient, while sorting the unique elements by their frequencies provides a straightforward way to identify the top k.
