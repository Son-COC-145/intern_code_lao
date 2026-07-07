package com.lao.core.util.legacy;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Constants {

  public static final int STATUS_APPROVED = 2;
  public static final int STATUS_REJECTED = 3;
  public static final int ACTIVE = 1;
  public static final int NEW = 0;
  public static final int IS_NO_COPYRIGHT = 9;
  public static final String LOCATION = "LOCATION_";
  public static final String QUERY_PAGE_SIZE = "page_size";
  public static final String QUERY_PAGE_TOKEN = "page_token";
  public static final String QUERY_FILTER = "filter";
  public static final String REQUIRED = "Required";
  public static final String TOKEN_PREFIX = "Bearer ";
  public static final String CONTENT_TYPE = "application/json";
  public static final String CHARSET = "UTF-8";
  public static final String REQUST_ID = "REQUEST_ID";
  public static final String REQUEST_START = "REQUEST_START";
  public static final String MONGO_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
  public static final String POOLS_FILE = "config/pools.yml";
  public static final String SUFFIX_FILE_PATH = "_m.m3u8";
  public static final String HTTP_URL_PREFIX = "http://";
  public static final String HTTPS_URL_PREFIX = "https://";
  public static final String NaN = "NaN.";
  public static final String THOUSAND_SEPARATOR = ",";
  public static final String NUMBER_FORMAT = "#,###,###";
  public static final String PAGE_SIZE_DEFAULT = "10";
  public static final String PAGE_TOKEN_DEFAULT = "0";
  public static final String DATE_FORMAT = "\\d{4}-\\d{2}-\\d{2}\\s\\d{2}:\\d{2}:\\d{2}";
  public static final String DATE_FORMAT_1 = "\\d{8}";
}