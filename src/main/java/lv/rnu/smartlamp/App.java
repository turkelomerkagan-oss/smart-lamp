package lv.rnu.smartlamp;

import com.fazecast.jSerialComm.SerialPort;
import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class App {
    static SerialPort port;
    static JLabel status = new JLabel("Not connected");
    static JLabel light = new JLabel("Light: -");

    public static void main(String[] args) {
        JFrame frame = new JFrame("Smart Lamp");
        frame.setLayout(new GridLayout(0, 1, 5, 5));

        JComboBox<String> ports = new JComboBox<>();
        for (SerialPort p : SerialPort.getCommPorts()) ports.addItem(p.getSystemPortName());

        JButton connect = new JButton("Connect");
        JButton on = new JButton("LAMP ON");
        JButton off = new JButton("LAMP OFF");

        frame.add(ports);
        frame.add(connect);
        frame.add(on);
        frame.add(off);
        frame.add(light);
        frame.add(status);

        connect.addActionListener(e -> {
            if (port != null) {                       // Disconnect
                port.closePort();
                port = null;
                connect.setText("Connect");
                status.setText("Not connected");
                return;
            }
            if (ports.getSelectedItem() == null) { status.setText("No port found"); return; }
            port = SerialPort.getCommPort((String) ports.getSelectedItem());
            port.setBaudRate(9600);
            if (!port.openPort()) { status.setText("Cannot open port"); port = null; return; }
            port.setComPortTimeouts(SerialPort.TIMEOUT_SCANNER, 0, 0);
            connect.setText("Disconnect");
            status.setText("Connected");
            new Thread(App::readLoop).start();        // read Arduino messages in background
        });

        on.addActionListener(e -> send("ON"));
        off.addActionListener(e -> send("OFF"));

        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    static void send(String cmd) {
        if (port == null) { status.setText("Connect first!"); return; }
        byte[] data = (cmd + "\n").getBytes();
        port.writeBytes(data, data.length);
    }

    static void readLoop() {
        SerialPort p = port;
        Scanner in = new Scanner(p.getInputStream());
        while (p.isOpen() && in.hasNextLine()) {
            String line = in.nextLine().trim();
            SwingUtilities.invokeLater(() -> {
                if (line.startsWith("LIGHT ")) light.setText("Light: " + line.substring(6));
                else status.setText("Arduino: " + line);   // LAMP ON / LAMP OFF
            });
        }
    }
}
