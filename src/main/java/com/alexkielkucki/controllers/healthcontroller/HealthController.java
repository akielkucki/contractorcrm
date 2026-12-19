package com.alexkielkucki.controllers.healthcontroller;

import io.javalin.http.Context;

public class HealthController {
    public static void get(Context ctx) {
        ctx.header("Content-Type", "application/json");
        ctx.result("{\"status\": \"ok\"}");
        ctx.status(200);
    }
}
