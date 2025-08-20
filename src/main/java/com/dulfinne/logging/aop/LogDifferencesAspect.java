package com.dulfinne.logging.aop;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;

@Aspect
@RequiredArgsConstructor
@Slf4j
public class LogDifferencesAspect {
  @Pointcut("@annotation(com.dulfinne.logging.annotation.LogDifferences) && args(username,..)")
  public void anyGreetingMethod(String username) {}

  @Before(value = "anyGreetingMethod(username)", argNames = "username")
  public void logChanges(String username) {
    log.info("Im called by {}", username);
  }
}
