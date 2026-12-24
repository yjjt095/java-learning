import javax.swing.*; 
import java.awt.*; 
import java.awt.event.ActionEvent; 
import java.awt.event.ActionListener; 
import java.io.BufferedWriter; 
import java.io.FileWriter; 
import java.io.IOException; 

public class CommentSubmitter { 
public static void main(String[] args) { 
// 创建主框架 
JFrame frame = new JFrame("Comment Submitter"); 
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
frame.setSize(300, 300); 
frame.setLayout(new GridBagLayout()); 
GridBagConstraints gbc = new GridBagConstraints(); 
// 创建组件 
JLabel nameLabel = new JLabel("Name:"); 
JTextField nameField = new JTextField(20); 
JLabel idLabel = new JLabel("Student ID:"); 
JTextField idField = new JTextField(20); 
JLabel commentsLabel = new JLabel("Comments:"); 
JTextArea commentsArea = new JTextArea(5, 20); 
commentsArea.setLineWrap(true); 
commentsArea.setWrapStyleWord(true); 
JButton saveButton = new JButton("Save"); 
JButton resetButton = new JButton("Reset"); 
JButton cancelButton = new JButton("Cancel"); 
// 设置 GridBagConstraints，添加组件 
gbc.insets = new Insets(5, 5, 5, 5); 
gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST; 
frame.add(nameLabel, gbc); 
gbc.gridx = 1; gbc.gridy = 0; gbc.anchor = GridBagConstraints.EAST; 
frame.add(nameField, gbc); 
gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST; 
frame.add(idLabel, gbc); 
gbc.gridx = 1; gbc.gridy = 1; gbc.anchor = GridBagConstraints.EAST; 
frame.add(idField, gbc); 
gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST; 
frame.add(commentsLabel, gbc); 
gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.BOTH; 
frame.add(new JScrollPane(commentsArea), gbc); // 加入滚动条 
gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1; gbc.anchor = GridBagConstraints.CENTER; 
frame.add(saveButton, gbc); 
gbc.gridx = 1; gbc.gridy = 4; 
frame.add(resetButton, gbc); 
gbc.gridx = 2; gbc.gridy = 4; 
frame.add(cancelButton, gbc); 
// 保存按钮功能 
saveButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
String name = nameField.getText(); 
String studentId = idField.getText(); 
String comments = commentsArea.getText(); 

try (BufferedWriter writer = new BufferedWriter(new FileWriter("comments.txt", true))) { 
writer.write("Name: " + name); 
writer.newLine(); 
writer.write("Student ID: " + studentId); 
writer.newLine(); 
writer.write("Comments: " + comments); 
writer.newLine(); 
writer.write("-------------------------"); 
writer.newLine(); 
JOptionPane.showMessageDialog(frame, "Comments saved successfully!"); 
} catch (IOException ex) { 
JOptionPane.showMessageDialog(frame, "Error saving comments: " + ex.getMessage()); 
} 
} 
}); 

// 重置按钮功能 
resetButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
nameField.setText(""); 
idField.setText(""); 
commentsArea.setText(""); 
} 
}); 

// 取消按钮功能 
cancelButton.addActionListener(new ActionListener() { 
@Override 
public void actionPerformed(ActionEvent e) { 
System.exit(0); 
} 
}); 

// 显示框架 
frame.setVisible(true); 
} 
}
