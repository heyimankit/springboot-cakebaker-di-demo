package com.example.mod1.CakeBaker;

import org.springframework.stereotype.Component;

@Component
public class ChocolateSyrup implements Syrup {

    @Override
    public String getSyrupType() {
        return "Chocolate Syrup";
    }
}
