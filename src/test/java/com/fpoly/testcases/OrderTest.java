package com.fpoly.testcases;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 📦 TEST ĐƠN HÀNG (8 CASE)
 */
public class OrderTest extends BaseTest {

    // ✅ TC01: Tạo đơn hàng mới thành công
    @Test
    public void TC01_CreateOrder_Success() {
        driver.findElement(By.id("checkoutBtn")).click();
        driver.findElement(By.id("confirmOrderBtn")).click();
        assertTrue(driver.getPageSource().contains("Đặt hàng thành công"));
    }

    // ⚠️ TC02: Đặt hàng thiếu thông tin giao hàng
    @Test
    public void TC02_MissingShippingInfo() {
        driver.findElement(By.id("shipping_address")).clear();
        driver.findElement(By.id("confirmOrderBtn")).click();
        assertTrue(driver.getPageSource().contains("Vui lòng nhập địa chỉ giao hàng"));
    }

    // 💳 TC03: Thanh toán bằng COD
    @Test
    public void TC03_Payment_COD() {
        driver.findElement(By.id("payment_cod")).click();
        driver.findElement(By.id("confirmOrderBtn")).click();
        assertTrue(driver.getPageSource().contains("Phương thức thanh toán: COD"));
    }

    // 💳 TC04: Thanh toán bằng chuyển khoản
    @Test
    public void TC04_Payment_Banking() {
        driver.findElement(By.id("payment_banking")).click();
        driver.findElement(By.id("confirmOrderBtn")).click();
        assertTrue(driver.getPageSource().contains("Phương thức thanh toán: Banking"));
    }

    // 📜 TC05: Xem danh sách đơn hàng
    @Test
    public void TC05_ViewOrderList() {
        driver.findElement(By.id("myOrders")).click();
        assertTrue(driver.getPageSource().contains("Đơn hàng của tôi"));
    }

    // 🛑 TC06: Hủy đơn hàng đang chờ xử lý
    @Test
    public void TC06_CancelPendingOrder() {
        driver.findElement(By.cssSelector(".cancel-order-btn")).click();
        assertTrue(driver.getPageSource().contains("Đã hủy đơn hàng"));
    }

    // 🚚 TC07: Xem chi tiết đơn hàng
    @Test
    public void TC07_ViewOrderDetail() {
        driver.findElement(By.cssSelector(".order-detail-btn")).click();
        assertTrue(driver.getPageSource().contains("Chi tiết đơn hàng"));
    }

    // 📦 TC08: Kiểm tra trạng thái đơn hàng (hoàn tất)
    @Test
    public void TC08_CheckOrderStatusCompleted() {
        driver.findElement(By.id("myOrders")).click();
        assertTrue(driver.getPageSource().contains("COMPLETED"));
    }
}
