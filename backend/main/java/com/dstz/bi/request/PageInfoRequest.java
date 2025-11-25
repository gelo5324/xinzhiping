package com.dstz.bi.request;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import lombok.Data;

import java.util.List;

/**
 * request分页信息
 * @author rorschachy
 * @version 1.0
 * @date 2025/6/5 11:34
 */
@Data
public class PageInfoRequest  {
  
  /**
   * 当前页码
   */
  private Integer pageNum;
  
  
  /**
   * 每页数量
   */
  private Integer pageSize;
  

}
