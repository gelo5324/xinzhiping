package com.dstz.bi.util;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2024/12/18 16:29
 */
public class ThreadLocalUtil {
  
  private static final ThreadLocal<String> KEY_THREAD_LOCAL = new ThreadLocal<>();
  
  private static final ThreadLocal<Object> VALUE_THREAD_LOCAL = new ThreadLocal<>();
  
  public static void setData(String key, Object value) {
    KEY_THREAD_LOCAL.set(key);
    VALUE_THREAD_LOCAL.set(value);
  }
  
  public static String getKey() {
    return KEY_THREAD_LOCAL.get();
  }
  
  public static Object getValue() {
    return VALUE_THREAD_LOCAL.get();
  }
  
  public static void removeData() {
    KEY_THREAD_LOCAL.remove();
    VALUE_THREAD_LOCAL.remove();
  }
  
  
}
