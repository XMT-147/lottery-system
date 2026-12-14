package com.example.lotterysystem.dao.dataobject;

import lombok.Data;

/**
 * @author: xuming
 * @description: TODO
 * @date: 2026/4/27 23:22
 */
@Data
public class Encrypt {
    private String value;
    public Encrypt() {}
    public Encrypt(String value) {
        this.value = value;
    }
}

