import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static Administrador administrador = new Administrador();
    private static Scanner scanner = new Scanner(System.in);

    private static int obtenerSeleccionValida(Scanner scanner, String[] opciones) {
        int seleccion = -1;
        while (seleccion < 1 || seleccion > opciones.length) {
            System.out.print("Ingrese el número de su selección: ");
            if (scanner.hasNextInt()) {
                seleccion = scanner.nextInt();
                scanner.nextLine();
                if (seleccion < 1 || seleccion > opciones.length) {
                    System.out.println(" Opción inválida. Ingrese un número entre 1 y " + opciones.length + ".");
                }
            } else {
                System.out.println("Entrada inválida. Debe ingresar un número.");
                scanner.nextLine();
            }
        }
        return seleccion - 1; 
    }
    
    private static Helado crearHeladoInteractivo() {
        String[] heladoOpciones = {"Bola pequeña", "Bola Mediana", "Bola grande", "Especial", "Magnifico!", "Legendario!! :D"};
        String[] saborOpciones = {"Vainilla", "Chocolate", "Fresa", "Menta", "Cookies and Cream"};
        String[] toppingOpciones = {"Chispas", "Galletas", "Chocobrake", "Mani"};
        String[] jarabeOpciones = {"Salsa de chicle", "Chocolate", "Leche condensada"};

        System.out.println("\n--- CONFIGURAR HELADO ---");
        
        System.out.println("Seleccione el helado:");
        for (int i = 0; i < heladoOpciones.length; i++) {
            System.out.println((i + 1) + ". " + heladoOpciones[i]);
        }
        int helaIndex = obtenerSeleccionValida(scanner, heladoOpciones);

        System.out.println("Seleccione un sabor:");
        for (int i = 0; i < saborOpciones.length; i++) {
            System.out.println((i + 1) + ". " + saborOpciones[i]);
        }
        int saborIndex = obtenerSeleccionValida(scanner, saborOpciones);

        System.out.println("Seleccione el topping:");
        for (int i = 0; i < toppingOpciones.length; i++) {
            System.out.println((i + 1) + ". " + toppingOpciones[i]);
        }
        int toppIndex = obtenerSeleccionValida(scanner, toppingOpciones);

        System.out.println("Seleccione un jarabe: ");
        for (int i = 0; i < jarabeOpciones.length; i++) {
            System.out.println((i + 1) + ". " + jarabeOpciones[i]);
        }
        int jaraIndex = obtenerSeleccionValida(scanner, jarabeOpciones);

        return new Helado(
            heladoOpciones[helaIndex], 
            saborOpciones[saborIndex], 
            toppingOpciones[toppIndex], 
            jarabeOpciones[jaraIndex]
        );
    }
    
    private static Malteada crearMalteadaInteractiva() {
        String[] saborOpciones = {"Vainilla", "Fresa", "Chocolate"};
        String[] lecheOpciones = {"Entera", "Deslactosada", "Almendras"};
        String[] toppingOpciones = {"Crema Batida", "Cereza", "Ninguno"};
        float precioBase = 8000.0f; 

        System.out.println("\n--- CONFIGURAR MALTEADA ---");
        
        System.out.println("Seleccione el sabor base:");
        for (int i = 0; i < saborOpciones.length; i++) {
            System.out.println((i + 1) + ". " + saborOpciones[i]);
        }
        int saborIndex = obtenerSeleccionValida(scanner, saborOpciones);

        System.out.println("Seleccione el tipo de leche:");
        for (int i = 0; i < lecheOpciones.length; i++) {
            System.out.println((i + 1) + ". " + lecheOpciones[i]);
        }
        int lecheIndex = obtenerSeleccionValida(scanner, lecheOpciones);

        System.out.println("Seleccione el topping:");
        for (int i = 0; i < toppingOpciones.length; i++) {
            System.out.println((i + 1) + ". " + toppingOpciones[i]);
        }
        int toppIndex = obtenerSeleccionValida(scanner, toppingOpciones);

        return new Malteada(
            saborOpciones[saborIndex], 
            lecheOpciones[lecheIndex], 
            toppingOpciones[toppIndex], 
            precioBase
        );
    }
    
    //imprimir heladito
    private static void imprimirHelados(Heladeria sucursal) {
        ArrayList<Helado> lista = sucursal.getModelosHelado();
        System.out.println("--- Modelos de Helados en " + sucursal.getDireccion() + " ---");
        if (lista.isEmpty()) {
            System.out.println("No hay modelos de helados registrados.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i + 1) + ". " + lista.get(i));
            }
        }
    }

    // imprimir maltea
    private static void imprimirMalteadas(Heladeria sucursal) {
        ArrayList<Malteada> lista = sucursal.getModelosMalteada();
        System.out.println("--- Modelos de Malteadas en " + sucursal.getDireccion() + " ---");
        if (lista.isEmpty()) {
            System.out.println("No hay modelos de malteadas registrados.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println((i + 1) + ". " + lista.get(i));
            }
        }
    }

    private static void crudHeladosMenu(Heladeria sucursal) {
        int opcion;
        do {
            System.out.println("\n---- HELADOS de " + sucursal.getDireccion() + " ----");
            System.out.println("1. Crear Helado (Modelo)");
            System.out.println("2. Ver Modelos de Helados");
            System.out.println("3. Editar Helado (Modelo)");
            System.out.println("4. Eliminar Helado (Modelo)");
            System.out.println("5. Volver al Menú de Gestión");
            System.out.print("Opción: ");
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                opcion = 0;
            }

            switch(opcion) {
                case 1: // CREAR heladito
                    Helado nuevoHelado = crearHeladoInteractivo();
                    sucursal.getModelosHelado().add(nuevoHelado); 
                    System.out.println(" Modelo de Helado agregado a la sucursal.");
                    break;

                case 2: // LEER helsdito
                    imprimirHelados(sucursal);
                    break;
                
                case 3: // EDITAR heladito
                    imprimirHelados(sucursal);
                    if (sucursal.getModelosHelado().isEmpty()) break;
                    
                    System.out.print("Ingrese el número del Helado a EDITAR: ");
                    if (!scanner.hasNextInt()) { scanner.nextLine(); break; }
                    int indexEdit = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (indexEdit >= 0 && indexEdit < sucursal.getModelosHelado().size()) {
                        Helado heladoActualizado = crearHeladoInteractivo();
                        sucursal.getModelosHelado().set(indexEdit, heladoActualizado);
                        System.out.println("Helado actualizado correctamente.");
                    } else {
                        System.out.println("Índice no válido.");
                    }
                    break;

                case 4: // ELIMINAR heladito
                    imprimirHelados(sucursal);
                    if (sucursal.getModelosHelado().isEmpty()) break;

                    System.out.print("Ingrese el número del Helado a ELIMINAR: ");
                    if (!scanner.hasNextInt()) { scanner.nextLine(); break; }
                    int indexDel = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (indexDel >= 0 && indexDel < sucursal.getModelosHelado().size()) {
                        sucursal.getModelosHelado().remove(indexDel);
                        System.out.println("Helado eliminado correctamente.");
                    } else {
                        System.out.println("Índice no válido.");
                    }
                    break;

                case 5: break; // Bye bye
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    private static void crudMalteadasMenu(Heladeria sucursal) {
        int opcion;
        do {
            System.out.println("\n---- CRUD MALTEADAS de " + sucursal.getDireccion() + " ----");
            System.out.println("1. Crear Malteada (Modelo)");
            System.out.println("2. Ver Modelos de Malteadas");
            System.out.println("3. Editar Malteada (Modelo)");
            System.out.println("4. Eliminar Malteada (Modelo)");
            System.out.println("5. Volver al Menú de Gestión");
            System.out.print("Opción: ");

             if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                opcion = 0;
            }
            
            switch(opcion) {
                case 1: // CREAR maltea
                    Malteada nuevaMalteada = crearMalteadaInteractiva();
                    sucursal.getModelosMalteada().add(nuevaMalteada); 
                    System.out.println("Modelo de Malteada agregado a la sucursal.");
                    break;
                
                case 2: // LEER maltea
                    imprimirMalteadas(sucursal);
                    break;

                case 3: // EDITAR maltea
                    imprimirMalteadas(sucursal);
                    if (sucursal.getModelosMalteada().isEmpty()) break;
                    
                    System.out.print("Ingrese el número de la Malteada a EDITAR: ");
                    if (!scanner.hasNextInt()) { scanner.nextLine(); break; }
                    int indexEdit = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (indexEdit >= 0 && indexEdit < sucursal.getModelosMalteada().size()) {
                        Malteada malteadaActualizada = crearMalteadaInteractiva();
                        sucursal.getModelosMalteada().set(indexEdit, malteadaActualizada);
                        System.out.println("Malteada actualizada correctamente.");
                    } else {
                        System.out.println("Índice no válido.");
                    }
                    break;

                case 4: // ELIMINAR maltea
                    imprimirMalteadas(sucursal);
                    if (sucursal.getModelosMalteada().isEmpty()) break;

                    System.out.print("Ingrese el número de la Malteada a ELIMINAR: ");
                    if (!scanner.hasNextInt()) { scanner.nextLine(); break; }
                    int indexDel = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (indexDel >= 0 && indexDel < sucursal.getModelosMalteada().size()) {
                        sucursal.getModelosMalteada().remove(indexDel);
                        System.out.println("Malteada eliminada correctamente.");
                    } else {
                        System.out.println("Índice no válido.");
                    }
                    break;

                case 5: break; // Bye bye
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }
    
private static void ingresarPedido(Heladeria sucursal) {
    Pedido nuevoPedido = new Pedido();
    int opcionProducto;

    do {
        System.out.println("\n--- TOMAR PEDIDO EN SUCURSAL " + sucursal.getDireccion() + " ---");
        System.out.println("Pedido ID " + nuevoPedido.getId() + " | Total actual: " + String.format("$%.2f", nuevoPedido.calcularTotal()));
        System.out.println("1. Agregar Helado");
        System.out.println("2. Agregar Malteada");
        System.out.println("3. Finalizar Pedido y FACTURAR");
        System.out.println("4. Cancelar Pedido");
        System.out.print("Seleccione una opción: ");

        if (scanner.hasNextInt()) {
            opcionProducto = scanner.nextInt();
            scanner.nextLine();
        } else {
            System.out.println(" Entrada no válida.");
            scanner.nextLine();
            opcionProducto = 0;
        }

        switch (opcionProducto) {
            case 1:
                Helado h = crearHeladoInteractivo();
                nuevoPedido.agregarHelado(h);
                System.out.println(" Helado agregado al pedido.");
                break;
            case 2:
                Malteada m = crearMalteadaInteractiva();
                nuevoPedido.agregarMalteada(m);
                System.out.println(" Malteada agregada al pedido.");
                break;
            case 3:
                // Finalizar 
                break;
            case 4:
               
                System.out.println(" Pedido ID " + nuevoPedido.getId() + " CANCELADO.");
                return; 
            default:
                System.out.println(" Opción de producto no válida.");
        }
    } while (opcionProducto != 3);

    if (nuevoPedido.getItemsHelado().isEmpty() && nuevoPedido.getItemsMalteada().isEmpty()) {
         System.out.println("⚠️ Pedido finalizado sin productos. No se guarda.");
         return;
    }

    sucursal.agregarPedido(nuevoPedido);
    System.out.println("\n--- PEDIDO GUARDADO EXITOSAMENTE ---");
    
    imprimirFactura(sucursal, nuevoPedido);
}

    private static void menuGestionProductos(Heladeria sucursal) {
        int opcion;

        do {
            System.out.println("\n<<< GESTIÓN DE PRODUCTOS EN: " + sucursal.getDireccion() + " >>>");
            System.out.println("1. menu Helados");
            System.out.println("2. menu Malteadas");
            System.out.println("3. Crear un Pedido");
            System.out.println("4. Volver al Menú de Sucursales");
            System.out.print("Seleccione una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println(" Entrada no válida.");
                scanner.nextLine();
                opcion = 0;
            }

            switch (opcion) {
                case 1: crudHeladosMenu(sucursal); break;
                case 2: crudMalteadasMenu(sucursal); break;
                case 3: ingresarPedido(sucursal); break;
                case 4: System.out.println("Volviendo al Menú Principal."); break;
                default: System.out.println(" Opción no válida.");
            }
        } while (opcion != 4);
    }

    private static void gestionarSucursalMenu() {
        verHeladeriasMenu();
        ArrayList<Heladeria> lista = administrador.getListaHeladerias();
        if (lista.isEmpty()) {
            System.out.println(" No hay sucursales para gestionar. Cree una primero (Opción 1).");
            return;
        }

        System.out.print("Ingrese el ID de la sucursal que desea gestionar: ");
        if (!scanner.hasNextInt()) {
            System.out.println(" ID inválido.");
            scanner.nextLine();
            return;
        }
        int idSucursal = scanner.nextInt();
        scanner.nextLine();

        Heladeria sucursal = administrador.buscarHeladeria(idSucursal);

        if (sucursal == null) {
            System.out.println(" Sucursal con ID " + idSucursal + " no encontrada.");
            return;
        }
        
        menuGestionProductos(sucursal);
    }
    
    private static void agregarHeladeriaMenu() {
        System.out.print("Ingrese la dirección de la nueva sucursal: ");
        String direccion = scanner.nextLine();
        administrador.agregarHeladeria(direccion);
    }
    
    private static void verHeladeriasMenu() {
        ArrayList<Heladeria> lista = administrador.getListaHeladerias();
        if (lista.isEmpty()) {
            System.out.println("--- No hay sucursales registradas. ---");
            return;
        }
        System.out.println("\n--- LISTA DE SUCURSALES ---");
        for (Heladeria h : lista) {
            System.out.println(h);
        }
    }

    private static void editarHeladeriaMenu() {
        verHeladeriasMenu();
        if (administrador.getListaHeladerias().isEmpty()) return;

        System.out.print("Ingrese el ID de la sucursal a editar: ");
        if (!scanner.hasNextInt()) {
             System.out.println(" ID inválido.");
             scanner.nextLine();
             return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Ingrese la nueva dirección: ");
        String nuevaDireccion = scanner.nextLine();
        
        administrador.editarHeladeria(id, nuevaDireccion);
    }

    private static void eliminarHeladeriaMenu() {
        verHeladeriasMenu();
        if (administrador.getListaHeladerias().isEmpty()) return;

        System.out.print("Ingrese el ID de la sucursal a eliminar: ");
        if (!scanner.hasNextInt()) {
             System.out.println(" ID inválido.");
             scanner.nextLine();
             return;
        }
        int id = scanner.nextInt();
        scanner.nextLine();
        
        administrador.eliminarHeladeria(id);
    }

    public static void main(String[] args) {
        int opcion;
        
        do {
            System.out.println("\n--- MENÚ PRINCIPAL SUCURSAL ---");
            System.out.println("1. Agregar Sucursal");
            System.out.println("2. Ver Sucursales");
            System.out.println("3. Editar Sucursal");
            System.out.println("4. Eliminar Sucursal");
            System.out.println("5. GESTIONAR PRODUCTOS DE SUCURSAL ");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
                
                switch (opcion) {
                    case 1: agregarHeladeriaMenu(); break;
                    case 2: verHeladeriasMenu(); break;
                    case 3: editarHeladeriaMenu(); break;
                    case 4: eliminarHeladeriaMenu(); break;
                    case 5: gestionarSucursalMenu(); break;
                    case 6:
                        System.out.println("Saliendo del sistema de gestión.");
                        break;
                    default:
                        System.out.println(" Opción no válida.");
                }
            } else {
                System.out.println(" Entrada no válida. Ingrese un número.");
                scanner.nextLine(); 
                opcion = 0;
            }
        } while (opcion != 6);
        
        scanner.close();
    }
    
    private static void imprimirFactura(Heladeria sucursal, Pedido pedido) {
    System.out.println("\n========================================");
    System.out.println("          FACTURA DE VENTA ");
    System.out.println("========================================");
    System.out.println("SUCURSAL: " + sucursal.getDireccion());
    System.out.println("FECHA: " + java.time.LocalDateTime.now().toLocalDate());
    System.out.println("----------------------------------------");
    

    System.out.println(pedido.toString());
    
    System.out.println("\nGRACIAS POR SU COMPRA.");
    System.out.println("========================================\n");
}
}