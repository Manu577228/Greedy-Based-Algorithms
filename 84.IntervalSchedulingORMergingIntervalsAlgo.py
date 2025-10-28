# The Interval Scheduling or Merge Intervals Algorithm is used to handle problems involving 
# overlapping intervals. It helps merge overlapping time ranges or select 
# non-overlapping intervals efficiently by sorting and 
# comparing their start and end times.

# Explanation

# Imagine you have a set of time intervals — like meeting times or class schedules — 
# and you want to combine overlapping ones into a single interval.

# For example, if you have meetings:
# [1,3], [2,4], [6,8], [7,9],
# then the merged meetings should be:
# [1,4], [6,9].

# Steps of the algorithm:

# Sort all intervals by their starting time.

# Initialize a result list with the first interval.

# For each subsequent interval:

# If it overlaps with the last merged one → merge them by updating the end time.

# Else → add it as a new interval.

# The result list will contain all merged intervals.

# This algorithm is often used in calendar apps, CPU scheduling, booking systems, 
# and time-based data analysis.

def merge_intervals(intervals):
    intervals.sort(key = lambda x : x[0])
    print("After Sorting:", intervals)

    merged = []

    for interval in intervals:
        if not merged or merged[-1][1] < interval[0]:
            merged.append(interval)
            print(f"No overlap, adding {interval} -> Merged List:", merged)
        else:
            merged[-1][1] = max(merged[-1][1], interval[1])
            print(f"Overlapping {interval}, merging -> Merged List:", merged)

    return merged

intervals = [[1, 3], [2, 4], [6, 8], [7, 9]]

print("Original Intervals:", intervals)
result = merge_intervals(intervals)

print("\nFinal Merged Intervals:", result)