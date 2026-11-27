package io.github.maogemao98.commonutils.media;

/** Receives cumulative download progress in bytes. */
public interface DownloadProgressListener {
    DownloadProgressListener NO_OP = new DownloadProgressListener() {
        @Override
        public void onProgress(long bytesDownloaded) {
            // Intentionally empty.
        }
    };

    void onProgress(long bytesDownloaded);
}
