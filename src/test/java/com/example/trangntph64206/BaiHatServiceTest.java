package com.example.trangntph64206;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BaiHatServiceTest {
    private BaiHatService service;
    @BeforeEach
    void setUp(){
        service = new BaiHatService();
    }

    @Test
    void HL_bien2phut(){
       BaiHat bh = new BaiHat("BH01","Hihihehe","MTP",2.00f,"bolero");
       assertTrue(service.addBaiHat(bh));
    }
    @Test
    void HL_bien3phut(){
        BaiHat bh = new BaiHat("BH02","Hihihehe","MTP",3.00f,"bolero");
        assertTrue(service.addBaiHat(bh));
    }
    @Test
    void HL_bien4phut59(){
        BaiHat bh = new BaiHat("BH03","Hihihehe","MTP",4.59f,"bolero");
        assertTrue(service.addBaiHat(bh));
    }
    @Test
    void HL_bien5phut59(){
        BaiHat bh = new BaiHat("BH04","Hihihehe","MTP",5.58f,"bolero");
        assertTrue(service.addBaiHat(bh));
    }
    @Test
    void HL_bien6phhut(){
        BaiHat bh = new BaiHat("BH05","Hihihehe","MTP",6.00f,"bolero");
        assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(bh));
    }
    @Test
    void KHL_maTrong(){
        BaiHat bh = new BaiHat("","Hihihehe","MTP",6.00f,"bolero");
        assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(bh));
    }
    @Test
    void KHL_tenTrong(){
        BaiHat bh = new BaiHat("BH06","Hihihehe","MTP",6.00f,"bolero");
        assertThrows(IllegalArgumentException.class, () -> service.addBaiHat(bh));
    }

}