import javax.swing.*;
import java.awt.*;

public class frmMain {


    private JPanel mainPanel;
    private JTabbedPane tabbedPane1;
    private JTextField txData;
    private JTextField txResult;
    private JButton btnCalculate01;

    public frmMain() {
        btnCalculate01.addActionListener(e -> prepareCalculation());
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Test MODBUS");
        frame.setContentPane(new frmMain().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
        frame.setSize(new Dimension(900, 600));
    }



    private void prepareCalculation() {
        String data = txData.getText();
        String [] result = data.split(" ");
        if(result.length < 3) {
            JOptionPane.showMessageDialog(null, "NO DATA !!!!!");
            return;
        }
        byte [] byteData = new byte [result.length];
        for (int i = 0; i < result.length; i++) {
            byteData[i] = Byte.parseByte(result[i], 16);
        }
        int res = calculateCrc(byteData);
        txResult.setText(String.format("%04X", res));
    }


    private int calculateCrc(byte [] data) {
        int crc = 0;


        return crc;
    }
}
