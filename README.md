# Day 2 — Core Java Practice Problems

[← Back to Main Progress Log](https://github.com/Icy-Bear/CG-TIT-Training/tree/main)

|  #  | Problem                                                                                                       | Solution File                                  |
| :-: | :------------------------------------------------------------------------------------------------------------ | :--------------------------------------------- |
|  5  | [Three-Factor Loan Approval Risk Tier Screener](#5-three-factor-loan-approval-risk-tier-screener)             | [`LoanApproval.java`](./LoanApproval.java)     |
|  6  | [Quadratic Equation Roots Nature and Value Finder](#6-quadratic-equation-roots-nature-and-value-finder)       | [`QuadraticRoots.java`](./QuadraticRoots.java) |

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

→ View solution: [`QuadraticRoots.java`](./QuadraticRoots.java)

---

**Prakhar Shrivastav** · [GitHub](https://github.com/Icy-Bear)
