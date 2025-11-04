package com.imooc.test;

import lombok.extern.slf4j.Slf4j;
import org.jasypt.encryption.pbe.StandardPBEBigDecimalEncryptor;
import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.EnvironmentPBEConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
public class JasyptTest {

    @Test
    public void testPwdEncrypt(){

        //实例化加密器
        StandardPBEStringEncryptor standardPBEStringEncryptor = new StandardPBEStringEncryptor();

        //配置加密算法和密钥
        EnvironmentPBEConfig config = new  EnvironmentPBEConfig();
        config.setPassword("yangjiayu"); // 用于加密的密钥（盐），可以是随机字符串，或者固定，一定要存储好，不要被其他人知道
        config.setAlgorithm("PBEWithMD5AndDES"); // 设置加密算法 默认

        standardPBEStringEncryptor.setConfig(config);


        //配置加密算法
        String password = "admin";
        String encryptedPwd = standardPBEStringEncryptor.encrypt(password);
        log.info(" +++++++++++++++++++++++++++ ");
        log.info(" 加密后的密码 ： "+encryptedPwd);

        // 每一次加密生成的密码都是不一样的 但是每一次解密的方法却都是一样的


        //
    }


    @Test
    public void testPwdDecrypt(){

        //实例化加密器
        StandardPBEStringEncryptor standardPBEStringEncryptor = new StandardPBEStringEncryptor();

        //配置加密算法和密钥
        EnvironmentPBEConfig config = new  EnvironmentPBEConfig();
        config.setPassword("yangjiayu"); // 用于加密的密钥（盐），可以是随机字符串，或者固定，一定要存储好，不要被其他人知道
        config.setAlgorithm("PBEWithMD5AndDES"); // 设置加密算法 默认

        standardPBEStringEncryptor.setConfig(config);


        //配置加密算法
        String password = "6KXxq4vxDZ7vceBDzVoMWQ==";
        String encryptedPwd = standardPBEStringEncryptor.decrypt(password);
        log.info(" +++++++++++++++++++++++++++ ");
        log.info(" 解密后的密码 ： "+encryptedPwd);//6KXxq4vxDZ7vceBDzVoMWQ==

        // 每一次加密生成的密码都是不一样的 但是每一次解密的方法却都是一样的


        //
    }
}
