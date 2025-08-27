import javax.swing.* ;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.* ;

public class Login extends JFrame implements ActionListener {

    JTextField username ;
    JPasswordField password ;

    JButton login ;
    JButton cancel ;

    Login(){

        getContentPane().setBackground( Color.darkGray ) ;

        setLayout( null ) ;

        JLabel user = new JLabel("Username") ;
        user.setBounds( 40 , 20 , 100 , 30 );
        user.setForeground( Color.RED ) ;
        add(user) ;

        username = new JTextField() ;
        username.setBounds( 160 , 20 , 100 , 30 ) ;
        add(username) ;

        JLabel pass = new JLabel("Password") ;
        pass.setBounds( 40 , 70 , 100 , 30 );
        pass.setForeground( Color.RED ) ;
        add(pass) ;

        password = new JPasswordField() ;
        password.setBounds( 160 , 70 , 100 , 30 ) ;
        add(password) ;

        login = new JButton("Login") ;
        login.setBounds( 40 , 150 , 120 , 30 ) ;
        login.setBackground( Color.WHITE ) ;
        login.setForeground( Color.red ) ;
        login.setFocusable( false ) ;
        login.addActionListener( this ) ;
        add(login) ;

        cancel = new JButton("Cancel") ;
        cancel.setBounds( 180 , 150 , 120 , 30 ) ;
        cancel.setBackground( Color.WHITE ) ;
        cancel.setForeground( Color.red ) ;
        cancel.setFocusable( false ) ;
        cancel.addActionListener( this ) ;
        add(cancel) ;

        ImageIcon loginImage = new ImageIcon( ClassLoader.getSystemResource("Icons/LoginScreenPic.jpg") ) ;
        JLabel backgroundImageLable = new JLabel( loginImage ) ;
        backgroundImageLable.setBounds( 0 , 0 , 800 , 500 ) ;
        add( backgroundImageLable ) ;

        setSize( 800 , 500 ) ;
        setLocationRelativeTo( null ) ;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE ) ;
        setTitle("HOTEL ROYAL SERENITY - Hotel Management System - Login");
        ImageIcon loginFrameIcon = new ImageIcon( ClassLoader.getSystemResource("Icons/Royal Serenity Hotel Logo Resized.png") ) ;
        setIconImage( loginFrameIcon.getImage() );
        setVisible( true ) ;

    }/* Constructor End */

    @Override
    public void actionPerformed( ActionEvent e ) {

        if( e.getSource() == login ){

            String user = username.getText() ;
            String pass = password.getText() ;

            try{

                DataBaseConnectionClass c = new DataBaseConnectionClass() ;

                String query = "SELECT * FROM login WHERE username = '" + user + "' AND password = '" + pass + "'";

                ResultSet rs = c.s.executeQuery( query ) ;

                if( rs.next() ){

                    setVisible( false ) ;
                    new DashBoard() ;

                }else{
                    JOptionPane.showMessageDialog( null , "Invalid Username or Password" );
                }

            }catch( Exception ae ){
                ae.printStackTrace() ;
            }

        }else if( e.getSource() == cancel ){
            setVisible( false ) ;
            System.exit( 0 ) ;
        }

    }/* actionPerformed Method End */

    public static void main(String[] args) {
        new Login() ;
    }

}/* Login Class End */
