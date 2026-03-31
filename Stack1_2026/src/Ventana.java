import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel;
    private JButton PUSHButton;
    private JButton button2;
    private JButton PEEKButton;
    private JButton SHOWALLButton;
    private JTextField textField1;

    public Ventana(){
        btnInsertar.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                String titulo=txtTitulo.getText();

                return "anonymous ActionListener{}";
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
    }
}
