# Day 5 — Core Java Practice Problems

[← Back to Main Progress Log](https://github.com/Icy-Bear/CG-TIT-Training/tree/main)

|  #  | Problem                                                                                       | Solution File                                                |
| :-: | :-------------------------------------------------------------------------------------------- | :----------------------------------------------------------- |
|  1  | [Spiral Clockwise 3x3 Warehouse Shelf Walk](#1-spiral-clockwise-3x3-warehouse-shelf-walk)     | [`SpiralWarehouseWalk.java`](./SpiralWarehouseWalk.java)     |
|  2  | [Grid 90-Degree Clockwise Floor Plan Rotator](#2-grid-90-degree-clockwise-floor-plan-rotator) | [`GridClockwiseRotator.java`](./GridClockwiseRotator.java)   |
|  3  | [Terrain Map Saddle-Point Lookout Spotter](#3-terrain-map-saddle-point-lookout-spotter)       | [`SaddlePointSpotter.java`](./SaddlePointSpotter.java)       |
|  4  | [Number Triangle Pascal Rows Builder (5 Rows)](#4-number-triangle-pascal-rows-builder-5-rows) | [`PascalTriangle.java`](./PascalTriangle.java)               |
|  5  | [Daily Profit Best Unbroken Streak Total](#5-daily-profit-best-unbroken-streak-total)         | [`MaxProfitStreak.java`](./MaxProfitStreak.java)             |

---

## 1. Spiral Clockwise 3x3 Warehouse Shelf Walk

### Problem

**Scenario**  
Inside a 3-by-3 square shelf grid (`[[1,2,3],[4,5,6],[7,8,9]]`), inventory drone Zippy inspects every bin strictly along a clockwise inward spiral—top row left-to-right, right column top-to-bottom, bottom row right-to-left, left column bottom-to-top, then the center cell.  
Track `top`, `bottom`, `left`, and `right` boundaries narrowing inward until every cell has been visited once.

1. **Boundary Shrink:** Sweep top row (`top++`), right col (`right--`), bottom row (`bottom--`), left col (`left++`).
2. **Output:** Print all 9 visited bin numbers in spiral order.

**Problem Requirement**  
Visit and print every cell of a 3-by-3 grid in clockwise inward spiral order.

**Sample Input**

```text
3x3 Grid: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

**Sample Output**

```text
Spiral Order: [1, 2, 3, 6, 9, 8, 7, 4, 5]
```

### Solution

→ View solution: [`SpiralWarehouseWalk.java`](./SpiralWarehouseWalk.java)

---

## 2. Grid 90-Degree Clockwise Floor Plan Rotator

### Problem

**Scenario**  
Architect Diya rotates a 3-by-3 floor-plan grid (`[[1,2,3],[4,5,6],[7,8,9]]`) exactly 90 degrees clockwise so the top entrance faces right instead.  
Swap row and column positions, then reverse every row left-to-right to achieve the crisp 90-degree clockwise rotation in place.

1. **Two-Step Rotation:** First flip across main diagonal, then reverse each row left to right.
2. **Print:** Display all 3 rotated rows.

**Problem Requirement**  
Rotate a 3-by-3 square grid 90 degrees clockwise in place and print the rotated rows.

**Sample Input**

```text
Original: [[1, 2, 3], [4, 5, 6], [7, 8, 9]]
```

**Sample Output**

```text
Rotated 90 Clockwise:[7, 4, 1][8, 5, 2][9, 6, 3]
```

### Solution

→ View solution: [`GridClockwiseRotator.java`](./GridClockwiseRotator.java)

---

## 3. Terrain Map Saddle-Point Lookout Spotter

### Problem

**Scenario**  
Hiker Arjun searches a 3-by-3 elevation grid (`[[3,7,8],[9,11,13],[15,16,17]]`) for a special saddle lookout—a point that is strictly the lowest elevation in its own row AND simultaneously the highest elevation in its own column.  
Check each row's minimum value and verify whether that exact cell is also the maximum in its column.

1. **Dual Condition:** Cell must be minimum in its row and maximum in its column.
2. **Output:** Print the value and 1-based row/column position.

**Problem Requirement**  
Find the saddle point (row minimum and column maximum) inside a 3-by-3 elevation grid.

**Sample Input**

```text
Grid: [[3, 7, 8], [9, 11, 13], [15, 16, 17]]
```

**Sample Output**

```text
Saddle Point: 15 at (Row 3, Col 1)
```

### Solution

→ View solution: [`SaddlePointSpotter.java`](./SaddlePointSpotter.java)

---

## 4. Number Triangle Pascal Rows Builder (5 Rows)

### Problem

**Scenario**  
Math teacher Anita draws 5 symmetrical rows of Pascal's counting triangle on the chalkboard: Row 1 is `[1]`, Row 2 is `[1, 1]`, Row 3 is `[1, 2, 1]`, and every inner entry equals the sum of the two entries directly above it.  
Construct all 5 rows neatly and display each row.

1. **Outer Edges:** Every row starts and ends with `1`.
2. **Inner Rule:** Entry `(r, c)` equals `(r-1, c-1)` plus `(r-1, c)`.

**Problem Requirement**  
Generate and print the first 5 rows of Pascal's number triangle.

**Sample Input**

```text
Rows: 5
```

**Sample Output**

```text
1
1 1
1 2 1
1 3 3 1
1 4 6 4 1
```

### Solution

→ View solution: [`PascalTriangle.java`](./PascalTriangle.java)

---

## 5. Daily Profit Best Unbroken Streak Total

### Problem

**Scenario**  
Shop owner Harish records daily net profit/loss across 8 bumpy days: `[-2, 1, -3, 4, -1, 2, 1, -5]` hundreds. He wants to know the highest combined total earned across any single unbroken run of consecutive days.  
Track current streak sum resetting to current day whenever adding yesterday makes things worse, keeping the all-time best streak seen.

1. **Extend or Restart:** Choose `max(current day alone, running streak + current day)`.
2. **Peak Total:** Save and print the maximum unbroken streak total.

**Problem Requirement**  
Find the largest sum earned across any contiguous stretch of daily profit/loss entries.

**Sample Input**

```text
Daily Profit/Loss: [-2, 1, -3, 4, -1, 2, 1, -5]
```

**Sample Output**

```text
Best Unbroken Streak Total: 6
```

### Solution

→ View solution: [`MaxProfitStreak.java`](./MaxProfitStreak.java)

---

**Prakhar Shrivastav** · [GitHub](https://github.com/Icy-Bear)
