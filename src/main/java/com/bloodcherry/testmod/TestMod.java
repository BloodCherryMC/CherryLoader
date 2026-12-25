package com.bloodcherry.testmod;
import com.bloodcherry.api.CherryMod;

public class TestMod implements CherryMod {
    public void onInitialize() {
        System.out.println("[TestMod] HELLO FROM A CHERRY MOD!!");
    }
}