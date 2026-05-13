import javax.swing.*;



public class q1 {
	public static void main (String[] args) {
		 JFrame f = new JFrame("Registration Form");

	        JLabel l1 = new JLabel("Name");
	        JLabel l2 = new JLabel("Email");
	        JLabel l3 = new JLabel("Password");
	        JLabel l4 = new JLabel("Gender");
	        JLabel l5 = new JLabel("Address");
	        JLabel l6 = new JLabel("Course");
	        
	        JTextField t1 = new JTextField();
	        JTextField t2 = new JTextField();
	        
	        JPasswordField p = new JPasswordField();
	        
	        JRadioButton r1 = new JRadioButton("Male");
	        JRadioButton r2 = new JRadioButton("Female");
	        
	        ButtonGroup bg = new ButtonGroup();
	        bg.add(r1);
	        bg.add(r2);
	        
	        JTextArea a = new JTextArea();
	        
	        String course[] = {"CSE","IT","CSSE","ME"};
	        JList list = new JList(course);
	        JScrollPane sp = new JScrollPane(list);
	        sp.setBounds(150,300,150,60);
	        
	        
	        JButton b = new JButton("Submit");
	        
	        l1.setBounds(50,50,100,30);
	        t1.setBounds(150,50,150,30);
	        
	        l2.setBounds(50,100,100,30);
	        t2.setBounds(150,100,150,30);
	        
	        l3.setBounds(50,150,100,30);
	        p.setBounds(150,150,150,30);
	        
	        l4.setBounds(50,200,150,30);
	        r1.setBounds(150,200,150,30);
	        r2.setBounds(230,200,150,30);
	        
	        l5.setBounds(50,230,150,30);
	        a.setBounds(150,230,150,50);
	        
	        l6.setBounds(50,270,100,30);
	        list.setBounds(150,270,150,60);
	        
	        b.setBounds(150,350,100,30);
	        
	        f.add(p);
	        f.add(b);
	        f.add(list);
	        f.add(a);
	        f.add(r2);
	        f.add(r1);
	        f.add(t2);
	        f.add(t1);
	        f.add(l6);
	        f.add(l5);
	        f.add(l4);
	        f.add(l3);
	        f.add(l2);
	        f.add(l1);
	        f.add(p);
	        f.add(sp);
	        
	        
	        f.setSize(500,500);
	        f.setLayout(null);
	        f.setVisible(true);
	        
		
		
	}

}
