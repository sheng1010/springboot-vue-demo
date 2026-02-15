package com.example.demo.pojo;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//分页对象
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pagebean<T> {
    private Long total;
    private List<T> items;
}
