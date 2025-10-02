package com.example.SpringBasics;

import org.springframework.beans.BeanUtils;
import java.beans.PropertyDescriptor;
import java.util.Arrays;
import java.util.Objects;

public class NullPropertyUtils {
    public static String[] getNullPropertyNames(Object source) {
        return Arrays.stream(BeanUtils.getPropertyDescriptors(source.getClass()))
            .map(PropertyDescriptor::getName)
            .filter(name -> {
                try {
                    Object value = new PropertyDescriptor(name, source.getClass())
                            .getReadMethod().invoke(source);
                    return value == null;
                } catch (Exception e) {
                    return false;
                }
            })
            .toArray(String[]::new);
    }
}
