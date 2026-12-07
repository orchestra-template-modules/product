package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class ProductResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(ProductResources)

    @Path("/product")
    static void product() {
        logger.info("Save product called");
    }
}
