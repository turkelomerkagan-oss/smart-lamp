# Smart Lamp — Java Swing ↔ Arduino (USB Serial)

A Java Swing app turns an LED on/off on Arduino UNO over USB Serial and shows the light sensor value.
The lamp is turned ON/OFF from the GUI or with a push button. When the lamp is ON, its brightness follows the light: more light = brighter LED.

![GUI](docs/img/gui.png)

**Website:** `https://<your-username>.github.io/smart-lamp/` (Settings → Pages → Branch `main`, folder `/docs` → Save)

## What we did

1. **Idea:** a small smart lamp that can be controlled both from a computer and by hand.
2. **Simulation first:** we built the circuit in Wokwi (button, LED, light sensor) and tested the Arduino code there.
3. **Real circuit:** we connected the same parts as Keyestudio modules to a real Arduino UNO, on the same pins, and uploaded the same code.
4. **Java program:** we wrote a Java Swing window with a port list, Connect, LAMP ON and LAMP OFF buttons. It uses the jSerialComm library to talk to the Arduino over USB (COM port).
5. **Two-way communication:** Java sends `ON` / `OFF`, the Arduino switches the LED and answers `LAMP ON` / `LAMP OFF`. Every 0.5 s the Arduino sends the light value (`LIGHT 612`) and the window shows it.
6. **Test:** we checked the GUI buttons, the push button and covering the light sensor, and saw the LED react.

## How it works (simple)

```
[Java window] --"ON"--> USB --> [Arduino] --> LED turns on
[Java window] <--"LAMP ON"-- USB <-- [Arduino]
[Java window] <--"LIGHT 612"-- USB <-- [Arduino]   (every 500 ms)
[Push button] --> [Arduino] switches the lamp and tells Java
```

## Hardware

| Part | Model | Pin |
|---|---|---|
| Arduino UNO R3 | KS0001 | USB to PC |
| LED module | KS0016 | D8 |
| Photoresistor | KS0028 | A0 |
| Push button | KS0029 | D2 |

Every module: `+` → 5V, `-` → GND.

![Circuit](docs/img/circuit.png)

> Pin 8 is not a PWM pin, so the LED only turns on/off. For smooth brightness, connect the LED to pin 9 and set `const int LED = 9;`.

## Photos

| Real setup | Wokwi simulation |
|---|---|
| ![Setup](docs/img/setup.jpg) | ![Wokwi](docs/img/wokwi.jpg) |
| ![Arduino](docs/img/arduino.jpg) | ![LED on](docs/img/led-on.jpg) |
| ![Button](docs/img/button.jpg) | ![Light sensor](docs/img/sensor.jpg) |

## Run

1. Upload `arduino/SmartLamp/SmartLamp.ino` with Arduino IDE. Close Serial Monitor.
2. Run Java (JDK 17+): `java -jar release/smart-lamp.jar`
   (or open the project in IntelliJ and run `App`).
3. Choose port → **Connect** → **LAMP ON / LAMP OFF**.

## Protocol (9600 baud, one line = one message)

| PC → Arduino | Arduino → PC |
|---|---|
| `ON` | `LAMP ON` |
| `OFF` | `LAMP OFF` |
| (button pressed) | `LAMP ON` / `LAMP OFF` |
| — | `LIGHT <0..1023>` every 500 ms |

## Files

```
arduino/SmartLamp/SmartLamp.ino           Arduino code
src/main/java/lv/rnu/smartlamp/App.java   Java Swing GUI (jSerialComm library)
docs/                                     GitHub Pages report
wokwi/                                    online simulation (wokwi.com)
```
