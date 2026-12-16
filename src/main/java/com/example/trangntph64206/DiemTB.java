package com.example.trangntph64206;

public class DiemTB {

    public String xepLoai(double diem) {
        if (diem < 0.0 || diem > 10.0) {
            throw new IllegalArgumentException("diem phai nam trong khoang 0 - 10");
        }
        if (diem >= 9.0) {
            return "Xuất sắc";
        } else if (diem >= 7.0) {
            return "Giỏi";
        } else if (diem >= 5.0) {
            return "Trung binh";
        } else {
            return "Yếu";
        }
    }
}
