package com.example.trangntph64206;

import java.util.ArrayList;
import java.util.List;

public class BaiHatService {
     private List<BaiHat> dsBaiHat = new ArrayList<>();
         public boolean addBaiHat(BaiHat baiHat) {
             if (baiHat == null) {
                 throw new IllegalArgumentException("Doi tuong bai hat  khong duoc null");
             }
//             ma - String , ten - String ,
//    tenCaSi - String, thoiLuong - float, theLoai - String
             if (baiHat.getMa() == null || baiHat.getMa().trim().isEmpty()
             || baiHat.getTen() == null || baiHat.getTen().trim().isEmpty()
             || baiHat.getTenCaSi() == null || baiHat.getTenCaSi().trim().isEmpty()
             || baiHat.getTheLoai() == null || baiHat.getTheLoai().trim().isEmpty()){
                 throw new IllegalArgumentException("Các trường duoc khong duoc để trống");
             }
             if (baiHat.getThoiLuong() < 2.00 || baiHat.getThoiLuong() > 5.59) {
                 throw new IllegalArgumentException("Thời luong nam trong khoag 1 - 200");
             }
//             for(BaiHat item : dsBaiHat) {
//                 if (item.getMa().equals(baiHat.getMa())) {
//                     throw new IllegalArgumentException("ma da ton tai: "+ baiHat.getMa());
//                 }
//             }
             dsBaiHat.add(baiHat);
             return true;
         }
}
