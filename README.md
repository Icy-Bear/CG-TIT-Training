# Day 2 — Core Java Practice Problems

[← Back to Main Progress Log](https://github.com/Icy-Bear/CG-TIT-Training/tree/main)

|  #  | Problem                                                                                                       | Solution File                                  |
| :-: | :------------------------------------------------------------------------------------------------------------ | :--------------------------------------------- |
|  5  | [Three-Factor Loan Approval Risk Tier Screener](#5-three-factor-loan-approval-risk-tier-screener)                     | [`LoanApproval.java`](./LoanApproval.java)                 |
|  6  | [Quadratic Equation Roots Nature and Value Finder](#6-quadratic-equation-roots-nature-and-value-finder)               | [`QuadraticRootsFinder.java`](./QuadraticRootsFinder.java) |
|  7  | [Hotel Room Tariff With Season, Weekend & Breakfast Rules](#7-hotel-room-tariff-with-season-weekend--breakfast-rules) | [`HotelTariff.java`](./HotelTariff.java)                   |
|  8  | [Warehouse Four-Corner Overlap Rectangle Checker](#8-warehouse-four-corner-overlap-rectangle-checker)                   | [`WarehouseOverlap.java`](./WarehouseOverlap.java)         |

---

## 5. Three-Factor Loan Approval Risk Tier Screener

### Problem

**Scenario**  
At ApexCredit Bank, credit officers review three applicant numbers before quoting interest rates: credit score (0–900), annual income, and monthly debt-to-income percentage. Approval rules: score < 600 is `Rejected`; score 600–749 with debt <= 35% and income >= Rs 400000 is `Approved (Standard 11.5%)`; score >= 750 with debt <= 40% is `Approved (Prime 9.0%)`; all other combinations require `Manual Review`.  
Screen an applicant with score 780, income Rs 900000, and debt ratio 32%.

1. **Priority Screening:** Reject < 600 first; check Prime >= 750 with debt <= 40%; check Standard 600–749 with debt <= 35% and income >= 400000; else Manual Review.
2. **Verdict:** Print full decision label.

**Problem Requirement**  
Classify a loan application into Prime, Standard, Manual Review, or Rejected using three financial measures.

**Sample Input**

```text
Credit Score: 780 | Annual Income: Rs 900000 | Debt Ratio: 32%
```

**Sample Output**

```text
Loan Decision: Approved (Prime 9.0%)
```

### Solution

→ View solution: [`LoanApproval.java`](./LoanApproval.java)

---

## 6. Quadratic Equation Roots Nature and Value Finder

### Problem

**Scenario**  
Engineering tutor Kabir checks quick quadratic test problems of the form `ax^2 + bx + c = 0` (like `a=1, b=-5, c=6`). Computing the discriminant (`b*b - 4*a*c`) immediately tells whether two distinct real roots exist (`> 0`), one repeated real root exists (`== 0`), or no real roots exist (`< 0`).  
Compute and print the discriminant, root nature, and exact real roots to two decimal places when available.

1. **Discriminant:** `D = b*b - 4*a*c` (with `a != 0`).
2. **Cases:** `D > 0` prints two roots; `D == 0` prints one repeated root; `D < 0` prints `'Complex (No Real Roots)'`.

**Problem Requirement**  
Classify the roots of a quadratic equation using its discriminant and display real root values when they exist.

**Sample Input**

```text
Coefficients: a = 1, b = -5, c = 6
```

**Sample Output**

```text
Discriminant: 1.00 | Nature: Two Real Roots
Root 1: 3.00 | Root 2: 2.00
```

### Solution

→ View solution: [`QuadraticRootsFinder.java`](./QuadraticRootsFinder.java)

---

## 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules

### Problem

**Scenario**  
At LakeView Resort, room types charge nightly base rates: `'S'` Standard Rs 2500, `'D'` Deluxe Rs 4000, and `'U'` Suite Rs 7000. Peak-season bookings add 25% onto base, weekend nights add Rs 500 per night, and optional breakfast adds Rs 350 per night.  
Estimate the 3-night total bill for a Peak-season Weekend Deluxe room with breakfast.

1. **Base & Season:** Apply 25% peak uplift directly onto the base nightly rate.
2. **Per-Night Extras:** Add Rs 500 weekend fee and Rs 350 breakfast fee per night, then multiply by total nights.

**Problem Requirement**  
Compute total multi-night hotel charges combining room tier, season uplift, weekend fee, and breakfast add-on.

**Sample Input**

```text
Room: 'D' | Nights: 3 | Peak Season: Yes | Weekend: Yes | Breakfast: Yes
```

**Sample Output**

```text
Nightly Rate : Rs 5850.00
3-Night Total: Rs 17550.00
```

### Solution

→ View solution: [`HotelTariff.java`](./HotelTariff.java)

---

## 8. Warehouse Four-Corner Overlap Rectangle Checker

### Problem

**Scenario**  
At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left `(0,0)` to top-right `(5,5)`, while Zone 2 spans `(3,3)` to `(8,8)`. Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.  
Check both zones and also report the overlapping area in square meters if they collide.

1. **Overlap Area:** Compute overlap `width = min(x2, x4) - max(x1, x3)` and `height = min(y2, y4) - max(y1, y3)`.
2. **Verdict:** Overlap exists when `width > 0` AND `height > 0`.

**Problem Requirement**  
Detect whether two axis-aligned rectangles overlap and compute the overlap area.

**Sample Input**

```text
Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
```

**Sample Output**

```text
Zones Overlap: Yes | Overlap Area: 4 sq.m
```

### Solution

→ View solution: [`WarehouseOverlap.java`](./WarehouseOverlap.java)

---

**Prakhar Shrivastav** · [GitHub](https://github.com/Icy-Bear)
