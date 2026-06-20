package com.example.mod1.CakeBaker;

import org.springframework.stereotype.Component;

@Component
public class ChocolateFrosting implements Frosting{


    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";
    }
}
