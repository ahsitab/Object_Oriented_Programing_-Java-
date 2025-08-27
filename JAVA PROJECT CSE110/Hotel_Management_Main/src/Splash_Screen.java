import javax.swing.* ;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Splash_Screen extends JFrame implements ActionListener {
    Splash_Screen(){

        setSize( 1920 , 1080 );
        setLocationRelativeTo( null ) ;
        //setResizable( false );
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE ) ;
        setTitle("HOTEL ROYAL SERENITY - Hotel Management System");
        ImageIcon systemIcon = new ImageIcon( ClassLoader.getSystemResource("Icons/Royal Serenity Hotel Logo Resized.png") ) ;
        setIconImage( systemIcon.getImage() );

        ImageIcon image1 = new ImageIcon( ClassLoader.getSystemResource("Icons/SplashScreenHotel.jpg") ) ;
        JLabel label1 = new JLabel( image1 ) ;
        label1.setBounds( 0 , 0 , 1920 , 1080 ) ;
        add( label1 ) ;

        JButton next = new JButton() ;
        next.setBounds( 875 , 970, 200 , 40 ) ;
        next.setText("NEXT") ;
        next.setBorder( null ) ;
        next.setFocusable( false );
        next.setBackground( new Color( 146 , 146 , 146 ) );
        next.setForeground( Color.ORANGE );
        next.setFont( new Font( "MS Gothic" , Font.ITALIC , 25 ) );
        next.setBorder( BorderFactory.createEtchedBorder() );
        next.addActionListener( this ) ;
        label1.add( next ) ;

        setVisible( true ) ;

    }/* Constructor Ens */

    @Override
    public void actionPerformed(ActionEvent e) {

        setVisible( false ) ;
        new Login() ;

    }

}/* Splash_Screen Class End */
