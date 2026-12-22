# Day 4 — Core Java Practice Problems

[← Back to Main Progress Log](https://github.com/Icy-Bear/CG-TIT-Training/tree/main)

|  #  | Problem                                                                                               | Solution File                                |
| :-: | :---------------------------------------------------------------------------------------------------- | :------------------------------------------- |
| 13  | [Exact Change Coin & Note Minimum Breakdown](#13-exact-change-coin--note-minimum-breakdown)           | [`ExactChange.java`](./ExactChange.java)     |
| 14  | [Train Arrival 24-Hour Time Addition With Day Wrap](#14-train-arrival-24-hour-time-addition-with-day-wrap) | [`TrainArrival.java`](./TrainArrival.java)     |
| 15  | [Parcel Delivery Priority Lane Score Assigner](#15-parcel-delivery-priority-lane-score-assigner)       | [`ParcelPriority.java`](./ParcelPriority.java) |

---

## 13. Exact Change Coin & Note Minimum Breakdown

### Problem

**Scenario**  
At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs `500`, `200`, `100`, `50`, `20`, `10`, `5`, `2`, and `1`.  
Compute change owed when a passenger pays Rs `2000` for a Rs `637` ticket and display the count of each note and coin handed back.

1. **Change Owed:** Paid amount minus ticket fare.
2. **Greedy Division:** Divide and take remainder sequentially from Rs `500` down to Re `1`.

**Problem Requirement**  
Calculate exact change from Rs `2000` minus Rs `637` broken into standard Rupee denominations.

**Sample Input**

```text
Paid: Rs 2000 | Ticket Fare: Rs 637
```

**Sample Output**

```text
Change Owed: Rs 1363
500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1
```

### Solution

→ View solution: [`ExactChange.java`](./ExactChange.java)

---

## 14. Train Arrival 24-Hour Time Addition With Day Wrap

### Problem

**Scenario**  
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour `HH` and `MM`) to announce the exact arrival clock time and note how many days later it arrives.  
Starting at `22:45` with a `195`-minute journey, compute exact arrival day offset and `HH:MM`.

1. **Convert to Total Minutes:** `(hour * 60 + minute) + duration`.
2. **Wrap Days:** Days ahead = `total / 1440`; remaining minutes split back into `HH` and `MM`.

**Problem Requirement**  
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.

**Sample Input**

```text
Departure: 22:45 | Travel Duration: 195 minutes
```

**Sample Output**

```text
Arrival Time: 02:00 (+1 day)
```

### Solution

→ View solution: [`TrainArrival.java`](./TrainArrival.java)

---

## 15. Parcel Delivery Priority Lane Score Assigner

### Problem

**Scenario**  
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds `+40` points, perishable adds `+50` points, express adds `+30` points, and distance over `200 km` adds `+20` points. Ratings `>= 80` label `'Tier-1 Urgent'`, `40–79` label `'Tier-2 Fast'`, and `< 40` label `'Tier-3 Standard'`.  
Evaluate a fragile, express, `250 km` parcel (non-perishable) and print its score and label.

1. **Additive Points:** Fragile (`+40`), Perishable (`+50`), Express (`+30`), Distance `> 200 km` (`+20`).
2. **Tiers:** `>= 80` Urgent, `>= 40` Fast, `< 40` Standard.

**Problem Requirement**  
Sum conditional priority points for a shipment and assign its urgency tier.

**Sample Input**

```text
Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
```

**Sample Output**

```text
Priority Score: 90 | Tier: Tier-1 Urgent
```

### Solution

→ View solution: [`ParcelPriority.java`](./ParcelPriority.java)

---

**Prakhar Shrivastav** · [GitHub](https://github.com/Icy-Bear)
