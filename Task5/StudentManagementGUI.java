import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class StudentManagementGUI extends JFrame{
    private JTextField tfName,tfRoll,tfGrade,tfEmail,tfPhone,tfCourse,tfSearch;
    private JButton btnAdd,btnUpdate,btnDelete,btnClear,btnSearch,btnRefresh;
    private JTable table;
    private DefaultTableModel tableModel;
    private StudentDao dao = new StudentDao();

    public StudentManagementGUI(){
        setTitle("Student Management System");
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        initUI();
        loadTableData();
    }

    private void initUI(){
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(40, 116, 166));
        header.setBorder(new EmptyBorder(12, 12, 12, 12));
        JLabel title = new JLabel("Student Management System");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        header.add(title, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        JPanel left = new JPanel();
        left.setPreferredSize(new Dimension(340, 0));
        left.setBackground(Color.WHITE);
        left.setBorder(new EmptyBorder(16, 16, 16, 16));
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.add(makeLabel("Name"));
        tfName = new JTextField();
        left.add(tfName);
        left.add(Box.createVerticalStrut(8));
        left.add(makeLabel("Roll Number"));
        tfRoll = new JTextField();
        left.add(tfRoll);
        left.add(Box.createVerticalStrut(8));
        left.add(makeLabel("Grade"));
        tfGrade = new JTextField();
        left.add(tfGrade);
        left.add(Box.createVerticalStrut(8));
        left.add(makeLabel("Email"));
        tfEmail = new JTextField();
        left.add(tfEmail);
        left.add(Box.createVerticalStrut(8));
        left.add(makeLabel("Phone"));
        tfPhone = new JTextField();
        left.add(tfPhone);
        left.add(Box.createVerticalStrut(8));
        left.add(makeLabel("Course"));
        tfCourse = new JTextField();
        left.add(tfCourse);
        left.add(Box.createVerticalStrut(12));

        JPanel btnPanel = new JPanel(new GridLayout(1, 5, 8, 8));
        btnPanel.setBackground(Color.WHITE);
        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnRefresh = new JButton("Refresh");

        JButton[] buttons = {btnAdd,btnUpdate,btnDelete,btnClear,btnRefresh};
        for (JButton b : buttons) styleButton(b);
        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnClear);
        btnPanel.add(btnRefresh);

        left.add(btnPanel);
        add(left, BorderLayout.WEST);

        JPanel right = new JPanel(new BorderLayout());
        right.setBorder(new EmptyBorder(16, 16, 16, 16));
        right.setBackground(new Color(245, 247, 250));

        JPanel topSearch = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        topSearch.setOpaque(false);
        tfSearch = new JTextField(20);
        btnSearch = new JButton("Search by Roll");
        styleButton(btnSearch);
        topSearch.add(tfSearch);
        topSearch.add(btnSearch);
        right.add(topSearch, BorderLayout.NORTH);

        String[] cols = {"ID","Name","Roll","Grade","Email","Phone","Course"};
        tableModel = new DefaultTableModel(cols, 0){
            @Override public boolean isCellEditable(int row, int column){ return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane sp = new JScrollPane(table);
        right.add(sp, BorderLayout.CENTER);

        add(right, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> onAdd());
        btnUpdate.addActionListener(e -> onUpdate());
        btnDelete.addActionListener(e -> onDelete());
        btnClear.addActionListener(e -> clearForm());
        btnSearch.addActionListener(e -> onSearch());
        btnRefresh.addActionListener(e -> {
            loadTableData();
            clearForm(); 
        });

        table.addMouseListener(new MouseAdapter(){
            @Override public void mouseClicked(MouseEvent e){
                int r = table.getSelectedRow();
                if(r>=0) fillFormFromTable(r);
            }
        });

        tfSearch.addKeyListener(new KeyAdapter(){
            @Override public void keyPressed(KeyEvent e) {
                if(e.getKeyCode()==KeyEvent.VK_ENTER) onSearch();
            }
        });
    }

    private void styleButton(JButton btn){
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setForeground(Color.BLACK);
        btn.setBackground(new Color(200, 220, 240));
        btn.setOpaque(true); 
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(150, 150, 150)));
    }

    private JLabel makeLabel(String text){
        JLabel l = new JLabel(text);
        l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return l;
    }

    private void fillFormFromTable(int row){
        tfName.setText(tableModel.getValueAt(row, 1).toString());
        tfRoll.setText(tableModel.getValueAt(row, 2).toString());
        tfGrade.setText(valueOrEmpty(tableModel.getValueAt(row, 3)));
        tfEmail.setText(valueOrEmpty(tableModel.getValueAt(row, 4)));
        tfPhone.setText(valueOrEmpty(tableModel.getValueAt(row, 5)));
        tfCourse.setText(valueOrEmpty(tableModel.getValueAt(row, 6)));
    }

    private String valueOrEmpty(Object o){ return o == null ? "" : o.toString(); }

    private void onAdd(){
        if(!validateForm(true)) return;
        Student s = new Student(tfName.getText().trim(),
                Integer.parseInt(tfRoll.getText().trim()),
                tfGrade.getText().trim(),
                tfEmail.getText().trim(),
                tfPhone.getText().trim(),
                tfCourse.getText().trim());
        if(dao.addStudent(s)){
            JOptionPane.showMessageDialog(this, "Student added.");
            loadTableData();
            clearForm();
        }else{
            JOptionPane.showMessageDialog(this, "Failed to add. Check console.");
        }
    }

    private void onUpdate(){
        if(!validateForm(false)) return;
        Student s = new Student(tfName.getText().trim(),
                Integer.parseInt(tfRoll.getText().trim()),
                tfGrade.getText().trim(),
                tfEmail.getText().trim(),
                tfPhone.getText().trim(),
                tfCourse.getText().trim());
        if(dao.updateStudent(s)){
            JOptionPane.showMessageDialog(this, "Student updated.");
            loadTableData();
            clearForm();
        }else{
            JOptionPane.showMessageDialog(this, "Update failed.");
        }
    }

    private void onDelete(){
        String rollStr = tfRoll.getText().trim();
        if(rollStr.isEmpty()){ JOptionPane.showMessageDialog(this, "Enter roll number to delete."); return; }
        int roll;
        try{ roll = Integer.parseInt(rollStr); }
        catch(NumberFormatException e){ JOptionPane.showMessageDialog(this, "Invalid roll number."); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete student with roll " + roll + "?", "Confirm", JOptionPane.YES_NO_OPTION);
        if(confirm != JOptionPane.YES_OPTION) return;
        if(dao.deleteStudent(roll)){
            JOptionPane.showMessageDialog(this, "Deleted.");
            loadTableData();
            clearForm();
        }else{ JOptionPane.showMessageDialog(this, "Delete failed. Student may not exist."); }
    }

    private void onSearch(){
        String q = tfSearch.getText().trim();
        if(q.isEmpty()){ JOptionPane.showMessageDialog(this, "Enter roll to search."); return; }
        int roll;
        try{ roll = Integer.parseInt(q); }
        catch(NumberFormatException e){ JOptionPane.showMessageDialog(this, "Enter a valid numeric roll."); return; }
        Student s = dao.getStudentByRoll(roll);
        if(s == null){ JOptionPane.showMessageDialog(this, "Student not found."); }
        else{
            tfName.setText(s.getName());
            tfRoll.setText(String.valueOf(s.getRoll()));
            tfGrade.setText(s.getGrade());
            tfEmail.setText(s.getEmail());
            tfPhone.setText(s.getPhone());
            tfCourse.setText(s.getCourse());
            selectRowByRoll(roll);
        }
    }

    private void selectRowByRoll(int roll){
        for(int i=0; i<tableModel.getRowCount();i++){
            if(Integer.parseInt(tableModel.getValueAt(i, 2).toString()) == roll){
                table.setRowSelectionInterval(i,i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                break;
            }
        }
    }

    private void loadTableData(){
        tableModel.setRowCount(0);
        List<Student> list = dao.getAllStudents();
        for(Student s : list){
            tableModel.addRow(new Object[]{s.getId(), s.getName(), s.getRoll(), s.getGrade(), s.getEmail(), s.getPhone(), s.getCourse()});
        }
    }

    private void clearForm(){
        tfName.setText(""); tfRoll.setText(""); tfGrade.setText(""); tfEmail.setText("");
        tfPhone.setText(""); tfCourse.setText("");
    }

    private boolean validateForm(boolean allowRollRequired){
        if(tfName.getText().trim().isEmpty()){ JOptionPane.showMessageDialog(this, "Name required."); return false; }
        String rollStr = tfRoll.getText().trim();
        if(allowRollRequired && rollStr.isEmpty()){ JOptionPane.showMessageDialog(this, "Roll required."); return false; }
        if(!rollStr.isEmpty()){ try{ Integer.parseInt(rollStr); }catch(NumberFormatException e){ JOptionPane.showMessageDialog(this, "Roll must be a number."); return false; } }
        String email = tfEmail.getText().trim();
        if(!email.isEmpty() && !email.matches("^(.+)@(.+)$")){ JOptionPane.showMessageDialog(this, "Invalid email format."); return false; }
        String phone = tfPhone.getText().trim();
        if(!phone.isEmpty() && !phone.matches("\\d{7,15}")){ JOptionPane.showMessageDialog(this, "Phone must be 7-15 digits."); return false; }
        return true;
    }

    public static void main(String[] args){
        try{ for(UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()){
            if("Nimbus".equals(info.getName())){ UIManager.setLookAndFeel(info.getClassName()); break; }
        }}catch(Exception ignored){}
        SwingUtilities.invokeLater(() -> {new StudentManagementGUI().setVisible(true); });
    }
}
