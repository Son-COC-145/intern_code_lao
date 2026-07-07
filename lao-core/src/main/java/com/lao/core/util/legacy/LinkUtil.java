package com.lao.core.util.legacy;

import com.lao.core.util.StringUtils;

public class LinkUtil {

  String domain;
  String shareLink;
  String previewFile;
  String firstFrameFile;

  private String getFullLink(String bucket, String path) {
    if (StringUtils.isBlank(domain)
        || (
        !domain.startsWith(Constants.HTTP_URL_PREFIX)
            && !domain.startsWith(Constants.HTTPS_URL_PREFIX))
        || (StringUtils.isBlank(path) && StringUtils.isBlank(bucket))) {
      return null;
    } else {
      if (bucket != null
          && (bucket.startsWith(Constants.HTTP_URL_PREFIX)
          || bucket.startsWith(Constants.HTTPS_URL_PREFIX))
      ) {
        return bucket;
      }
      if (path != null
          && (path.startsWith(Constants.HTTP_URL_PREFIX)
          || path.startsWith(Constants.HTTPS_URL_PREFIX))
      ) {
        return path;
      }
      return domain + ((bucket == null ? "" : (bucket.startsWith("/") ? bucket : ("/") + bucket))
          + (path == null ? "" : (path.startsWith("/") ? path : ("/") + path))).replaceAll("//",
          "/");
    }
  }

  public String getLinkWithDefault(String bucket, String path, String imageDefault) {
    if (!StringUtils.isBlank(path) && !StringUtils.isBlank(linkCache.domain)) {
      StringBuilder builder = new StringBuilder(linkCache.domain);
      if (linkCache.domain.endsWith("/") || bucket.startsWith("/")) {
        builder.append(bucket);
      } else {
        builder.append("/").append(bucket);
      }
      String[] tmps = path.split("/");
      for (int i = 0; i < tmps.length; i++) {
        if (!StringUtils.isBlank(path)) {
          if (i == tmps.length - 1) {
            builder.append("/").append(imageDefault);
          } else {
            builder.append("/").append(tmps[i]);
          }
        }
      }
      return builder.toString();
    }
    return null;
  }

  private static LinkUtil linkCache;

  public static void init(
      String domain, String shareLink, String previewFile,
      String firstFrameFile, String imgSize
  ) {
    linkCache = new LinkUtil();
    linkCache.domain = domain;
    linkCache.shareLink = shareLink;
    linkCache.firstFrameFile = firstFrameFile;
    linkCache.previewFile = previewFile;
  }

  private static String initImageSize(String image, String size) {
    if (!StringUtils.isBlank(image) && !StringUtils.isBlank(size)) {
      String[] tmps = image.split("\\.");
      if (tmps.length <= 1) {
        return image;
      }
      StringBuilder builder = new StringBuilder();
      for (int i = 0; i < tmps.length - 2; i++) {
        builder.append(i > 0 ? "." : "").append(tmps[i]);
      }
      builder.append(tmps[tmps.length - 2]).append(size).append(".").append(tmps[tmps.length - 1]);
      return builder.toString();
    }
    return image;
  }

  public static String getUrl(String bucket, String path) {
    return linkCache.getFullLink(bucket, initImageSize(path, null));
  }

  public static String getUrl(String image) {
    return linkCache.getFullLink(null, initImageSize(image, null));
  }

  public static String getUrlWithSize(String bucket, String path, String size) {
    return linkCache.getFullLink(bucket, initImageSize(path, size));
  }

  public static String getUrlWithSize(String image, String size) {
    return linkCache.getFullLink(null, initImageSize(image, size));
  }

  public static String getShareLink(Long videoId, String slug) {
    if (videoId != null && !StringUtils.isBlank(linkCache.shareLink)) {
      if (linkCache.shareLink.contains("@")) {
        return linkCache.shareLink.replace("@VIDEOID@", videoId.toString())
            .replace("@SLUG@", slug == null ? "" : slug);
      } else {
        return String.format(linkCache.shareLink, videoId, slug == null ? "" : slug);
      }
    }
    return null;
  }

  public static String getPreviewImage(String bucket, String path) {
    if (StringUtils.isBlank(bucket) || StringUtils.isBlank(path)) {
      return null;
    }
    return linkCache.getLinkWithDefault(bucket, path, linkCache.previewFile);
  }

  public static String getFirstFrameImage(String bucket, String path) {
    if (StringUtils.isBlank(bucket) || StringUtils.isBlank(path)) {
      return null;
    }
    return linkCache.getLinkWithDefault(bucket, path, linkCache.firstFrameFile);
  }
}
