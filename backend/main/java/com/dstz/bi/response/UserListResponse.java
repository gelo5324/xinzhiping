package com.dstz.bi.response;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2024/12/20 16:49
 */


import lombok.Data;

@Data
public class UserListResponse {
  
  private String labelList;
  
  private String projectName;
  
  private String userName;
  
  private String userId;
  
}
