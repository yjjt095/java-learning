import javax.swing.*; 
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 

public class SimpleCalculator { 

public static void main(String[] args) { 
// 创建 JFrame 
JFrame frame = new JFrame("Question2 in Tutorial 10"); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
frame.setSize(400, 150); 
frame.setLayout(new FlowLayout()); 

// 创建标签和输入框 
JLabel number1Label = new JLabel("Number 1:"); 
JTextField number1Field = new JTextField(5); 
JLabel number2Label = new JLabel("Number 2:"); 
JTextField number2Field = new JTextField(5); 
JLabel resultLabel = new JLabel("Result:"); 
JTextField resultField = new JTextField(8); 
resultField.setEditable(false); // 结果框为只读 

// 添加组件到窗口 
frame.add(number1Label); 
frame.add(number1Field); 
frame.add(number2Label); 
frame.add(number2Field); 
frame.add(resultLabel); 
frame.add(resultField); 

// 创建按钮 
JButton addButton = new JButton("Add"); 
JButton subtractButton = new JButton("Subtract"); 
JButton multiplyButton = new JButton("Multiply"); 
JButton divideButton = new JButton("Divide"); 

// 按钮操作 
addButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
double num1 = Double.parseDouble(number1Field.getText()); 
double num2 = Double.parseDouble(number2Field.getText()); 
double result = num1 + num2; 
resultField.setText(String.valueOf(result)); 
} 
}); 

subtractButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
double num1 = Double.parseDouble(number1Field.getText()); 
double num2 = Double.parseDouble(number2Field.getText()); 
double result = num1 - num2; 
resultField.setText(String.valueOf(result)); 
} 
}); 

multiplyButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
double num1 = Double.parseDouble(number1Field.getText()); 
double num2 = Double.parseDouble(number2Field.getText()); 
double result = num1 * num2; 
resultField.setText(String.valueOf(result)); 
} 
}); 

divideButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
double num1 = Double.parseDouble(number1Field.getText()); 
double num2 = Double.parseDouble(number2Field.getText()); 
if (num2 != 0) { 
double result = num1 / num2; 
resultField.setText(String.valueOf(result)); 
} else { 
resultField.setText("错误：除以0!"); 
} 
} 
}); 

// 将按钮添加到窗口 
frame.add(addButton); 
frame.add(subtractButton); 
frame.add(multiplyButton); 
frame.add(divideButton); 

// 设置窗口可见 
frame.setVisible(true); 
} 
}
