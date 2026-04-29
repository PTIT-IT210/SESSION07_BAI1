package com.restaurant.Bai1.model;

public class RestaurantProfile {
    private String name;
    private boolean active;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

//1. name bị null
//Spring Data Binding map dữ liệu dựa trên tên field trong form (name) trùng với tên thuộc tính trong object.
//Trong RestaurantProfile:
//private String name;
//Nhưng HTML lại gửi:
//<input type="text" name="restaurantName" />
//Không có field restaurantName trong RestaurantProfile
//Spring không bind được
//profile.getName() = null


//2. Checkbox active bị sai logic
//Hiện tại:
//<input type="checkbox" name="active" value="MỞ_CỬA" />

//Có 2 vấn đề:

//(1) Kiểu dữ liệu sai
//Backend: boolean active
//Frontend gửi: "MỞ_CỬA" (String )
//Spring không convert "MỞ_CỬA" → boolean được

//(2) Checkbox behavior (cực kỳ quan trọng)
//Nếu checked → gửi active=MỞ_CỬA
//Nếu unchecked → KHÔNG gửi gì cả
//Backend:
//Không có param → false (ok)
//Có param nhưng sai kiểu → lỗi / không đúng