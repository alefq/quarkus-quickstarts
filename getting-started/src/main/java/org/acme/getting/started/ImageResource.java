package org.acme.getting.started;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;

@Path("/image")
public class ImageResource {

    @Inject
    ImageService imageService;

    @GET
    @Path("/{width}/{height}")
    @Produces("image/jpeg")
    public Response getImage(@PathParam("width") int width, @PathParam("height") int height) {
        byte[] imageBytes = imageService.getRandomImage(width, height);
        
        return Response.ok(imageBytes)
                .header("Content-Type", "image/jpeg")
                .header("Content-Disposition", "inline; filename=\"picsum-image.jpg\"")
                .build();
    }

    @GET
    @Produces("image/jpeg")
    public Response getDefaultImage() {
        // Imagen por defecto de 800x600
        return getImage(800, 600);
    }
}