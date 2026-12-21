# Day 3 — Core Java Practice Problems

[← Back to Main Progress Log](https://github.com/Icy-Bear/CG-TIT-Training/tree/main)

|  #  | Problem                                                                                               | Solution File                                        |
| :-: | :---------------------------------------------------------------------------------------------------- | :--------------------------------------------------- |
|  9  | [Smart Thermostat Seasonal Energy Mode Selector](#9-smart-thermostat-seasonal-energy-mode-selector) | [`ThermostatMode.java`](./ThermostatMode.java)       |
| 10  | [Combined Access Rights Checker (View, Edit, Delete)](#10-combined-access-rights-checker-view-edit-delete) | [`AccessRightsChecker.java`](./AccessRightsChecker.java) |

---

## 9. Smart Thermostat Seasonal Energy Mode Selector

### Problem

**Scenario**  
At GreenTower Offices, the facility panel selects an air-conditioning mode from season (`'S'` Summer, `'W'` Winter) and current room temperature in Celsius. In Summer: `> 28 C` triggers `'High Cool'`, `23–28 C` triggers `'Eco Cool'`, `< 23 C` triggers `'Fan Only'`. In Winter: `< 16 C` triggers `'High Heat'`, `16–22 C` triggers `'Eco Heat'`, `> 22 C` triggers `'Fan Only'`.  
Determine the active mode for Summer at 26 C and display recommended target temperature.

1. **Season Choice:** Branch cleanly on `'S'` vs `'W'`.
2. **Temp Thresholds:** Apply matching cooling/heating bands and display active mode.

**Problem Requirement**  
Select the thermostat operating mode from season letter and indoor temperature.

**Sample Input**

```text
Season: 'S' (Summer) | Room Temp: 26 C
```

**Sample Output**

```text
Season: Summer | Temp: 26 C -> Mode: Eco Cool
```

### Solution

→ View solution: [`ThermostatMode.java`](./ThermostatMode.java)

---

## 10. Combined Access Rights Checker (View, Edit, Delete)

### Problem

**Scenario**  
At ArchiveVault, compact numeric permission masks encode three rights inside one single number: `1` = View, `2` = Edit, and `4` = Delete. For example, permission code `5` combines View (`1`) and Delete (`4`).  
Test permission code `5` against each right independently using paired number-flag checks and print `Yes`/`No` beside each right.

1. **Flag Weights:** View = 1, Edit = 2, Delete = 4.
2. **Separate Checks:** Report `Yes` or `No` for View, Edit, and Delete independently.

**Problem Requirement**  
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.

**Sample Input**

```text
Permission Code: 5
```

**Sample Output**

```text
Code 5 -> View: Yes | Edit: No | Delete: Yes
```

### Solution

→ View solution: [`AccessRightsChecker.java`](./AccessRightsChecker.java)

---

**Prakhar Shrivastav** · [GitHub](https://github.com/Icy-Bear)
