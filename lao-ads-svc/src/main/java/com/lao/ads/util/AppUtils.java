package com.lao.ads.util;

import java.lang.reflect.Field;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.regex.Pattern;

import com.lao.ads.enums.ErrorCode;
import com.lao.core.exception.core.ValidationException;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.commons.lang3.StringUtils;

@Slf4j
public class AppUtils {

  private AppUtils() {
  }

  public static String makeThumbnailResize(
      String path,
      Integer id,
      Integer thumbVersion,
      String name,
      Integer width,
      Integer height
  ) {
    String resp = "";
    if (!Objects.isNull(id) &&
        !Objects.isNull(name) &&
        !Objects.isNull(thumbVersion)) {
      String fileName = String.valueOf(id)
          .concat(".jpg?v=")
          .concat(String.valueOf(thumbVersion))
          .concat("&w=")
          .concat(String.valueOf(width))
          .concat("&h=")
          .concat(String.valueOf(height));
      resp = path.concat("/").concat(fileName);
    }
    return resp;
  }

  public static String vietNamTextToNormalText(String value) {
    String nfdNormalizedString = Normalizer.normalize(value, Normalizer.Form.NFD);
    Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
    return pattern.matcher(nfdNormalizedString).replaceAll("");
  }

  public static String formatView(Integer view) {
    String resp;
    if (view <= 999) {
      resp = String.valueOf(view);
    } else if (view < 1000000) {
      double viewsInThousands = view / 1000.0;
      if (view % 1000 == 0) {
        resp = String.format("%dK", (int) viewsInThousands);
      } else {
        viewsInThousands = Math.round(viewsInThousands * 10.0) / 10.0;
        resp = String.format("%.1fK", viewsInThousands);
      }
    } else {
      double viewsInMillions = view / 1000000.0;
      if (view % 1000000 == 0) {
        resp = String.format("%dM", (int) viewsInMillions);
      } else {
        viewsInMillions = Math.round(viewsInMillions * 10.0) / 10.0;
        resp = String.format("%.1fM", viewsInMillions);
      }
    }
    return resp;
  }

  public static String formatDuration(Integer durationInSeconds) {
    String resp;
    if (Objects.isNull(durationInSeconds)) {
      resp = null;
    } else {
      Duration duration = Duration.of(durationInSeconds, ChronoUnit.SECONDS);
      Long hours = duration.toHours();
      Integer minutes = duration.toMinutesPart();
      if (hours.equals(0L)) {
        resp = String.format("%02d phút", minutes);
      } else {
        if (minutes.equals(0)) {
          resp = String.format("%02d giờ", hours);
        } else {
          resp = String.format("%02d giờ %02d phút", hours, minutes);
        }
      }
    }

    return resp;
  }

  public static int getProcess(Integer duration, Integer currentTime) {
    int resp;
    if (currentTime >= duration) {
      resp = 100;
    } else {
      resp = (currentTime * 100) / duration;
    }
    return resp;
  }

  public static boolean isNullOrEmpty(String value) {
    return (value == null) || (value.trim().isEmpty());
  }

  public static String removeVietnameseAccents(String str) {
    String normalized = Normalizer.normalize(str, Normalizer.Form.NFD);
    Pattern pattern = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
    return pattern.matcher(normalized)
        .replaceAll("")
        .replace('đ', 'd')
        .replace('Đ', 'D');
  }

  public static String convertToUnderscore(String input) {
    return removeVietnameseAccents(input).toLowerCase().replaceAll("\\s+", "-") + ".html";
  }

  public static String genLinkUrlM3u8(String filePath, String fileBucket, String domain) {
    String urlConvert = "/" + fileBucket + "/" + filePath;
    String token = hash(urlConvert);
    String timestamp = String.valueOf(System.currentTimeMillis());
    return domain + urlConvert + "?timestamp=" + timestamp + "&token=" + token;
  }

  public static String genLinkUrlM3u8(
      String filePath,
      String fileBucket,
      String domain,
      String md5Tail
  ) {
    val now = Instant.now().plus(Duration.ofMinutes(1));
    val timestamp = String.valueOf(now.toEpochMilli() / 1000);
    val urlConvert = "/" + fileBucket + "/" + filePath;
    val token = hash(urlConvert + timestamp + md5Tail);
    return domain + urlConvert + "?timestamp=" + timestamp + "&token=" + token;
  }

  @SuppressWarnings("squid:S112")
  public static String hash(String input) {
    MessageDigest md;
    String result;
    try {
      md = MessageDigest.getInstance("MD5");
      md.update(input.getBytes());
      BigInteger bi = new BigInteger(1, md.digest());
      result = bi.toString(16);
    } catch (NoSuchAlgorithmException e) {
      throw new RuntimeException(e);
    }
    return result;
  }
  public static String getDayOfWeekInVietnamese(DayOfWeek dayOfWeek) {
      return switch (dayOfWeek) {
          case MONDAY -> "T2";
          case TUESDAY -> "T3";
          case WEDNESDAY -> "T4";
          case THURSDAY -> "T5";
          case FRIDAY -> "T6";
          case SATURDAY -> "T7";
          case SUNDAY -> "CN";
          default -> "";
      };
  }
  public static String convertDate(String yyyymmdd) {
    DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");

    LocalDate date = LocalDate.parse(yyyymmdd, inputFormatter);

    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    return date.format(outputFormatter);
  }

  public static LocalDateTime parseExpirationTime(String expiration) {
    LocalDateTime expirationTime;
    try {
      // Try parsing as ISO 8601 format (e.g., "2024-08-05T09:43:39.276Z")
      expirationTime = LocalDateTime.parse(expiration, DateTimeFormatter.ISO_DATE_TIME);
    } catch (Exception e) {
      try {
        // If parsing fails, try treating the expiration as a Unix timestamp
        long epochSeconds = Long.parseLong(expiration);
        expirationTime = LocalDateTime.ofInstant(Instant.ofEpochSecond(epochSeconds), ZoneOffset.UTC);
      } catch (NumberFormatException ex) {
        log.error("Unknown expiration time format: " + expiration);
        expirationTime = null;
      }
    }
    return expirationTime;
  }

  public static long getDurationFromExpireTime(String expiration) {
    LocalDateTime expirationTime = parseExpirationTime(expiration);
    // Calculate the TTL based on the expiration time
    return Duration.between(LocalDateTime.now(ZoneId.of("Asia/Ho_Chi_Minh")), expirationTime).getSeconds();
  }

  public static String convertYYYYMMDDToDDMMYYYY(String date) {
    if (date == null || date.length() != 8) {
      return date;
    }

    // Extract year, month, and day
    String year = date.substring(0, 4);
    String month = date.substring(4, 6);
    String day = date.substring(6, 8);

    return day + "/" + month + "/" + year;
  }

  public static String convertHHmmToHHColonMM(String time) {
    if (time == null || time.length() != 4) {
      return time;
    }

    // Split and insert colon between hour and minute
    String hour = time.substring(0, 2);
    String minute = time.substring(2, 4);

    return hour + ":" + minute;
  }

  public static void setEmptyFieldsToNull(Object entity) {
    if (entity == null) {
      return;
    }
    // Get all fields in the class, including private fields
    Field[] fields = entity.getClass().getDeclaredFields();

    for (Field field : fields) {
      if (field.getType().equals(String.class)) {
        field.setAccessible(true); // Make private fields accessible
        try {
          String value = (String) field.get(entity);
          if (StringUtils.isBlank(value)) {
            field.set(entity, null); // Set the field to null if it's empty
          }
        } catch (IllegalAccessException e) {
          // Handle the exception according to your needs
          throw new RuntimeException(e);
        }
      }
    }
  }

  public static String getCurrentDateInYYYYMMDD() {
    // Get the current date
    LocalDate currentDate = LocalDate.now();

    // Define the desired format
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

    // Format the current date
    return currentDate.format(formatter);
  }

  public static String encryptSHA256(String input) {
    try {
      // Create a SHA-256 message digest instance
      MessageDigest digest = MessageDigest.getInstance("SHA-256");

      // Perform the hash computation
      byte[] hashBytes = digest.digest(input.getBytes());

      // Convert the byte array to a hex string
      StringBuilder hexString = new StringBuilder();
      for (byte b : hashBytes) {
        String hex = Integer.toHexString(0xff & b);
        if (hex.length() == 1) {
          hexString.append('0');
        }
        hexString.append(hex);
      }

      return hexString.toString();
    } catch (NoSuchAlgorithmException e) {
      throw new RuntimeException("Error while encrypting the string using SHA-256", e);
    }
  }

  public static String encryptPassEmr(String password) {
    String[] temps = password.split("@");
    if(temps.length < 2) {
      throw new ValidationException(ErrorCode.INVALID_FORMAT);
    }
    String encryptPass = temps[0] + "@"+ getCurrentDateInYYYYMMDD();
    encryptPass = encryptSHA256(encryptPass).toUpperCase();
    return encryptPass.toUpperCase();
  }
}
