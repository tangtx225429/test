package com.example.enroll;

import java.util.ArrayList;
import java.util.List;

public class MainDemo {
    public static void main(String[] args) {
        List<EnrollRecord> sample = new ArrayList<>();
        sample.add(new EnrollRecord("S000001", "C000002", "计算机网络"));
        sample.add(new EnrollRecord("S000002", "C000003", "数据结构"));
        sample.add(new EnrollRecord("S000001", "C000002", "计算机网络（重复）"));
        sample.add(new EnrollRecord("S000001", "C000001", "Java程序设计"));

        System.out.println("处理后结果：");
        EnrollProcessor.process(sample);
    }
}
