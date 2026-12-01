We are given a set of inputs and we need to find the top 3 most common elements in that list of integers and multiply them to give a result

This can be solved with a simple linear time algorithm with O(n) time and space complexity.
We keep a simple hashmap with the occourance counts of the the elements and in the end iterate through this hashmap to get the top 3 elements on the basis of count of count of the element or the value in the key value relation.
