package com.alexkielkucki.controllers.healthcontroller.customercontroller;

import com.alexkielkucki.models.Customer;
import io.javalin.http.Context;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class CustomerController {
    private static final Map<UUID, Customer> CUSTOMER_MAP = new HashMap<>();

    public static void aggregateMockCustomerData() {
        List<Customer> customers = List.of(
                new Customer("John Doe", "123 Main St", "215-555-0101"),
                new Customer("Michael Anderson", "782 Maple Ave", "267-555-0103"),
                new Customer("Sarah Mitchell", "134 Oak Ridge Rd", "215-555-0104"),
                new Customer("David Thompson", "921 Willow Ln", "267-555-0105"),
                new Customer("Emily Rodriguez", "347 Cedar Dr", "484-555-0106"),
                new Customer("Robert Williams", "562 Pine St", "215-555-0107"),
                new Customer("Jessica Martinez", "189 Walnut Ave", "267-555-0108"),
                new Customer("Christopher Davis", "743 Highland Rd", "610-555-0109"),
                new Customer("Amanda Wilson", "298 Meadow Ln", "215-555-0110"),
                new Customer("Daniel Russo", "615 County Line Rd", "267-555-0111"),
                new Customer("Ashley Carter", "832 York Rd", "215-555-0112"),
                new Customer("Matthew Sullivan", "417 Bristol Rd", "484-555-0113"),
                new Customer("Nicole Bennett", "965 Valley View Dr", "215-555-0114"),
                new Customer("Anthony Romano", "254 Street Rd", "267-555-0115"),
                new Customer("Lauren Campbell", "678 Chestnut St", "610-555-0116"),
                new Customer("Brandon Cooper", "391 Huntingdon Pike", "215-555-0117"),
                new Customer("Rachel Green", "847 Sunset Blvd", "267-555-0118"),
                new Customer("Andrew Peterson", "526 Maplewood Dr", "484-555-0119"),
                new Customer("Victoria Collins", "173 Woodcrest Ave", "215-555-0120")
        );

        customers.forEach(customer -> CUSTOMER_MAP.put(customer.getId(), customer));
    }
    public static void getMany(Context ctx) {
        ctx.json(CUSTOMER_MAP);
        ctx.status(200);
    }

    public static void getOne(Context ctx) {
        if (ctx.pathParam("id").isEmpty()) {
            ctx.json(resultError(400, "Invalid customer id"));
        }
        UUID id = UUID.fromString(ctx.pathParam("id"));
        if (!CUSTOMER_MAP.containsKey(id)) {
            ctx.json(resultError(404, "Customer not found"));
        }
        ctx.json(CUSTOMER_MAP.get(id)).status(200);
    }
    private static Map<String, Object> resultError(int errorCode, String errorMessage) {
        return Map.of("error", errorCode, "message", errorMessage);
    }
}
