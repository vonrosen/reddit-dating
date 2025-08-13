/*
  Copyright 2025, RDating. All rights reserved.
*/
package org.affinity.rdating.config;

import org.apache.catalina.connector.Connector;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.embedded.tomcat.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TomcatConfig {

  @Value("${server.http.port:80}") // Default to 80 if not specified
  private int httpPort;

  @Bean
  public WebServerFactoryCustomizer<TomcatServletWebServerFactory> servletContainerCustomizer() {
    return factory -> {
      Connector connector = new Connector(TomcatServletWebServerFactory.DEFAULT_PROTOCOL);
      connector.setScheme("http");
      connector.setPort(httpPort);
      connector.setSecure(false);
      connector.setRedirectPort(443); // Redirect to HTTPS port 443
      factory.addAdditionalTomcatConnectors(connector);
    };
  }
}
