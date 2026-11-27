package io.github.maogemao98.commonutils.media;

/** Opens a stream using an official API/SDK after checking the caller's authorization. */
public interface AuthorizedMediaSource {
    /**
     * Return a readable stream for the requested asset.
     * Implementations should use the platform's official integration and must not
     * bypass access controls or return media the caller is not allowed to download.
     */
    java.io.InputStream openStream(MediaDownloadRequest request) throws java.io.IOException;
}
