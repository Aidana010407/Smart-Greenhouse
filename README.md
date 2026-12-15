# Smart Greenhouse — Capstone Project

## Overview
An Arduino Uno greenhouse prototype that monitors temperature, air humidity, light and simulated soil moisture. It controls ventilation, watering and status indicators.

## Hardware and pin configuration
| Component | Pin |
|---|---|
| DHT22 | D2 |
| Relay / simulated pump | D3 |
| Servo | D4 |
| Red LED | D5 |
| Buzzer | D6 |
| Yellow LED | D8 |
| Green LED | D9 |
| Light sensor | A0 |
| Temperature threshold potentiometer | A1 |
| Soil moisture potentiometer | A2 |
| I2C LCD | A4 SDA, A5 SCL |

## Logic
The temperature limit is adjustable from 20 to 40 C. Above the limit, the window opens and the buzzer sounds. Watering starts below 30% soil moisture and stops at 60% or above. Between thresholds, the previous pump state is retained. A light reading above 300 activates the yellow LED. The red LED indicates overheating, air humidity outside 20–50%, or dry soil; otherwise the green LED is on. A DHT22 error disables watering and activates an alarm.

## Data
The LCD alternates between air conditions and soil/pump status. Serial Monitor outputs CSV readings. The supplied CSV, spreadsheet and graphs contain illustrative test scenarios, not captured measurements.

## Simulation
The soil sensor is represented by a potentiometer and the water pump by a blue LED switched through a relay. See the saved Wokwi link file for the simulation. The prototype is not a validated physical irrigation system.

## Project materials
- Arduino sketch and Wokwi circuit files
- Flowchart, pseudocode and truth tables
- CSV data, spreadsheet and graphs
- Ethics_and_Safety.md
- SmartGreenhouse.java — console-based logic demonstration

## Running the Java bonus
Compile with `javac SmartGreenhouse.java` and run with `java SmartGreenhouse`. Enter sensor values and repeat to observe the watering hysteresis. Java simulates the control logic rather than communicating with Arduino hardware.
