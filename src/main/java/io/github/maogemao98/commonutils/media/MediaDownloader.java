package io.github.maogemao98.commonutils.media;

import java.io.IOException;
import java.nio.file.Path;

/** Downloads media exposed by an authorized platform integration. */
public interface MediaDownloader {
    /**
     * Downloads the requested asset to {@code destination}.
     *
     * @param request identifier for an asset the caller is authorized to access
     * @param destination local destination path
     * @param progressListener receives cumulative downloaded byte counts
     * @return the destination path
     * @throws IOException if the authorized source or local file operation fails
     */
    Path download(MediaDownloadRequest request, Path destination,
                  DownloadProgressListener progressListener) throws IOException;
}
