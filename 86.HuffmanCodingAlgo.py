# Huffman Coding is a lossless data compression algorithm that assigns variable-length binary 
# codes to characters based on their frequencies.
# Characters occurring more frequently get shorter codes, 
# while rare characters get longer codes, minimizing the overall encoded size.

# Explanation

# Huffman Coding works in 4 main steps:

# Count Frequencies – Determine how often each character appears in the input.

# Build a Min-Heap (Priority Queue) – Each character becomes a leaf node with its frequency as weight.

# Build Huffman Tree – Repeatedly extract two smallest nodes, combine them 
# into one with sum of their frequencies, and reinsert until one node remains.

# Generate Codes – Traverse the tree to assign binary codes (0 for left branch, 1 for right).

# The result is an optimal prefix-free binary encoding.

import heapq
from collections import defaultdict

class Node:
    def __init__(self, char, freq):
        self.char = char
        self.freq = freq
        self.left = None
        self.right = None

    def __lt__(self, other):
        return self.freq < other.freq
        
def huffman_encoding(text):
    if not text:
        return {}, ""
            
    freq = defaultdict(int)
    for ch in text:
        freq[ch] += 1

    heap = [Node(ch, fr) for ch, fr in freq.items()]
    heapq.heapify(heap)

    while len(heap) > 1:
        left = heapq.heappop(heap)
        right = heapq.heappop(heap)
        merged = Node(None, left.freq + right.freq)
        merged.left = left
        merged.right = right
        heapq.heappush(heap, merged)

    root = heap[0]
    codes = {}

    def generate_codes(node, current_code):
        if node is None:
            return
        if node.char is not None:
            codes[node.char] = current_code
            return
        generate_codes(node.left, current_code + "0")
        generate_codes(node.right, current_code + "1")

    generate_codes(root, "")

    encoded_text = "".join(codes[ch] for ch in text)
    return codes, encoded_text

text = "huffman"
codes, encoded_text = huffman_encoding(text)

print("Character Codes:", codes)
print("Encoded Text:", encoded_text)
