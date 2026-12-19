package com.alexkielkucki;

import com.alexkielkucki.controllers.healthcontroller.HealthController;
import com.alexkielkucki.controllers.healthcontroller.customercontroller.CustomerController;
import io.javalin.Javalin;

public class Main {
    static void main() {
        CustomerController.aggregateMockCustomerData();
        Javalin _ = Javalin.create(cfg-> {
            cfg.routes.get("/", HealthController::get);
            cfg.routes.get("/api/v1/customers", CustomerController::getMany);
            cfg.routes.get("/api/v1/customers/{id}", CustomerController::getOne);
//            cfg.routes.post("/api/v1/customers/{id}", );
        }).start(7000);

    }
}
