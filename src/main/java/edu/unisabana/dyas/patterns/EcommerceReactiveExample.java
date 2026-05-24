package edu.unisabana.dyas.patterns;

import io.reactivex.Observable;
import java.util.Arrays;
import java.util.List;

// ============================================================
//  MODELO: Representa un pedido en la tienda
// ============================================================
class Order {
    private final String id;
    private final String customer;
    private final String product;
    private final String category;
    private final int quantity;
    private final double pricePerUnit;
    private final String status; // "CONFIRMED" o "PENDING"

    public Order(String id, String customer, String product,
                 String category, int quantity, double pricePerUnit, String status) {
        this.id = id;
        this.customer = customer;
        this.product = product;
        this.category = category;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.status = status;
    }

    public String getId()           { return id; }
    public String getCustomer()     { return customer; }
    public String getProduct()      { return product; }
    public String getCategory()     { return category; }
    public int getQuantity()        { return quantity; }
    public double getPricePerUnit() { return pricePerUnit; }
    public String getStatus()       { return status; }
    public double getTotal()        { return quantity * pricePerUnit; }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s x%d = $%.2f (%s)",
                id, customer, product, quantity, getTotal(), status);
    }
}

// ============================================================
//  Paso 4 — Ejemplo propio: procesamiento reactivo de pedidos
//  Operadores: merge, filter, map, flatMap, reduce, zip
// ============================================================
public class EcommerceReactiveExample {

    public static void main(String[] args) {

        List<Order> webOrders = Arrays.asList(
            new Order("W001", "Ana",    "Laptop",      "Electronica", 1, 1200.00, "CONFIRMED"),
            new Order("W002", "Carlos", "Mouse",       "Electronica", 2,   25.00, "PENDING"),
            new Order("W003", "Laura",  "Camiseta",    "Ropa",        3,   30.00, "CONFIRMED"),
            new Order("W004", "Pedro",  "Auriculares", "Electronica", 1,   80.00, "CONFIRMED")
        );

        List<Order> mobileOrders = Arrays.asList(
            new Order("M001", "Sofia",  "Teclado",  "Electronica", 1,   60.00, "CONFIRMED"),
            new Order("M002", "Diego",  "Pantalon", "Ropa",        2,   45.00, "PENDING"),
            new Order("M003", "Valeria","Monitor",  "Electronica", 1,  350.00, "CONFIRMED")
        );

        Observable<Order> allOrders = Observable.merge(
            Observable.fromIterable(webOrders),
            Observable.fromIterable(mobileOrders)
        );

        // OPERADOR 1: merge — unifica pedidos web y móvil en un solo flujo
        System.out.println("===== TODOS LOS PEDIDOS RECIBIDOS =====");
        allOrders.subscribe(order -> System.out.println("  Pedido: " + order));

        // OPERADOR 2: filter + OPERADOR 3: map — solo confirmados, con resumen legible
        System.out.println("\n===== PEDIDOS CONFIRMADOS =====");
        allOrders
            .filter(order -> "CONFIRMED".equals(order.getStatus()))
            .map(order -> String.format(
                "Pedido %s | Cliente: %-8s | Producto: %-12s | Total: $%.2f",
                order.getId(), order.getCustomer(), order.getProduct(), order.getTotal()
            ))
            .subscribe(summary -> System.out.println("  " + summary));

        // OPERADOR 4: flatMap — expande cantidad en ítems individuales para inventario
        System.out.println("\n===== ITEMS INDIVIDUALES PARA INVENTARIO =====");
        allOrders
            .filter(order -> "CONFIRMED".equals(order.getStatus()))
            .flatMap(order -> Observable.range(1, order.getQuantity())
                .map(i -> String.format("1 unidad de '%s' para %s (Pedido %s)",
                        order.getProduct(), order.getCustomer(), order.getId())))
            .subscribe(item -> System.out.println("  - " + item));

        // OPERADOR 5: reduce — ingreso total de pedidos confirmados
        System.out.println("\n===== INGRESO TOTAL DE LA TIENDA =====");
        allOrders
            .filter(order -> "CONFIRMED".equals(order.getStatus()))
            .map(Order::getTotal)
            .reduce(0.0, Double::sum)
            .subscribe(total ->
                System.out.println("  Ingresos totales (pedidos confirmados): $"
                    + String.format("%.2f", total))
            );

        // OPERADOR 6: zip — empareja cada pedido confirmado con un código de envío
        System.out.println("\n===== ASIGNACION DE CODIGOS DE ENVIO =====");
        Observable<Order> confirmedOrders = Observable.merge(
            Observable.fromIterable(webOrders),
            Observable.fromIterable(mobileOrders)
        ).filter(order -> "CONFIRMED".equals(order.getStatus()));

        Observable<String> shippingCodes = Observable.just(
            "SHIP-AA1001", "SHIP-AA1002", "SHIP-AA1003",
            "SHIP-AA1004", "SHIP-AA1005"
        );

        Observable.zip(confirmedOrders, shippingCodes,
            (order, code) -> String.format(
                "Pedido %s (%s) -> Guia de envio: %s",
                order.getId(), order.getCustomer(), code
            )
        ).subscribe(line -> System.out.println("  " + line));

        System.out.println("\n===== FIN DEL PROCESAMIENTO =====");
    }
}
