package src.view;

import src.model.Usuario;
import src.presenter.UsuarioPresenter;
import java.util.List;

public class UsuarioView {
    public static void main(String[] args) {
        UsuarioPresenter presenter = new UsuarioPresenter();
        List<Usuario> usuarios = presenter.obtenerUsuarios();
        System.out.println("<html><body><h1>Lista de Usuarios</h1><ul>");
        for (Usuario u : usuarios) {
            System.out.println("<li>" + u.getNombre() + " (" + u.getEmail() + ")</li>");
        }
        System.out.println("</ul></body></html>");
    }
}
