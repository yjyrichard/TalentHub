package com.imooc.api.retry;

import com.imooc.exceptions.GraceException;
import com.imooc.grace.result.ResponseStatusEnum;
import com.imooc.utils.SMSUtilsRetry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Component
public class RetryComponent {

    @Retryable(value = IllegalAccessError.class,
            maxAttempts = 5, // 重试的总次数
            backoff = @Backoff(delay = 1000L,multiplier = 2)  // 1 2 4 8
    ) // 指定重试的异常，不是则不重试
    public boolean sendSmsWithRetry(){
        log.info("当前时间 Time={}", LocalDateTime.now());
        return SMSUtilsRetry.sendSMS();
    }


    @Recover
    public boolean recover(){
        GraceException.display(ResponseStatusEnum.SYSTEM_ERROR); // SYSTEM_ERROR 服务繁忙
        return false;
    }

}
