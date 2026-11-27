# MediaDownloader example

A small Java 8-compatible example for saving media streams supplied by an authorized platform integration. This is a downloader abstraction, **not** a set of platform API integrations.

## Example

```java
MediaDownloadRequest request = new MediaDownloadRequest(
    MediaDownloadRequest.Platform.YOUTUBE, "your-authorized-asset-id");

// Implement this with the platform's official API/SDK and its authorization flow.
AuthorizedMediaSource source = authorizedRequest -> officialClient.openAuthorizedMediaStream(
    authorizedRequest.getAssetId());

MediaDownloader downloader = new AuthorizedMediaDownloader(source);
Path savedFile = downloader.download(request, Paths.get("downloads/video.mp4"),
    bytes -> System.out.println("Downloaded " + bytes + " bytes"));
```

The `officialClient` call above is illustrative; it is not included in this repository. Implement `AuthorizedMediaSource` using the relevant platform's official API and only return a stream when the account and asset are permitted to be downloaded. Platform API availability and terms vary; this library does not scrape pages, bypass authentication/access controls, or circumvent DRM or other restrictions. Never commit API tokens or other credentials.

The downloader writes to a temporary file first and moves it into place after a successful transfer. Progress reports cumulative bytes; total size is not assumed to be available.
