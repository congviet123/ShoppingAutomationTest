package com.fpoly.testcases;

import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import static org.junit.jupiter.api.Assertions.*;

/**
 * 🧪 TEST ĐĂNG NHẬP (10 CASE)
 */
public class LoginTest extends BaseTest {

    // ✅ TC01: Đăng nhập thành công
    @Test
    public void TC01_Login_Success() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getCurrentUrl().contains("dashboard"));
    }

    // ❌ TC02: Sai mật khẩu
    @Test
    public void TC02_Login_WrongPassword() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("wrong");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getPageSource().contains("Sai mật khẩu"));
    }

    // ❌ TC03: Sai tên đăng nhập
    @Test
    public void TC03_Login_WrongUsername() {
        driver.findElement(By.id("username")).sendKeys("notexist");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getPageSource().contains("Không tồn tại"));
    }

    // ⚠️ TC04: Bỏ trống tài khoản và mật khẩu
    @Test
    public void TC04_Login_BlankFields() {
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getPageSource().contains("Không được để trống"));
    }

    // 🚫 TC05: Tài khoản bị khóa
    @Test
    public void TC05_Login_DisabledUser() {
        driver.findElement(By.id("username")).sendKeys("lockeduser");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getPageSource().contains("Tài khoản bị khóa"));
    }

    // 👤 TC06: Đăng nhập user role
    @Test
    public void TC06_Login_UserRole() {
        driver.findElement(By.id("username")).sendKeys("user1");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getCurrentUrl().contains("user/home"));
    }

    // 👑 TC07: Đăng nhập admin role
    @Test
    public void TC07_Login_AdminRole() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getCurrentUrl().contains("admin/dashboard"));
    }

    // ⚔️ TC08: Thử SQL Injection
    @Test
    public void TC08_Login_SQLInjection() {
        driver.findElement(By.id("username")).sendKeys("admin' OR '1'='1");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertFalse(driver.getCurrentUrl().contains("dashboard"));
    }

    // 🔠 TC09: Kiểm tra phân biệt hoa thường
    @Test
    public void TC09_Login_CaseSensitive() {
        driver.findElement(By.id("username")).sendKeys("Admin");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.getPageSource().contains("Không tồn tại"));
    }

    // 🍪 TC10: Ghi nhớ đăng nhập (Remember me)
    @Test
    public void TC10_Login_RememberMe() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.id("rememberMe")).click();
        driver.findElement(By.id("loginBtn")).click();
        assertTrue(driver.manage().getCookies().size() > 0);
    }
}
