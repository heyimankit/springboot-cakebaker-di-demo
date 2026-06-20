package com.example.mod1.CakeBaker;

import org.springframework.stereotype.Component;

@Component
public class StrawberrySyrup implements Syrup{

    @Override
    public String getSyrupType() {
        return "Strawberry Syrup";
    }
}
