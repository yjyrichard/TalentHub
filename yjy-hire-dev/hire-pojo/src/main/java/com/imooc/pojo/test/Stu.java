package com.imooc.pojo.test;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Classname stu
 * @Description TODO
 * @Date 2025/9/5 06:18
 * @Created by YangJiaYu
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Stu {
    private int id;
    private String name;
    private int age;
}
