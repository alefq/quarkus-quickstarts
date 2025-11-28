package org.acme.getting.started;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "picsum")
public interface PicsumClient {

    @GET
    @Path("/{width}/{height}")
    @Produces("image/jpeg")
    byte[] getImage(@PathParam("width") int width, @PathParam("height") int height);
}