package org.acme.getting.started;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class ImageService {

    @Inject
    @RestClient
    PicsumClient picsumClient;

    public byte[] getRandomImage(int width, int height) {
        return picsumClient.getImage(width, height);
    }
}