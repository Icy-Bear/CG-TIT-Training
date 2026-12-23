# Day 5 — Core Java Practice Problems

[← Back to Main Progress Log](https://github.com/Icy-Bear/CG-TIT-Training/tree/main)

|  #  | Problem                                                                                 | Solution File                                        |
| :-: | :-------------------------------------------------------------------------------------- | :--------------------------------------------------- |
|  1  | [Spiral Clockwise 3x3 Warehouse Shelf Walk](#1-spiral-clockwise-3x3-warehouse-shelf-walk) | [`SpiralWarehouseWalk.java`](./SpiralWarehouseWalk.java) |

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

**Prakhar Shrivastav** · [GitHub](https://github.com/Icy-Bear)
