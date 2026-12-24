import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonClickDemo extends JFrame {

    // 创建JTextField和JButton对象
    private JTextField textField;
    private JButton okButton;
    private JButton cancelButton;

    public ButtonClickDemo() {
        // 设置窗口标题
        setTitle("Button Click Demo");

        // 设置默认关闭操作
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 设置窗口大小
        setSize(300, 150);

        // 初始化组件
        textField = new JTextField(20); // 创建一个长度为20的文本框
        okButton = new JButton("OK");
        cancelButton = new JButton("Cancel");

        // 添加按钮点击事件监听器
        okButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("You clicked OK button!");
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                textField.setText("You clicked Cancel button!");
            }
        });

        // 设置布局并添加组件到窗口
        setLayout(null); // 使用绝对布局
        textField.setBounds(50, 20, 200, 30); // 设置文本框的位置和大小
        okButton.setBounds(50, 60, 100, 30); // 设置OK按钮的位置和大小
        cancelButton.setBounds(160, 60, 100, 30); // 设置Cancel按钮的位置和大小

        add(textField);
        add(okButton);
        add(cancelButton);

        // 设置窗口可见
        setVisible(true);
    }

    public static void main(String[] args) {
        // 在事件调度线程中创建和显示GUI
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ButtonClickDemo();
            }
        });
    }
}
