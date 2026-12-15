package com.example.pasitos_peludos;

import com.example.pasitos_peludos.dao.ClienteDAO;
import com.example.pasitos_peludos.modelo.Cliente;

public class PruebaCRUD {

    public static void main(String[] args) {

        ClienteDAO clienteDAO = new ClienteDAO();

        Cliente cliente = new Cliente();

        cliente.setNombre("Maria Gonzalez");
        cliente.setTelefono("912345678");
        cliente.setCorreo("maria@example.com");
        cliente.setDireccion("Santiago, Chile");

        // Registrar cliente
        if (clienteDAO.registrar(cliente)) {
            System.out.println("Cliente registrado correctamente");
        } else {
            System.out.println("Error al registrar cliente");
        }

        // Listar clientes
        System.out.println("----- LISTADO DE CLIENTES -----");

        for (Cliente c : clienteDAO.listar()) {

            System.out.println("ID: " + c.getIdCliente());
            System.out.println("Nombre: " + c.getNombre());
            System.out.println("Telefono: " + c.getTelefono());
            System.out.println("Correo: " + c.getCorreo());
            System.out.println("Direccion: " + c.getDireccion());
            System.out.println("-------------------------");
        }
    }
}