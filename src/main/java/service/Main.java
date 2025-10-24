package service;

import model.Usuario;

public class Main {

    public static void main(String[] args) {
        agregarUsuario();
    }
    public static void agregarUsuario() {
        Usuario usuario = new Usuario();
        usuario.setNombre("Juan");
        usuario.setApellido("Pérez");
        usuario.setAvtivo(true);
        ImplementacionUsuario.insertar(usuario);
    }

    public static void eliminarUsuario(int id) {
        Usuario u = ImplementacionUsuario.buscarPorId(id);
        if (u != null) {
            ImplementacionUsuario.eliminar(id);
            System.out.println("Usuario eliminado.");
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    public static void actualizarUsuario(Usuario usuario) {
        Usuario u = ImplementacionUsuario.buscarPorId(usuario.getId());
        if (u != null) {
            u.setNombre(usuario.getNombre());
            u.setApellido(usuario.getApellido());
            u.setAvtivo(usuario.getAvtivo());
            ImplementacionUsuario.actualizar(u);
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }
}
