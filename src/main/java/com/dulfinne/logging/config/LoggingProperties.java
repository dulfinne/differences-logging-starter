package com.dulfinne.logging.config;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Slf4j
@Data
@NoArgsConstructor
@ConfigurationProperties(prefix = "app.common.logging")
public class LoggingProperties {

  /**
  * to enable common logging (meant to be differences logger)
   */
  private boolean enabled;

  @PostConstruct
  public void init() {
    log.info("Logging properties initialized: {}", this);
  }
}
