package com.imooc.utils;


import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomUtils;

//@Component
@Slf4j
public class SMSUtilsRetry {

    // 假设并且模拟本方法为发送短信 返回true表示正常 否则不正常 异常则重试
    public static boolean sendSMS(){

        int num = RandomUtils.nextInt(0,4);
        log.info("随机数为num = {}",num);

        switch (num){
            case 0: {
                // 模拟发送异常
                throw new IllegalArgumentException("参数有误，不能为0");
            }
            case 1: {
                // 1.为正常返回数据
                return true;
            }
            case 2: {
                //2.
                throw new ArrayIndexOutOfBoundsException("数组越界~");
            }
            case 3: {
                // 调用正常但是第三方返回的参数不对 针对false则自行处理
                //第三方SDK一般都会返回不同的状态码。对照状态码列表做额外的处理
                return false;
            }

        }
        throw new NullPointerException("空指针~");
    }

}


