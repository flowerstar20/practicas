package bot;

// ============================================================
//  LogicaBot.java  ->  ESTE ES EL ARCHIVO DEL ALUMNO
//  Aquí va la lógica de tu bot. Por ahora hace lo más simple:
//  recibe un mensaje y responde con ese mismo mensaje.
//  En clase vamos a crecerlo desde aquí.
// ============================================================
public class LogicaBot {

    String[] nombres = new String[30];
    double[] precios = new double[30];
    int[] existencias = new int[30];
    int n = 0;

    int estado = 0; // 0=inactivo, 1=menu, 2=nom, 3=prec, 4=exist, 5=buscar, 6=vender_nom, 7=vender_cant
    String auxNombre = "";
    double auxPrecio = 0;
    int posVenta = -1;

    public String responder(String mensaje) {
        if (mensaje == null) return "Escribe algo.";
        String msg = mensaje.trim();
        String low = msg.toLowerCase();

        if (estado == 0) {
            if (low.equals("hola") || low.equals("menu") || low.equals("menú")) {
                estado = 1;
                return "MENU: 1. Agregar producto | 2. Mostrar inventario | 3. Buscar producto | 4. Vender | 5. Reporte | 6. Salir. Escribe una opcion:";
            }
            return "Escribe hola para empezar.";
        }

        if (low.equals("cancelar")) {
            estado = 1;
            auxNombre = "";
            auxPrecio = 0;
            posVenta = -1;
            return "Cancelado. MENU: 1. Agregar producto | 2. Mostrar inventario | 3. Buscar producto | 4. Vender | 5. Reporte | 6. Salir.";
        }

        if (low.equals("hola") || low.equals("menu") || low.equals("menú")) {
            estado = 1;
            return "MENU: 1. Agregar producto | 2. Mostrar inventario | 3. Buscar producto | 4. Vender | 5. Reporte | 6. Salir.";
        }

        if (estado == 1) {
            if (msg.equals("1")) {
                if (n >= 30) return "El inventario ya esta lleno (30). 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
                estado = 2;
                return "Nombre del producto:";
            } else if (msg.equals("2")) {
                if (n == 0) return "El inventario esta vacio. 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
                String s = "Inventario: ";
                for (int i = 0; i < n; i++) {
                    s = s + (i + 1) + ") " + nombres[i] + " $" + precios[i] + " (" + existencias[i] + " pzas) ";
                }
                return s + "| 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
            } else if (msg.equals("3")) {
                if (n == 0) return "Inventario vacio. 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
                estado = 5;
                return "Nombre del producto a buscar:";
            } else if (msg.equals("4")) {
                if (n == 0) return "Inventario vacio. 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
                estado = 6;
                return "Nombre del producto a vender:";
            } else if (msg.equals("5")) {
                if (n == 0) return "Inventario vacio. Valor total: $0.00 | 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
                double total = 0;
                int caro = 0;
                for (int i = 0; i < n; i++) {
                    total = total + (precios[i] * existencias[i]);
                    if (precios[i] > precios[caro]) caro = i;
                }
                return "Valor total del inventario: $" + String.format("%.2f", total) + " | Producto mas caro: " + nombres[caro] + " ($" + precios[caro] + ") | 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
            } else if (msg.equals("6")) {
                estado = 0;
                auxNombre = "";
                auxPrecio = 0;
                posVenta = -1;
                return "Adios, escribe hola cuando quieras volver.";
            } else {
                return "Opcion no valida. 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
            }
        }

        if (estado == 2) {
            auxNombre = msg;
            estado = 3;
            return "Precio del producto:";
        }

        if (estado == 3) {
            try {
                double p = Double.parseDouble(msg);
                if (p <= 0) return "El precio debe ser mayor que 0. Intenta de nuevo:";
                auxPrecio = p;
                estado = 4;
                return "Existencia:";
            } catch (Exception e) {
                return "Numero invalido, ingresa el precio:";
            }
        }

        if (estado == 4) {
            try {
                int ex = Integer.parseInt(msg);
                if (ex < 0) return "La existencia no puede ser negativa. Intenta de nuevo:";
                nombres[n] = auxNombre;
                precios[n] = auxPrecio;
                existencias[n] = ex;
                n++;
                String res = "Agregado: " + auxNombre + " $" + auxPrecio + " x" + ex + ". ";
                auxNombre = "";
                auxPrecio = 0;
                estado = 1;
                return res + "1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
            } catch (Exception e) {
                return "Numero entero invalido, ingresa la existencia:";
            }
        }

        if (estado == 5) {
            estado = 1;
            for (int i = 0; i < n; i++) {
                if (nombres[i].equalsIgnoreCase(msg)) {
                    return "Encontrado: " + nombres[i] + " | Precio: $" + precios[i] + " | Existencia: " + existencias[i] + " | 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
                }
            }
            return "Ese producto no esta registrado. 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
        }

        if (estado == 6) {
            for (int i = 0; i < n; i++) {
                if (nombres[i].equalsIgnoreCase(msg)) {
                    posVenta = i;
                    estado = 7;
                    return "Cuantas piezas se venden?";
                }
            }
            estado = 1;
            return "Ese producto no existe. 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
        }

        if (estado == 7) {
            try {
                int cant = Integer.parseInt(msg);
                if (cant <= 0) return "La cantidad debe ser mayor que 0. Cuantas piezas se venden?";
                if (cant > existencias[posVenta]) {
                    int quedan = existencias[posVenta];
                    posVenta = -1;
                    estado = 1;
                    return "No alcanza, solo quedan " + quedan + " y no se vendio. 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
                }
                existencias[posVenta] = existencias[posVenta] - cant;
                int rest = existencias[posVenta];
                posVenta = -1;
                estado = 1;
                return "Venta hecha, quedan " + rest + ". 1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
            } catch (Exception e) {
                return "Ingresa un numero entero valido:";
            }
        }

        estado = 1;
        return "1.Agregar 2.Mostrar 3.Buscar 4.Vender 5.Reporte 6.Salir";
    }
}