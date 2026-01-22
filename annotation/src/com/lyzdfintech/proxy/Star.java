package com.lyzdfintech.proxy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Star implements StarService {
    private String name;

    @Override
    public void sing(String name) {
        System.out.println(this.name + "唱的歌是：" + name);
    }

    @Override
    public String dance() {
        System.out.println(this.name + "跳的舞是：爱的华尔兹");
        return "谢谢，感谢大家的观看";
    }
}
