package com.fpoly.testcases;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 🧪 TEST ĐĂNG KÝ TÀI KHOẢN (10 CASE)
 */
public class RegisterTest extends BaseTest {

    // ✅ TC01: Đăng ký thành công
    @Test
    public void TC01_Register_Success() {
        driver.findElement(By.id("username")).sendKeys("user_auto01");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("email")).sendKeys("auto01@gmail.com");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Đăng ký thành công"));
    }

    // ⚠️ TC02: Bỏ trống toàn bộ
    @Test
    public void TC02_Register_BlankFields() {
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Không được để trống"));
    }

    // ❌ TC03: Tên đăng nhập bị trùng
    @Test
    public void TC03_Register_DuplicateUsername() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Tên đăng nhập đã tồn tại"));
    }

    // ❌ TC04: Email không hợp lệ
    @Test
    public void TC04_Register_InvalidEmail() {
        driver.findElement(By.id("email")).sendKeys("email_sai");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Email không hợp lệ"));
    }

    // ⚠️ TC05: Mật khẩu quá ngắn
    @Test
    public void TC05_Register_ShortPassword() {
        driver.findElement(By.id("password")).sendKeys("12");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Mật khẩu phải tối thiểu"));
    }

    // ⚠️ TC06: Thiếu số điện thoại
    @Test
    public void TC06_Register_MissingPhone() {
        driver.findElement(By.id("username")).sendKeys("vietauto");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("email")).sendKeys("vietauto@gmail.com");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Vui lòng nhập số điện thoại"));
    }

    // ❌ TC07: Email đã tồn tại
    @Test
    public void TC07_Register_ExistingEmail() {
        driver.findElement(By.id("email")).sendKeys("admin@gmail.com");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Email đã được sử dụng"));
    }

    // ✅ TC08: Tất cả thông tin hợp lệ
    @Test
    public void TC08_Register_ValidAll() {
        driver.findElement(By.id("username")).sendKeys("viet_ok");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("email")).sendKeys("viet_ok@gmail.com");
        driver.findElement(By.id("phone")).sendKeys("0909123456");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Đăng ký thành công"));
    }

    // ⚠️ TC09: Trường nhập toàn dấu cách
    @Test
    public void TC09_Register_WhitespaceFields() {
        driver.findElement(By.id("username")).sendKeys("   ");
        driver.findElement(By.id("registerBtn")).click();
        assertTrue(driver.getPageSource().contains("Không được để trống"));
    }

    // ⚔️ TC10: Thử SQL Injection
    @Test
    public void TC10_Register_SQLInjection() {
        driver.findElement(By.id("username")).sendKeys("viet' OR '1'='1");
        driver.findElement(By.id("registerBtn")).click();
        assertFalse(driver.getPageSource().contains("Đăng ký thành công"));
    }
}
