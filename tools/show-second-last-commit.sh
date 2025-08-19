#!/bin/bash

# Script to show the second to last commit source of a file
# Usage: ./show-second-last-commit.sh <filename>

if [ $# -eq 0 ]; then
    echo "Usage: $0 <filename>"
    echo "Example: $0 astro.config.mjs"
    exit 1
fi

filename="$1"

# Check if file exists
if [ ! -f "$filename" ]; then
    echo "Error: File '$filename' does not exist"
    exit 1
fi

# Get commit history for the file
commits=$(git log --oneline --follow "$filename" | awk '{print $1}')

# Count commits
commit_count=$(echo "$commits" | wc -l)

if [ "$commit_count" -lt 2 ]; then
    echo "Error: File '$filename' has less than 2 commits in history"
    exit 1
fi

# Get the second to last commit hash
second_last_commit=$(echo "$commits" | sed -n '2p')

echo "=== Second to Last Commit Source for $filename ==="
echo "Commit: $second_last_commit"
echo "=================================================="
echo

# Show the file content at that commit
git show "$second_last_commit:$filename"