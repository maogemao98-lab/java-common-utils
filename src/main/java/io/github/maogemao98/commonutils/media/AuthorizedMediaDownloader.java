package io.github.maogemao98.commonutils.media;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;

/** Saves streams supplied by an authorized platform integration to a local file. */
public final class AuthorizedMediaDownloader implements MediaDownloader {
    private final AuthorizedMediaSource source;

    public AuthorizedMediaDownloader(AuthorizedMediaSource source) {
        if (source == null) {
            throw new IllegalArgumentException("source must not be null");
        }
        this.source = source;
    }

    @Override
    public Path download(MediaDownloadRequest request, Path destination,
                         DownloadProgressListener progressListener) throws IOException {
        if (request == null || destination == null) {
            throw new IllegalArgumentException("request and destination must not be null");
        }
        final DownloadProgressListener listener = progressListener == null
                ? DownloadProgressListener.NO_OP : progressListener;
        final Path target = destination.toAbsolutePath();
        final Path parent = target.getParent();
        if (parent == null) {
            throw new IOException("destination must have a parent directory");
        }
        Files.createDirectories(parent);
        final Path temporary = Files.createTempFile(parent, "media-download-", ".part");
        boolean moved = false;
        try {
            try (InputStream input = source.openStream(request);
                 OutputStream output = Files.newOutputStream(temporary,
                         StandardOpenOption.WRITE, StandardOpenOption.TRUNCATE_EXISTING)) {
                byte[] buffer = new byte[8192];
                long total = 0;
                int count;
                while ((count = input.read(buffer)) != -1) {
                    output.write(buffer, 0, count);
                    total += count;
                    listener.onProgress(total);
                }
            }
            try {
                Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporary, target, StandardCopyOption.REPLACE_EXISTING);
            }
            moved = true;
            return target;
        } finally {
            if (!moved) {
                Files.deleteIfExists(temporary);
            }
        }
    }
}
