# Ethics and Safety — Smart Greenhouse

## Sensor failure
If the DHT22 returns invalid readings, the controller switches the pump off, opens the ventilation window, activates the buzzer and red LED, and displays an error. This is a demonstration of fault handling, not a guarantee of safety.

## Watering safety
The pump starts below 30% soil moisture and stops at 60% or above. Between these thresholds it retains its previous state. A real system should also have a maximum watering duration, independent soil-sensor fault detection, a water-level sensor and a manual shutoff. The current prototype does not implement these additional protections.

## Electrical safety
The Wokwi prototype uses a potentiometer to simulate soil moisture and a blue LED to represent a pump. A real pump needs a suitable power supply, rated switching hardware and protection against water and electrical faults. Keep electronics away from water.

## Responsibility and privacy
The greenhouse operator is responsible for checking the equipment, calibrating sensors and responding to alarms. The project records environmental readings rather than personal information. Access to logs should be controlled, and inaccurate or simulated data must be clearly identified.

## Environmental impact
Automatic watering and ventilation may reduce unnecessary water and energy use. Actual savings have not been measured. Thresholds should be adapted to the plants and growing conditions.
