#!/bin/bash

# Enhanced script to show detailed commit history and second to last commit source
# Usage: ./analyze-commit-history.sh <filename>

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

echo "=== Commit History Analysis for $filename ==="
echo

# Show commit history with dates and messages
echo "📚 Full Commit History:"
echo "======================"
git log --oneline --follow --date=short --pretty=format:"%h - %ad - %s" "$filename"
echo
echo

# Get commit hashes
commits=$(git log --oneline --follow "$filename" | awk '{print $1}')
commit_count=$(echo "$commits" | wc -l)

echo "📊 Statistics:"
echo "============="
echo "Total commits for this file: $commit_count"

if [ "$commit_count" -lt 2 ]; then
    echo "❌ File '$filename' has less than 2 commits in history"
    echo "Cannot show second to last commit."
    exit 1
fi

# Get commit hashes
latest_commit=$(echo "$commits" | sed -n '1p')
second_last_commit=$(echo "$commits" | sed -n '2p')

echo "Latest commit: $latest_commit"
echo "Second to last commit: $second_last_commit"
echo
echo

echo "🔍 Second to Last Commit Details:"
echo "================================="
git show --stat --no-patch "$second_last_commit"
echo

echo "📄 Second to Last Commit Source:"
echo "================================"
git show "$second_last_commit:$filename"
echo

echo "🔄 Diff from Second to Last to Latest:"
echo "====================================="
git diff "$second_last_commit" "$latest_commit" -- "$filename"