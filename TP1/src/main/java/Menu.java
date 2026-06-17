import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Menu extends JFrame implements ActionListener{
    
    
    private JMenuBar barraMenu;
    private JMenu menuArchivo;
    private JMenuItem itemLimpiar;
    private JMenuItem itemSalir;
    private JTextArea areaTexto;
    
    public Menu() {
        
        setTitle("Editor de Texto");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        barraMenu = new JMenuBar();
        
        areaTexto = new JTextArea();
        
        menuArchivo = new JMenu("Archivo");
        
        itemLimpiar = new JMenuItem("Limpiar texto");
        itemSalir = new JMenuItem("Salir");
        
        menuArchivo.add(itemLimpiar);
        menuArchivo.add(itemSalir);
        
        JScrollPane scroll = new JScrollPane(areaTexto);
        
        barraMenu.add(menuArchivo);
         
        setJMenuBar(barraMenu);
        
        add(scroll);
        
        itemLimpiar.addActionListener(this);
        itemSalir.addActionListener(this);
        
        setVisible(true);
        
    }
     @Override
    public void actionPerformed(ActionEvent e) {

        // Si se toca "Limpiar texto"
        if (e.getSource() == itemLimpiar) {

            areaTexto.setText("");

        }

        // Si se toca "Salir"
        if (e.getSource() == itemSalir) {

            System.exit(0);

        }
    }

    // Main
    public static void main(String[] args) {

        new Menu();

    }
}
    
    

