package com.dstz.bi.mapper;

import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2025/9/9 10:57
 */
@Mapper
public interface DataMiddlePlatformSynchronizerMapper {
  
  /**
   * 通过收费单ID `cost` 获取大屏更新信息
   * @sourceCode leRuanCharge
   * @param id
   * @return
   */
  @MapKey("id")
  Map<String, Object> findPropertyScreenUpdateByCostId(@Param("id") String id);
  
  /**
   * 通过缴费单ID `charge_bill` 获取大屏更新信息
   * @sourceCode leRuanCharge
   * @param id
   * @return
   */
  @MapKey("id")
  Map<String, Object> findPropertyScreenUpdateByChargeBillId(@Param("id") String id);
  
  /**
   * 通过缴费单明细ID `charge_detail` 获取大屏更新信息
   * @sourceCode leRuanCharge
   * @param id
   * @return
   */
  @MapKey("id")
  Map<String, Object> findPropertyScreenUpdateByChargeDetailId(@Param("id") String id);
  
  /**
   * 通过冲抵单ID `offset_bill` 获取大屏更新信息
   * @sourceCode leRuanCharge
   * @param id
   * @return
   */
  @MapKey("id")
  Map<String, Object> findPropertyScreenUpdateByOffsetBillId(@Param("id") String id);
  
  /**
   * 通过冲抵单ID `offset_bill_dtl` 获取大屏更新信息
   * @sourceCode leRuanCharge
   * @param id
   * @return
   */
  @MapKey("id")
  Map<String, Object> findPropertyScreenUpdateByOffsetDtlId(@Param("id") String id);
  
  
  /**
   * 通过减免单明细ID `adjust_receivable_clause` 获取大屏更新信息
   * @sourceCode leRuanCharge
   * @param id
   * @return
   */
  @MapKey("id")
  Map<String, Object> findPropertyScreenUpdateByAdjustClauseId(@Param("id") String id);
  
  /**
   * 通过减免单明细ID `adjust_receivable_bill` 获取大屏更新信息
   * @sourceCode leRuanCharge
   * @param id
   * @return
   */
  @MapKey("id")
  Map<String, Object> findPropertyScreenUpdateByAdjustBillId(@Param("id") String id);
  
  
}
