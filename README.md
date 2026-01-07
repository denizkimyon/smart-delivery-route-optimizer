# Smart Delivery Route Optimization System

## Overview
A Java-based delivery route optimization system that calculates the most cost-efficient route for multiple delivery locations.  
The program analyzes distances, estimates fuel costs and travel time, and generates a CSV report with the optimized route.

---

## Features
- Reads location data from a file
- Greedy nearest-neighbor route optimization
- Distance, time, and fuel cost calculations
- CSV report generation
- Clean object-oriented design

---

## Project Structure
smart-delivery-route-optimizer
├── src/
├── resources/
│ └── locations.txt
├── route_report.csv
├── README.md
└── .gitignore



---

## Input (`locations.txt`)
Warehouse,0,0
A,10,5
B,6,14
C,20,3
D,15,15
E,8,9



---

## Output (`route_report.csv`)
From,To,Distance(km),Time(hours),FuelCost($)
Warehouse,A,11.18,0.22,8.94
...
TOTAL,,44.76,,35.81



---

## How to Run
1. Open the project in IntelliJ IDEA
2. Mark `resources` as Resources Root
3. Run `Main.java`
4. View results in `route_report.csv`

---

## Technologies
- Java
- OOP
- Greedy Algorithms
- File I/O
- CSV Processing

---