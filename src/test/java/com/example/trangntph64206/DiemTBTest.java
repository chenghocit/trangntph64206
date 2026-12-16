package com.example.trangntph64206;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DiemTBTest {
    private DiemTB diemTB;


    private DiemTB xepLoaiHocLuc;

    @BeforeEach
    void setUp() {
        xepLoaiHocLuc = new DiemTB();
    }

    @Test
    void bien0() {
        assertEquals("Yếu", xepLoaiHocLuc.xepLoai(0.0f));
    }

    @Test
    void bien5() {
        assertEquals("Trung binh", xepLoaiHocLuc.xepLoai(5.0f));
    }

    @Test
    void bien7() {
        assertEquals("Giỏi", xepLoaiHocLuc.xepLoai(7.0f));
    }

    @Test
    void bien9() {
        assertEquals("Xuất sắc", xepLoaiHocLuc.xepLoai(9.0));
    }

    @Test
    void bien11() {
        assertThrows(IllegalArgumentException.class, () -> xepLoaiHocLuc.xepLoai(11.0));
    }
}