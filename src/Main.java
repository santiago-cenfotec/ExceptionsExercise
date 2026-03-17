import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        while (opcion != 5) {

            System.out.println("\n===== SISTEMA BIBLIOTECA =====");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Registrar material");
            System.out.println("3. Prestar material");
            System.out.println("4. Devolver material");
            System.out.println("5. Salir");

            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            try {

                switch (opcion) {

                    case 1:

                        System.out.print("ID del usuario: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Nombre del usuario: ");
                        String nombre = sc.nextLine();

                        Usuario usuario = new Usuario(id, nombre);
                        biblioteca.registrarUsuario(usuario);

                        System.out.println("Usuario registrado correctamente.");
                        break;

                    case 2:

                        System.out.println("Tipo de material:");
                        System.out.println("1. Libro");
                        System.out.println("2. Revista");

                        int tipo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("ID del material: ");
                        String materialId = sc.nextLine();

                        System.out.print("Titulo: ");
                        String titulo = sc.nextLine();

                        if (tipo == 1) {

                            System.out.print("Autor: ");
                            String autor = sc.nextLine();

                            Libro libro = new Libro(materialId, titulo, autor);
                            biblioteca.registrarMaterial(libro);

                        } else {

                            System.out.print("Numero de revista: ");
                            int numero = sc.nextInt();

                            Revista revista = new Revista(materialId, titulo, numero);
                            biblioteca.registrarMaterial(revista);

                        }

                        System.out.println("Material registrado correctamente.");
                        break;

                    case 3:

                        System.out.print("ID usuario: ");
                        int usuarioId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("ID material: ");
                        String matId = sc.nextLine();

                        biblioteca.prestarMaterial(usuarioId, matId);

                        System.out.println("Prestamo realizado.");
                        break;

                    case 4:

                        System.out.print("ID usuario: ");
                        int usuarioDev = sc.nextInt();
                        sc.nextLine();

                        System.out.print("ID material: ");
                        String matDev = sc.nextLine();

                        biblioteca.devolverMaterial(usuarioDev, matDev);

                        System.out.println("Material devuelto.");
                        break;

                    case 5:

                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Opcion invalida.");

                }

            } catch (BibliotecaException e) {

                System.out.println("Error: " + e.getMessage());
                RegistroErrores.registrar(e);

            } finally {

                System.out.println("Operacion finalizada.");
            }

        }

        sc.close();
    }
}