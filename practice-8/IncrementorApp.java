import javax.swing.*; 
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 

public class IncrementorApp { 
private static int count = 0; // 初始化计数器 

public static void main(String[] args) { 
JFrame frame = new JFrame("Incrementor"); // 创建窗口 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
frame.setSize(300, 150); 
frame.setLayout(new FlowLayout()); 

// 创建文本框 
JTextField numberField = new JTextField(String.valueOf(count), 10); 
numberField.setEditable(false); // 设置为不可编辑 

// 创建按钮 
JButton incrementButton = new JButton("Increment"); 
JButton decrementButton = new JButton("Decrement"); 

// 增加按钮功能 
incrementButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
count++; // 计数加1 
numberField.setText(String.valueOf(count)); // 更新文本框显示 
} 
}); 

// 减少按钮功能 
decrementButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
count--; // 计数减1 
numberField.setText(String.valueOf(count)); // 更新文本框显示 
} 
}); 

// 将组件添加到 frame 
frame.add(numberField); 
frame.add(incrementButton); 
frame.add(decrementButton); 

frame.setVisible(true); // 显示窗口 
} 
}
