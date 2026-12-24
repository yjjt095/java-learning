import javax.swing.*; 
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.io.BufferedReader; 
import java.io.FileReader; 
import java.io.IOException; 

public class UserLoginApp { 

public static void main(String[] args) { 
// 创建框架 
JFrame frame = new JFrame("用户登录"); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
frame.setSize(300, 200); 
frame.setLayout(new GridBagLayout()); 
GridBagConstraints gbc = new GridBagConstraints(); 

// 创建组件 
JLabel userTypeLabel = new JLabel("用户类型:"); 
String[] userTypes = {"学生用户", "教师用户"}; 
JComboBox<String> userTypeComboBox = new JComboBox<>(userTypes); 
JLabel usernameLabel = new JLabel("用户名称:"); 
JTextField usernameField = new JTextField(10); 
JLabel passwordLabel = new JLabel("密码:"); 
JPasswordField passwordField = new JPasswordField(10); 

JButton okButton = new JButton("确定"); 
JButton cancelButton = new JButton("取消"); 
JButton exitButton = new JButton("退出"); 

// 设置 GridBagConstraints，添加组件 
gbc.insets = new Insets(5, 5, 5, 5); // 添加内边距 

gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST; 
frame.add(userTypeLabel, gbc); 
gbc.gridx = 1; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST; 
frame.add(userTypeComboBox, gbc); 
gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST; 
frame.add(usernameLabel, gbc); 
gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST; 
frame.add(usernameField, gbc); 
gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST; 
frame.add(passwordLabel, gbc); 
gbc.gridx = 1; gbc.gridy = 2; gbc.anchor = GridBagConstraints.EAST; 
frame.add(passwordField, gbc); 
gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.anchor = GridBagConstraints.CENTER; 
gbc.fill = GridBagConstraints.HORIZONTAL; 
JPanel buttonPanel = new JPanel(); 
buttonPanel.add(okButton); 
buttonPanel.add(cancelButton); 
buttonPanel.add(exitButton); 
frame.add(buttonPanel, gbc); 

// 确定按钮功能 
okButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
String username = usernameField.getText().trim(); 
String password = new String(passwordField.getPassword()).trim(); 
String selectedType = userTypeComboBox.getSelectedItem().toString(); 

if (username.isEmpty()) { 
System.out.println("用户名不可为空!"); 
return; 
} 

if (password.isEmpty()) { 
System.out.println("密码不可为空!"); 
return; 
} 

if (validateUser(username, password, selectedType)) { 
System.out.println(selectedType.equals("学生用户") ? "学生用户登陆成功" : "教师用户登陆成功"); 
} else { 
System.out.println("用户名不存在或者密码不正确!"); 
} 
} 
}); 

// 取消按钮功能 
cancelButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
usernameField.setText(""); 
passwordField.setText(""); 
userTypeComboBox.setSelectedIndex(0); // 选择学生用户 
} 
}); 

// 退出按钮功能 
exitButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
System.exit(0); 
} 
}); 

frame.setVisible(true); 
} 

// 用户验证方法 
private static boolean validateUser(String username, String password, String userType) { 
// 将用户类型转换为文件中的格式 
String fileType = userType.equals("学生用户") ? "student" : "teacher"; 

try (BufferedReader br = new BufferedReader(new FileReader("user.txt"))) { 
String line; 
while ((line = br.readLine()) != null) { 
String[] userDetails = line.split(" "); 
if (userDetails.length == 3) { 
String fileUsername = userDetails[0]; 
String filePassword = userDetails[1]; 
String actualFileType = userDetails[2]; 
if (fileUsername.equals(username) && filePassword.equals(password) && actualFileType.equals(fileType)) { 
return true; 
} 
} 
} 
} catch (IOException ex) { 
System.out.println("文件读取错误: " + ex.getMessage()); 
} 
return false; 
}
}
