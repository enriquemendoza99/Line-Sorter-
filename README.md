# LineSorter — Java

A command-line utility that reads lines from a text file, filters out
comment lines, sorts the remaining lines by length (with alphabetical
tiebreaking), and writes the results to an output file along with
summary statistics.

## Project Structure
LineSorter.java   — Main program: reads, filters, sorts, and writes lines

testin.txt        — Sample input file for testing

## How to Run
javac LineSorter.java

java LineSorter <input-file> <output-file>

Example:
java LineSorter testin.txt testout.txt

## How It Works

1. Reads every line from the input file
2. Skips any line starting with `%` (treated as a comment), counting how
   many were skipped
3. Sorts the remaining lines by length in descending order; lines of
   equal length are sorted alphabetically
4. Writes the sorted lines to the output file, followed by three summary
   lines:
   - `ignored: <count>` — number of comment lines skipped
   - `longest: <length>` — length of the longest line
   - `shortest: <length>` — length of the shortest line

## Example

**Input (`testin.txt`):**
These are some test lines

abcdefghij

short line

this line is much longer than the short line

123 456

%Ignore this line

Blah blah blah

% ignore this,too

**Output (`testout.txt`):**
this line is much longer than the short line

These are some test lines

Blah blah blah

abcdefghij

short line

123 456

ignored: 2

longest: 44

shortest: 7
