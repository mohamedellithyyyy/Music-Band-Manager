#!/bin/bash

# ─────────────────────────────────────────
# Lab5 - MusicBand Manager - Test Script
# ─────────────────────────────────────────

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
export MUSIC_FILE="$PROJECT_DIR/data/bands.xml"
JAR="$PROJECT_DIR/out"

GREEN='\033[0;32m'
RED='\033[0;31m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m'

PASS=0
FAIL=0

print_test() {
    echo -e "\n${BLUE}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
    echo -e "${YELLOW}TEST: $1${NC}"
    echo -e "${BLUE}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
}

run_command() {
    local description="$1"
    local input="$2"
    local expected="$3"

    echo -e "\n${YELLOW}▶ $description${NC}"
    echo -e "Input: ${input}"

    output=$(echo -e "$input\nexit" | java -cp "$JAR" Main 2>&1)

    if echo "$output" | grep -q "$expected"; then
        echo -e "${GREEN}✅ PASS — found: '$expected'${NC}"
        ((PASS++))
    else
        echo -e "${RED}❌ FAIL — expected: '$expected'${NC}"
        echo -e "Output was:\n$output"
        ((FAIL++))
    fi

    sleep 1
}

# ─────────────────────────────────────────
print_test "1. HELP COMMAND"
# ─────────────────────────────────────────
run_command "help - show all commands" \
    "help" \
    "add"

run_command "help <command> - show specific command" \
    "help add" \
    "Add a new band"

run_command "help <unknown> - unknown command" \
    "help unknown_xyz" \
    "Unknown command"

# ─────────────────────────────────────────
print_test "2. INFO COMMAND"
# ─────────────────────────────────────────
run_command "info - show collection info" \
    "info" \
    "Type:"

# ─────────────────────────────────────────
print_test "3. SHOW COMMAND"
# ─────────────────────────────────────────
run_command "show - show all bands" \
    "show" \
    "MusicBand"

# ─────────────────────────────────────────
print_test "4. ADD COMMAND"
# ─────────────────────────────────────────
run_command "add - add new band" \
    "add\nTest Band\n10.5\n100\n5\n3\nJAZZ\nJohn\n1990-01-01\nTEST999\nBLACK\nn" \
    "successfully"

# ─────────────────────────────────────────
print_test "5. UPDATE COMMAND"
# ─────────────────────────────────────────
run_command "update - missing id" \
    "update" \
    "Usage: update"

run_command "update - id not found" \
    "update 9999" \
    "not found"

run_command "update - invalid id" \
    "update abc" \
    "Error: id must be a number"

# ─────────────────────────────────────────
print_test "6. REMOVE_BY_ID COMMAND"
# ─────────────────────────────────────────
run_command "remove_by_id - missing id" \
    "remove_by_id" \
    "Usage: remove_by_id"

run_command "remove_by_id - id not found" \
    "remove_by_id 9999" \
    "not found"

run_command "remove_by_id - invalid id" \
    "remove_by_id abc" \
    "Error: id must be a number"

# ─────────────────────────────────────────
print_test "7. CLEAR COMMAND"
# ─────────────────────────────────────────
run_command "clear - clear collection" \
    "clear" \
    "cleared"

# ─────────────────────────────────────────
print_test "8. HEAD COMMAND"
# ─────────────────────────────────────────
run_command "head - show first element" \
    "head" \
    "MusicBand\|empty"

# ─────────────────────────────────────────
print_test "9. REMOVE_HEAD COMMAND"
# ─────────────────────────────────────────
run_command "remove_head - remove first element" \
    "remove_head" \
    "Removed\|empty"

# ─────────────────────────────────────────
print_test "10. SUM_OF_NUMBER_OF_PARTICIPANTS"
# ─────────────────────────────────────────
run_command "sum - show sum" \
    "sum_of_number_of_participants" \
    "Sum\|empty"

# ─────────────────────────────────────────
print_test "11. FILTER_STARTS_WITH_NAME"
# ─────────────────────────────────────────
run_command "filter - uppercase prefix" \
    "filter_starts_with_name P" \
    "Pink\|No bands"

run_command "filter - lowercase prefix (case-insensitive)" \
    "filter_starts_with_name p" \
    "Pink\|No bands"

run_command "filter - no match" \
    "filter_starts_with_name XYZXYZ" \
    "No bands found"

run_command "filter - missing arg" \
    "filter_starts_with_name" \
    "Usage: filter_starts_with_name"

# ─────────────────────────────────────────
print_test "12. PRINT_UNIQUE_NUMBER_OF_PARTICIPANTS"
# ─────────────────────────────────────────
run_command "unique participants" \
    "print_unique_number_of_participants" \
    "[0-9]\|empty"

# ─────────────────────────────────────────
print_test "13. EXECUTE_SCRIPT"
# ─────────────────────────────────────────

# Create test script
cat > /tmp/test_script.txt << 'EOF'
info
show
sum_of_number_of_participants
EOF

# Create recursive script
cat > /tmp/recursive.txt << 'EOF'
execute_script /tmp/recursive.txt
EOF

run_command "execute_script - run script" \
    "execute_script /tmp/test_script.txt" \
    "Type:"

run_command "execute_script - recursion detection" \
    "execute_script /tmp/recursive.txt" \
    "recursive"

run_command "execute_script - missing arg" \
    "execute_script" \
    "Usage: execute_script"

run_command "execute_script - file not found" \
    "execute_script /tmp/nonexistent_file.txt" \
    "Error"

# ─────────────────────────────────────────
print_test "14. UNKNOWN COMMAND"
# ─────────────────────────────────────────
run_command "unknown command" \
    "unknown_command_xyz" \
    "Unknown command"

# ─────────────────────────────────────────
print_test "15. EXIT COMMAND"
# ─────────────────────────────────────────
run_command "exit - goodbye message" \
    "exit" \
    "Goodbye"

# ─────────────────────────────────────────
print_test "16. INPUT VALIDATION"
# ─────────────────────────────────────────
run_command "add - invalid number input" \
    "add\nValid Name\nabc\n10\n100\n-5\n5\n3\nJAZZ\nJohn\n1990-01-01\nABC999\nBLACK\nn" \
    "Error"

run_command "add - future birthday rejected" \
    "add\nValid Name\n10\n100\n5\n3\nJAZZ\nJohn\n2099-01-01\n1990-01-01\nABC888\nBLACK\nn" \
    "future\|successfully"

# ─────────────────────────────────────────
# SUMMARY
# ─────────────────────────────────────────
echo -e "\n${BLUE}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
echo -e "${YELLOW}TEST SUMMARY${NC}"
echo -e "${BLUE}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
echo -e "${GREEN}✅ PASSED: $PASS${NC}"
echo -e "${RED}❌ FAILED: $FAIL${NC}"
TOTAL=$((PASS + FAIL))
echo -e "TOTAL:  $TOTAL"
echo -e "${BLUE}━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━${NC}"
