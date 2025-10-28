# The Activity Selection Problem aims to select the maximum number of activities 
# that don’t overlap, given their start and finish times.
# It follows the Greedy approach — always pick the next activity that finishes 
# earliest and is compatible with the previously selected one.

# Explanation

# We are given two lists:

# start[]: Starting times of activities

# finish[]: Finishing times of activities

# We must schedule as many activities as possible without overlapping.

# 💡 Greedy Choice:

# Sort all activities by their finish times (smallest to largest).

# Always select the activity that finishes earliest and starts after or 
# when the last selected one finished.

# This ensures we leave maximum room for upcoming activities — the key principle of greedy choice.

def activity_selection(start, finish):
    activities = list(zip(start, finish))

    activities.sort(key = lambda x : x[1])

    print("Sorted Activities (start, finish):", activities)

    selected = [activities[0]]
    last_finished_time = activities[0][1]

    for i in range(1, len(activities)):
        if activities[i][0] >= last_finished_time:
            selected.append(activities[i])
            last_finished_time = activities[i][1]

    return selected

start_times = [1, 3, 0, 5, 8, 5]
finish_times = [2, 4, 6, 7, 9, 9]

selected_activities = activity_selection(start_times, finish_times)

print("\nSelected Activities (start, finish):", selected_activities)

