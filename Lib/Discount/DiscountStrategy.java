package Lib.Discount;
import Lib.*;
/*
 *  Interface  สำหรับกลยุทธ์การคำนวณราคาสินค้า
 */

public interface DiscountStrategy {
    /*
     * คิดราคาสินค้าสุทธิ 1 รายการ
     * @param item รายการสินค้า
     * @return ราคาหลังโปร
     */

    double calculatePrice (CartItem item);
} 