# Wokwi simulation

1. Open https://wokwi.com/projects/new/arduino-uno
2. Paste the content of `arduino/SmartLamp/SmartLamp.ino` into the `sketch.ino` tab.
3. Paste the content of `diagram.json` from this folder into the `diagram.json` tab.
4. Press the green ▶ (Start) button.
5. Type a command in the Serial Monitor at the bottom: `ON` or `OFF`.
6. Click the light sensor and move the slider to change the amount of light.

Note: in Wokwi the LED has a 220 Ω resistor in front of it, because a bare LED is used there.
The real Keyestudio LED module already has its resistor on the board.
