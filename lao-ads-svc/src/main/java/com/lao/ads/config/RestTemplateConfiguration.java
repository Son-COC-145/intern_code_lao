package com.lao.ads.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class RestTemplateConfiguration {


  @Value("${rest-template.timeout:30000}")
  private int timeout;


  @Bean
  public RestTemplate restTemplate(RestTemplateBuilder builder) {
    RestTemplate restTemplate = builder
            .requestFactory(this::createHttpRequestFactory)
            .build();

    // Thêm Interceptor vào RestTemplate
    List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>(restTemplate.getInterceptors());
    restTemplate.setInterceptors(interceptors);
    return restTemplate;
  }

  private ClientHttpRequestFactory createHttpRequestFactory() {
    System.out.println("=========== timeout: =====" + timeout);
    try {
      // Tạo TrustManager để bỏ qua xác thực SSL
      TrustManager[] trustAllCerts = new TrustManager[]{
              new X509TrustManager() {
                @Override
                public X509Certificate[] getAcceptedIssuers() {
                  return new X509Certificate[0];
                }

                @Override
                public void checkClientTrusted(X509Certificate[] certs, String authType) {
                  // Bỏ qua xác thực client
                }

                @Override
                public void checkServerTrusted(X509Certificate[] certs, String authType) {
                  // Bỏ qua xác thực server
                }
              }
      };

      // Tạo SSLContext với TrustManager tùy chỉnh
      SSLContext sslContext = SSLContext.getInstance("TLS");
      sslContext.init(null, trustAllCerts, new java.security.SecureRandom());

      // Đặt SSLContext mặc định cho HttpsURLConnection
      HttpsURLConnection.setDefaultSSLSocketFactory(sslContext.getSocketFactory());

      // Bỏ qua xác thực hostname
      HttpsURLConnection.setDefaultHostnameVerifier((hostname, session) -> true);

      // Sử dụng SimpleClientHttpRequestFactory với timeout
      SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
      factory.setConnectTimeout(timeout); // Timeout kết nối 5000 (ms)
      factory.setReadTimeout(timeout);    // Timeout đọc dữ liệu 5000 (ms)
      return factory;

    } catch (Exception e) {
      throw new RuntimeException("Failed to create HTTP request factory", e);
    }
  }
}
