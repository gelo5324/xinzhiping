package com.dstz.bi.util;

import cn.hutool.core.util.HexUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.symmetric.SM4;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.SecretKey;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.Security;

/**
 * @author rorschachy
 * @version 1.0
 * @date 2024/12/17 18:02
 */
@Slf4j
public class DataMiddlePlatformUtil {
  
  static {
    Security.addProvider(new BouncyCastleProvider());
  }
  
  
  /**
   * 获取数据中台数据
   * @param params    请求参数
   * @param url       请求URL
   * @return
   */
  public static <T> T  getDataForPost(JSONObject params, String url, Class<T> clazz) {
    log.error("URL :{}", url);
    HttpRequest post = HttpUtil.createPost(url);
    post.contentType("application/json");
    post.body(params.toString());
    log.error("PARAMS :{}", params.toString());
    HttpResponse execute = post.execute();
    String body = execute.body();
    log.error("BODY :{}", body);
    if (body == null) {
      log.error("DataMiddlePlatform@getDataForPost error, response is null, url: {}, params: {}", url, params);
      throw new RuntimeException();
    }
    JSONObject responseJson = JSONUtil.parseObj(body);
    if (responseJson.getInt("code") != 200) {
      log.error("DataMiddlePlatform@getDataForPost error, request is fail , url: {}, params: {}, response: {}", url, params, post);
      throw new RuntimeException();
    }
    log.error("RESPONSE :{}", responseJson.toString());
    return responseJson.get("data", clazz);
  }
  
  /**
   * 生成SM4密钥（16字节）
   */
  public static String generateKey() {
    SM4 sm4 = SmUtil.sm4();
    SecretKey secretKey = sm4.getSecretKey();
    byte[] encoded = secretKey.getEncoded();
    return HexUtil.encodeHexStr(encoded);
  }
  
  /**
   * sm4加密
   *
   * @param content 文本
   * @param sm4Key  sm4秘钥
   * @return 加密后的结果
   */
  public static String encrypt(String content, String sm4Key) {
    SM4 sm4 = new SM4(HexUtil.decodeHex(sm4Key));
    return sm4.encryptHex(content);
  }
  
  /**
   * @param content
   * @return 解密后的结果
   */
  public static String decrypt(String content) {
    String sm4Key = "444436dc938244cce4ae8c33b0848af0";
    SM4 sm4 = new SM4(HexUtil.decodeHex(sm4Key));
    return sm4.decryptStr(content);
  }
  
//  public static void main(String[] args) throws Exception {
//    System.out.println(generateKey());
//
//    String content = "{\"dataInfo\":[\"{\\\"total_cost\\\":\\\"\\\",\\\"owner_id\\\":\\\"\\\",\\\"project_name\\\":\\\"成都鑫苑城二号地块\\\",\\\"work_type_parent_alias\\\":\\\"日常维修-客区\\\",\\\"extsource\\\":\\\"\\\",\\\"work_type_name\\\":\\\"送水电\\\",\\\"relation\\\":\\\"租户\\\",\\\"close_doc_remark\\\":\\\"\\\",\\\"doc_name\\\":\\\"\\\",\\\"action\\\":\\\"UPDATE\\\",\\\"complete_over\\\":\\\"\\\",\\\"paid_to_unpaid_audit_id\\\":\\\"\\\",\\\"recording_id\\\":\\\"\\\",\\\"eq\\\\\",\\\"paid\\\":\\\"0\\\",\\\"abnormal_close\\\":\\\"0\\\"}\"],\"pid\":\"f6748d7f736b4fcbaba3b11b49236f0f\"}";
//
//    // 获取秘钥 正式环境由数据中台下发
//    String sm4Key = "444436dc938244cce4ae8c33b0848af0";
//    //String sm4Key = Sm4Utils.generateKey();
//    System.out.println("sm4秘钥:" + sm4Key);
//
//    // 加密
//    String encrypt = encrypt(content, sm4Key);
//    System.out.println("加密后：" + encrypt);
//
//    // 解密
//    String decrypt = decrypt(encrypt);
//    System.out.println("解密后：" + decrypt);
//  }
  
  
  public static String readFile() {
    String filePath = "/Users/rorschachy/git/xy/agile-bpm/ab-bi/src/main/java/com/dstz/bi/util/json.txt";
    StringBuilder content = new StringBuilder();
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
      String line;
      while ((line = reader.readLine()) != null) {
        content.append(line).append("\n");
      }
    } catch (IOException e) {
      System.err.println("文件读取失败: " + e.getMessage());
      return "";
    }
    return content.toString().trim();
  }

}
