# Day 1 — Core Java Practice Problems

[← Back to Main Progress Log](https://github.com/Icy-Bear/CG-TIT-Training/tree/main)

Day 1 of the **Capgemini – TIT Training (BridgeLabz)** focused on conditional logic, slab/tariff calculations, calendar edge cases, and basic math formulas in Java. Below are all 4 problems I worked through along with my solutions and links to each source file.

| # | Problem | Solution File |
| :---: | :--- | :--- |
| 1 | [Annual Personal Income Tax Progressive Slab Calculator](#1-annual-personal-income-tax-progressive-slab-calculator) | [`Main.java`](./Main.java) |
| 2 | [Freight Cargo Multi-Zone Distance and Hazard Tariff](#2-freight-cargo-multi-zone-distance-and-hazard-tariff) | [`Tariff.java`](./Tariff.java) |
| 3 | [Calendar Next-Day Date Rollover Calculator](#3-calendar-next-day-date-rollover-calculator) | [`NextDate.java`](./NextDate.java) |
| 4 | [Clock Angle Between Hour and Minute Hands](#4-clock-angle-between-hour-and-minute-hands) | [`ClockAngle.java`](./ClockAngle.java) |

---

## 1. Annual Personal Income Tax Progressive Slab Calculator

### Problem

**Scenario**  
At Summit Advisory, tax consultant Priya prepares quick annual tax estimates for salaried clients. Under a four-band progressive schedule, income up to Rs 300000 is tax-free (0%), income between Rs 300001 and Rs 700000 pays 5%, income between Rs 700001 and Rs 1200000 pays 10%, and every Rupee above Rs 1200000 pays 15%. A 4% health-and-education cess applies on top of the calculated base tax.  
Compute the exact base tax, 4% cess, total annual tax, and net take-home income for a client earning Rs 1400000.00.

1. **Progressive Bands:** 0–3L @ 0%, 3L–7L @ 5%, 7L–12L @ 10%, >12L @ 15%.
2. **Cess:** Add 4% cess on the computed base tax.
3. **Report:** Print base tax, cess, total tax, and net take-home income.

**Problem Requirement**  
Calculate progressive income tax across four slabs, add 4% cess, and report net annual take-home pay.

**Sample Input**
```text
Annual Taxable Income: Rs 1400000.00
```

**Sample Output**
```text
Base Tax       : Rs 100000.00
Cess (4%)      : Rs 4000.00
Total Tax      : Rs 104000.00
Net Take-Home  : Rs 1296000.00
```

### Solution

I broke the income down slab by slab using `Math.min` to cap each bracket before adding the next tier's rate, then applied the 4% cess on `baseTax` and subtracted `totalTax` from the gross income.

→ View solution: [`Main.java`](./Main.java)

---

## 2. Freight Cargo Multi-Zone Distance and Hazard Tariff

### Problem

**Scenario**  
At Continental Haulage, dispatchers price shipments using destination zone (`'N'` = North Rs 12/kg, `'S'` = South Rs 15/kg, `'E'` = East Rs 18/kg, `'W'` = West Rs 14/kg). Shipments weighing over 50 kg carry a 10% heavy-load handling fee, and hazardous cargo adds a flat Rs 500.00 safety escort surcharge. Finally, priority overnight service multiplies the combined charge by 1.25.  
Calculate the full tariff for a 60 kg hazardous priority shipment heading to Zone `'E'`.

1. **Zone Base:** Multiply weight by zone rate (`N`: 12, `S`: 15, `E`: 18, `W`: 14).
2. **Surcharges:** Add 10% of base if weight > 50 kg, then add Rs 500.00 if hazardous.
3. **Priority Multiplier:** Multiply combined total by 1.25 when overnight priority is selected.

**Problem Requirement**  
Compute total freight charge combining zone rate, heavy-load fee, hazard escort fee, and priority multiplier.

**Sample Input**
```text
Zone: 'E' | Weight: 60 kg | Hazardous: Yes | Priority: Yes
```

**Sample Output**
```text
Zone Base Charge  : Rs 1080.00
Heavy Fee (10%)   : Rs 108.00
Hazard Escort Fee : Rs 500.00
Priority Total    : Rs 2110.00
```

### Solution

Used a helper method `getZoneRate` to map each zone character (`N`, `S`, `E`, `W`) to its per-kg rate, applied the heavy-load and hazard surcharges in order, and multiplied by `1.25` when priority is `"Yes"`.

→ View solution: [`Tariff.java`](./Tariff.java)

---

## 3. Calendar Next-Day Date Rollover Calculator

### Problem

**Scenario**  
Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.  
Compute tomorrow's exact date starting from `28-02-2024` and verify it rolls smoothly to `29-02-2024`.

1. **Month Length Rule:** Handle 31-day months, 30-day months, and leap-aware February.
2. **Year Rollover:** December 31 moves to `01-01` of `(year + 1)`.

**Problem Requirement**  
Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.

**Sample Input**
```text
Current Date: 28-02-2024
```

**Sample Output**
```text
Next Date: 29-02-2024
```

### Solution

Added `isLeapYear` (handling the 4 / 100 / 400 divisibility rules) and `daysInMonth` to validate the input date, then incremented the day and rolled over month and year whenever the day passes the current month's length.

→ View solution: [`NextDate.java`](./NextDate.java)

---

## 4. Clock Angle Between Hour and Minute Hands

### Problem

**Scenario**  
At Heritage Clockmakers, apprentice Karan checks the accuracy of large lobby analog clocks by calculating the smaller angle in degrees between the hour hand and the minute hand at any given time (such as `3:30`).  
Remember the minute hand moves 6 degrees per minute, while the hour hand moves 30 degrees per hour plus 0.5 degrees per minute. Report the smaller angle (0 to 180 degrees).

1. **Hand Positions:** Hour angle = `(hour % 12) * 30 + minute * 0.5`; minute angle = `minute * 6`.
2. **Smaller Angle:** Absolute difference between hands, subtracting from 360 if above 180.

**Problem Requirement**  
Compute the smaller angle in degrees between the hour and minute hands for a given hour and minute.

**Sample Input**
```text
Time: 3:30
```

**Sample Output**
```text
Smaller Hand Angle at 3:30 -> 75.0 degrees
```

### Solution

Calculated both hand positions in degrees from 12 o'clock, took the absolute difference, and flipped it with `360 - diff` whenever it exceeded `180` degrees.

→ View solution: [`ClockAngle.java`](./ClockAngle.java)

---

**Prakhar Shrivastav** · [GitHub](https://github.com/Icy-Bear)
