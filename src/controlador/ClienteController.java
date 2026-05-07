package controlador;

import vista.ClienteView;
import modelo.Cliente;
import dao.ClienteDAO;
import javax.swing.table.DefaultTableModel;

public class ClienteController {

    ClienteView view;
    ClienteDAO dao = new ClienteDAO();

    public ClienteController(ClienteView view) {
        this.view = view;

        // 🔥 ELIMINA listeners del diseñador
        for (var al : view.jButton1.getActionListeners())
            view.jButton1.removeActionListener(al);

        for (var al : view.jButton2.getActionListeners())
            view.jButton2.removeActionListener(al);

        // 🔥 AGREGA LOS CORRECTOS
        view.jButton1.addActionListener(e -> guardar());
        view.jButton2.addActionListener(e -> listar());
    }

    public void guardar() {
        Cliente c = new Cliente(
            Integer.parseInt(view.jTextField1.getText()),
            view.jTextField2.getText(),
            view.jTextField3.getText()
        );

        dao.insertar(c);
        listar();
    }

    public void listar() {
        DefaultTableModel modelo = (DefaultTableModel) view.jTable1.getModel();
        modelo.setRowCount(0);

        for (Cliente c : dao.listar()) {
            modelo.addRow(new Object[]{
                c.getId(),
                c.getNombre(),
                c.getCorreo()
            });
        }
    }
}