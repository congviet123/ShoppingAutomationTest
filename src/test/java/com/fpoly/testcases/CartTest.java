package com.fpoly.testcases;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 🛒 TEST GIỎ HÀNG (8 CASE)
 */
public class CartTest extends BaseTest {

    // ✅ TC01: Thêm sản phẩm vào giỏ thành công
    @Test
    public void TC01_AddProductToCart_Success() {
        driver.findElement(By.id("searchBox")).sendKeys("Samsung");
        driver.findElement(By.id("searchBtn")).click();
        driver.findElement(By.cssSelector(".add-to-cart-btn")).click();
        assertTrue(driver.getPageSource().contains("Đã thêm vào giỏ hàng"));
    }

    // ⚠️ TC02: Thêm cùng sản phẩm 2 lần
    @Test
    public void TC02_AddSameProductTwice() {
        driver.findElement(By.cssSelector(".add-to-cart-btn")).click();
        driver.findElement(By.cssSelector(".add-to-cart-btn")).click();
        assertTrue(driver.getPageSource().contains("Sản phẩm đã có trong giỏ"));
    }

    // ❌ TC03: Thêm sản phẩm vượt quá stock
    @Test
    public void TC03_AddExceedStock() {
        driver.findElement(By.id("quantity")).clear();
        driver.findElement(By.id("quantity")).sendKeys("9999");
        driver.findElement(By.id("addCartBtn")).click();
        assertTrue(driver.getPageSource().contains("Vượt quá số lượng tồn"));
    }

    // ✅ TC04: Cập nhật số lượng trong giỏ hàng
    @Test
    public void TC04_UpdateCartQuantity() {
        driver.findElement(By.cssSelector(".cart-quantity")).clear();
        driver.findElement(By.cssSelector(".cart-quantity")).sendKeys("3");
        driver.findElement(By.cssSelector(".update-cart-btn")).click();
        assertTrue(driver.getPageSource().contains("Cập nhật giỏ hàng thành công"));
    }

    // 🗑️ TC05: Xóa sản phẩm khỏi giỏ hàng
    @Test
    public void TC05_RemoveProductFromCart() {
        driver.findElement(By.cssSelector(".remove-item-btn")).click();
        assertTrue(driver.getPageSource().contains("Đã xóa khỏi giỏ hàng"));
    }

    // ⚠️ TC06: Thanh toán khi giỏ hàng trống
    @Test
    public void TC06_Checkout_EmptyCart() {
        driver.findElement(By.id("checkoutBtn")).click();
        assertTrue(driver.getPageSource().contains("Giỏ hàng đang trống"));
    }

    // 🔒 TC07: Thanh toán khi chưa đăng nhập
    @Test
    public void TC07_Checkout_WithoutLogin() {
        driver.findElement(By.id("checkoutBtn")).click();
        assertTrue(driver.getCurrentUrl().contains("login"));
    }

    // ✅ TC08: Thanh toán sau khi đăng nhập
    @Test
    public void TC08_Checkout_AfterLogin() {
        driver.findElement(By.id("username")).sendKeys("user1");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        driver.findElement(By.id("checkoutBtn")).click();
        assertTrue(driver.getPageSource().contains("Xác nhận đơn hàng"));
    }
}
