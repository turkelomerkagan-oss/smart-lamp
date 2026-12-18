// LED -> pin 8, button -> pin 2, light sensor -> A0
const int LED = 8;        // for real brightness change use 9 (PWM pin)
const int BUTTON = 2;

bool lampOn = false;
bool lastBtn = HIGH;
unsigned long lastSend = 0;

void setup() {
  pinMode(LED, OUTPUT);
  pinMode(BUTTON, INPUT_PULLUP);
  Serial.begin(9600);
}

void loop() {
  // commands from PC
  if (Serial.available()) {
    String cmd = Serial.readStringUntil('\n');
    cmd.trim();
    if (cmd == "ON")  lampOn = true;
    if (cmd == "OFF") lampOn = false;
    Serial.println(lampOn ? "LAMP ON" : "LAMP OFF");
  }

  // button: press = ON / OFF
  bool btn = digitalRead(BUTTON);
  if (btn == LOW && lastBtn == HIGH) {
    lampOn = !lampOn;
    Serial.println(lampOn ? "LAMP ON" : "LAMP OFF");
    delay(50);
  }
  lastBtn = btn;

  // LED follows the light (Wokwi: small number = more light)
  int light = analogRead(A0);
  if (lampOn) analogWrite(LED, map(light, 0, 1023, 255, 0));
  else        digitalWrite(LED, LOW);

  // send light every 500 ms
  if (millis() - lastSend >= 500) {
    lastSend = millis();
    Serial.println("LIGHT " + String(light));
  }
}
