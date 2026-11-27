package io.github.maogemao98.commonutils.media;

/** Identifies an asset; credentials and platform URLs are deliberately not stored here. */
public final class MediaDownloadRequest {
    public enum Platform {
        YOUTUBE, TIKTOK, BILIBILI, DOUYIN, KUAISHOU, X, XIAOHONGSHU
    }

    private final Platform platform;
    private final String assetId;

    public MediaDownloadRequest(Platform platform, String assetId) {
        if (platform == null) {
            throw new IllegalArgumentException("platform must not be null");
        }
        if (assetId == null || assetId.trim().isEmpty()) {
            throw new IllegalArgumentException("assetId must not be blank");
        }
        this.platform = platform;
        this.assetId = assetId;
    }

    public Platform getPlatform() {
        return platform;
    }

    public String getAssetId() {
        return assetId;
    }
}
